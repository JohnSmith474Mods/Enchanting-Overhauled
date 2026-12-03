package johnsmith.enchantingoverhauled.client.designer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

import johnsmith.enchantingoverhauled.Constants;
import johnsmith.enchantingoverhauled.api.damagesource.DamageTypes;
import johnsmith.enchantingoverhauled.api.enchantment.effect.BindingCurseEffect;
import johnsmith.enchantingoverhauled.api.enchantment.effect.EnchantmentEffectComponents;
import johnsmith.enchantingoverhauled.api.enchantment.effect.SilkTouchEffect;
import johnsmith.enchantingoverhauled.api.enchantment.effect.VanishingCurseEffect;
import johnsmith.enchantingoverhauled.api.enchantment.spellfield.effect.SummonMirageEffect;
import johnsmith.enchantingoverhauled.api.enchantment.value.DifficultyBasedValue;
import johnsmith.enchantingoverhauled.api.enchantment.value.LevelBasedValues;
import johnsmith.enchantingoverhauled.api.loot.condition.CasterHostileCondition;
import johnsmith.enchantingoverhauled.api.tag.Tags;
import johnsmith.enchantingoverhauled.entity.MirageEntity;
import johnsmith.enchantingoverhauled.loot.condition.LootItemConditionTypes;

import johnsmith.enchantmentcore.api.client.designer.DesignerCategory;
import johnsmith.enchantmentcore.api.client.designer.DesignerRegistry;
import johnsmith.enchantmentcore.api.client.designer.DesignerRegistry.SpellFieldTarget;
import johnsmith.enchantmentcore.api.client.designer.EditorContext;
import johnsmith.enchantmentcore.api.client.designer.EffectComponentKind;
import johnsmith.enchantmentcore.api.client.designer.InspectorFormBuilder;
import johnsmith.enchantmentcore.api.client.designer.JavaDatagenRegistry;
import johnsmith.enchantmentcore.api.client.designer.NodeEditorSpec;
import johnsmith.enchantmentcore.api.client.designer.ValidationSeverity;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.LevelBasedValue;

import java.util.EnumSet;
import java.util.Locale;

/**
 * Registers Enchanting Overhauled's custom enchantment effect components, {@link LevelBasedValue}s,
 * {@code SpellFieldEffect}s, {@code LootItemCondition}s, and Java datagen emitters / constant-holder
 * classes with Enchantment Core 2.0.0's {@link DesignerRegistry} and {@link JavaDatagenRegistry}.
 */
public final class DesignerIntegration {
    private static final Gson PRETTY_GSON = new GsonBuilder().setPrettyPrinting().create();

    private DesignerIntegration() {}

    /**
     * Registers all Enchanting Overhauled designer specs and Java datagen integrations.
     * Safe to invoke once during client initialization.
     */
    public static void initialize() {
        registerEffectComponents();
        registerLevelBasedValues();
        registerSpellFieldEffects();
        registerLootConditions();
        registerJavaDatagen();
    }

    private static void registerEffectComponents() {
        DesignerRegistry.registerEffectComponent(
                eo(EnchantmentEffectComponents.BINDING_CHANCE.getSerializedName()),
                EffectComponentKind.CUSTOM_OBJECT,
                NodeEditorSpec.builder("Binding Chance (EO)")
                        .description("Probabilistic chance (0.0 to 1.0) that armor with Curse of Binding is retained in its armor slot upon player death.")
                        .icon(Items.CHAINMAIL_CHESTPLATE)
                        .category(DesignerCategory.UTILITY)
                        .defaultJson(DesignerIntegration::defaultChanceObject)
                        .summary(el -> "Keep Chance: " + summarizeFormula(field(el, "chance")))
                        .editor((ctx, form) -> {
                            JsonObject obj = ctx.asObject();
                            form.section("Binding Curse Retention");
                            form.levelBasedValue(
                                    obj,
                                    "chance",
                                    "Keep Chance (0..1)",
                                    "Probability from 0.0 to 1.0 that the bound armor piece is kept and re-equipped on death.",
                                    0.4
                            );
                        })
                        .build()
        );

        DesignerRegistry.registerEffectComponent(
                eo(EnchantmentEffectComponents.VANISHING_CHANCE.getSerializedName()),
                EffectComponentKind.CUSTOM_OBJECT,
                NodeEditorSpec.builder("Vanishing Chance (EO)")
                        .description("Probabilistic chance (0.0 to 1.0) that an item with Curse of Vanishing is destroyed upon player death.")
                        .icon(Items.PHANTOM_MEMBRANE)
                        .category(DesignerCategory.UTILITY)
                        .defaultJson(DesignerIntegration::defaultChanceObject)
                        .summary(el -> "Vanish Chance: " + summarizeFormula(field(el, "chance")))
                        .editor((ctx, form) -> {
                            JsonObject obj = ctx.asObject();
                            form.section("Vanishing Curse Destruction");
                            form.levelBasedValue(
                                    obj,
                                    "chance",
                                    "Vanish Chance (0..1)",
                                    "Probability from 0.0 to 1.0 that the cursed item vanishes on death.",
                                    0.4
                            );
                        })
                        .build()
        );

        DesignerRegistry.registerEffectComponent(
                eo(EnchantmentEffectComponents.SILK_TOUCH.getSerializedName()),
                EffectComponentKind.CUSTOM_OBJECT,
                NodeEditorSpec.builder("Silk Touch Chance (EO)")
                        .description("Probabilistic chance (0.0 to 1.0) that mining a block preserves it intact as a Silk Touch drop.")
                        .icon(Items.DIAMOND_PICKAXE)
                        .category(DesignerCategory.WORLD_AND_LOOT)
                        .defaultJson(DesignerIntegration::defaultChanceObject)
                        .summary(el -> "Success Chance: " + summarizeFormula(field(el, "chance")))
                        .editor((ctx, form) -> {
                            JsonObject obj = ctx.asObject();
                            form.section("Silk Touch Activation");
                            form.levelBasedValue(
                                    obj,
                                    "chance",
                                    "Success Chance (0..1)",
                                    "Probability from 0.0 to 1.0 that the mined block drops itself intact.",
                                    0.4
                            );
                        })
                        .build()
        );
    }

    private static void registerLevelBasedValues() {
        Identifier difficultyId = eo(LevelBasedValues.DIFFICULTY.getSerializedName());

        DesignerRegistry.registerLevelBasedValue(
                difficultyId,
                NodeEditorSpec.builder("Difficulty Scaled (EO)")
                        .description("Evaluates an inner LevelBasedValue using active world difficulty (Peaceful/Easy = 1, Normal = 2, Hard = 3).")
                        .icon(Items.SKELETON_SKULL)
                        .category(DesignerCategory.UTILITY)
                        .defaultJson(() -> {
                            JsonObject root = new JsonObject();
                            root.addProperty("type", difficultyId.toString());
                            JsonObject inner = new JsonObject();
                            inner.addProperty("type", "minecraft:linear");
                            inner.addProperty("base", 1.0);
                            inner.addProperty("per_level_above_first", 1.0);
                            root.add("value", inner);
                            return root;
                        })
                        .summary(el -> "Difficulty(" + summarizeFormula(field(el, "value")) + ")")
                        .editor((ctx, form) -> {
                            JsonObject obj = ctx.asObject();
                            form.levelBasedValue(
                                    obj,
                                    "value",
                                    "Difficulty Formula",
                                    "Inner LevelBasedValue evaluated at tier 1 (Peaceful/Easy), 2 (Normal), or 3 (Hard).",
                                    1.0
                            );
                        })
                        .build(),
                null
        );
    }

    private static void registerSpellFieldEffects() {
        Identifier summonMirageId = eo(SummonMirageEffect.KEY);

        DesignerRegistry.registerSpellFieldEffect(
                summonMirageId,
                EnumSet.of(SpellFieldTarget.ENTITY, SpellFieldTarget.VOLUME),
                NodeEditorSpec.builder("Summon Mirage (EO)")
                        .description("Summons an orbital formation of illusory Mirage decoys around the target or caster and optionally redirects hostile aggro.")
                        .icon(johnsmith.enchantingoverhauled.item.Items.ENCHANTED_TOME::get)
                        .category(DesignerCategory.SPELL_FIELD)
                        .defaultJson(() -> {
                            JsonObject obj = new JsonObject();
                            obj.addProperty("type", summonMirageId.toString());
                            obj.addProperty(SummonMirageEffect.COUNT, 3.0);
                            obj.addProperty(SummonMirageEffect.DURATION, (double) MirageEntity.DEFAULT_MAX_LIFETIME_TICKS);
                            obj.addProperty(SummonMirageEffect.RADIUS, 0.0);
                            obj.addProperty(SummonMirageEffect.REDIRECT_AGGRO, true);
                            return obj;
                        })
                        .summary(el -> "Summon " + summarizeFormula(field(el, SummonMirageEffect.COUNT))
                                + " Mirage(s) for " + summarizeFormula(field(el, SummonMirageEffect.DURATION)) + "t")
                        .editor((ctx, form) -> {
                            JsonObject obj = ctx.asObject();
                            form.levelBasedValue(
                                    obj,
                                    SummonMirageEffect.COUNT,
                                    "Mirage Count",
                                    "Number of mirage decoys summoned in the orbital formation.",
                                    3.0
                            );
                            form.levelBasedValue(
                                    obj,
                                    SummonMirageEffect.DURATION,
                                    "Duration (Ticks)",
                                    "Lifetime of summoned mirages in ticks (20 ticks = 1 second).",
                                    MirageEntity.DEFAULT_MAX_LIFETIME_TICKS
                            );
                            form.levelBasedValue(
                                    obj,
                                    SummonMirageEffect.RADIUS,
                                    "Orbital Radius",
                                    "Orbital radius in blocks around the subject (<= 0 auto-scales with entity size).",
                                    0.0
                            );
                            form.boolToggle(
                                    obj,
                                    SummonMirageEffect.REDIRECT_AGGRO,
                                    "Redirect Aggro",
                                    "When enabled, nearby hostile mobs targeting the subject redirect aggro onto a mirage.",
                                    true
                            );
                            addOptionalJsonFieldEditor(
                                    ctx,
                                    form,
                                    obj,
                                    SummonMirageEffect.ENTITY_FILTER,
                                    "Entity Filter (Predicate)"
                            );
                        })
                        .build()
        );
    }

    private static void registerLootConditions() {
        Identifier casterHostileId = eo(LootItemConditionTypes.CASTER_HOSTILE.getSerializedName());

        DesignerRegistry.registerCondition(
                casterHostileId,
                NodeEditorSpec.builder("Caster Hostile (EO)")
                        .description("Passes when the spell field's caster (or active anchor / nearby flying book) is actively hostile toward the target entity.")
                        .icon(Items.IRON_SWORD)
                        .category(DesignerCategory.COMBAT)
                        .defaultJson(() -> {
                            JsonObject obj = new JsonObject();
                            obj.addProperty("condition", casterHostileId.toString());
                            return obj;
                        })
                        .summary(el -> "Caster Hostile")
                        .editor((ctx, form) -> form.infoBox(
                                "Unit predicate with no parameters. Evaluates true when the spell caster is actively hostile toward the target entity.",
                                ValidationSeverity.INFO
                        ))
                        .build()
        );
    }

    private static void registerJavaDatagen() {
        JavaDatagenRegistry.registerConstantClasses(
                Tags.class,
                DamageTypes.class
        );

        JavaDatagenRegistry.registerEmitter(BindingCurseEffect.class, (value, ctx) ->
                "new " + ctx.useType(BindingCurseEffect.class) + "(" + ctx.emitValue(value.chance()) + ")");

        JavaDatagenRegistry.registerEmitter(VanishingCurseEffect.class, (value, ctx) ->
                "new " + ctx.useType(VanishingCurseEffect.class) + "(" + ctx.emitValue(value.chance()) + ")");

        JavaDatagenRegistry.registerEmitter(SilkTouchEffect.class, (value, ctx) ->
                "new " + ctx.useType(SilkTouchEffect.class) + "(" + ctx.emitValue(value.chance()) + ")");

        JavaDatagenRegistry.registerEmitter(DifficultyBasedValue.class, (value, ctx) ->
                "new " + ctx.useType(DifficultyBasedValue.class) + "(" + ctx.emitValue(value.value()) + ")");

        JavaDatagenRegistry.registerEmitter(CasterHostileCondition.class, (value, ctx) ->
                ctx.useType(CasterHostileCondition.class) + ".INSTANCE");

        JavaDatagenRegistry.registerEmitter(SummonMirageEffect.class, (value, ctx) -> {
            String type = ctx.useType(SummonMirageEffect.class);
            String count = ctx.emitValue(value.count());
            boolean defaultRadius = isConstant(value.radius(), 0.0F);
            boolean defaultAggro = value.redirectAggro();
            boolean defaultFilter = value.entityFilter().isEmpty();

            if (defaultRadius && defaultAggro && defaultFilter) {
                if (isConstant(value.duration(), (float) MirageEntity.DEFAULT_MAX_LIFETIME_TICKS)) {
                    return "new " + type + "(" + count + ")";
                }
                return "new " + type + "(" + count + ", " + ctx.emitValue(value.duration()) + ")";
            }

            return "new " + type + "("
                    + count + ", "
                    + ctx.emitValue(value.duration()) + ", "
                    + ctx.emitValue(value.radius()) + ", "
                    + value.redirectAggro() + ", "
                    + ctx.emitValue(value.entityFilter()) + ")";
        });
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private static Identifier eo(String path) {
        return Identifier.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private static JsonObject defaultChanceObject() {
        JsonObject root = new JsonObject();
        JsonObject diminishing = new JsonObject();
        diminishing.addProperty("type", "enchantment_core:diminishing_returns");
        diminishing.addProperty("base", 0.4);
        diminishing.addProperty("decrement", 0.1);
        diminishing.addProperty("minimum", 0.0);
        root.add("chance", diminishing);
        return root;
    }

    private static JsonElement field(JsonElement element, String key) {
        if (element instanceof JsonObject obj && obj.has(key)) {
            return obj.get(key);
        }
        return null;
    }

    private static String summarizeFormula(JsonElement el) {
        if (el == null || el.isJsonNull()) {
            return "unset";
        }
        if (el instanceof JsonPrimitive prim && prim.isNumber()) {
            double v = prim.getAsDouble();
            return v == Math.rint(v) ? Long.toString((long) v) : String.format(Locale.ROOT, "%.2f", v);
        }
        if (el instanceof JsonObject obj && obj.has("type") && obj.get("type").isJsonPrimitive()) {
            String type = obj.get("type").getAsString();
            int colon = type.indexOf(':');
            return colon >= 0 ? type.substring(colon + 1) : type;
        }
        return "formula";
    }

    private static boolean isConstant(LevelBasedValue value, float expected) {
        return value instanceof LevelBasedValue.Constant constant
                && Math.abs(constant.value() - expected) < 1.0e-5F;
    }

    private static void addOptionalJsonFieldEditor(
            EditorContext ctx,
            InspectorFormBuilder form,
            JsonObject obj,
            String key,
            String label
    ) {
        boolean present = obj.has(key) && !obj.get(key).isJsonNull();
        form.actionButton(
                label,
                present ? "Edit " + key + " JSON..." : "+ Configure " + key + "...",
                "Edit optional JSON field '" + key + "' directly (leave empty to clear).",
                () -> {
                    String current = present ? PRETTY_GSON.toJson(obj.get(key)) : "";
                    ctx.openJsonModal(
                            "Edit " + label,
                            current,
                            raw -> {
                                if (raw == null || raw.isBlank()) {
                                    return null;
                                }
                                try {
                                    JsonParser.parseString(raw);
                                    return null;
                                } catch (Exception e) {
                                    return "Invalid JSON syntax.";
                                }
                            },
                            applied -> {
                                if (applied == null || applied.isBlank()) {
                                    obj.remove(key);
                                    ctx.commit("Clear " + key);
                                } else {
                                    obj.add(key, JsonParser.parseString(applied));
                                    ctx.commit("Edit " + key);
                                }
                            }
                    );
                }
        );
    }
}
