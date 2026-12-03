package johnsmith.enchantingoverhauled;

import com.mojang.serialization.Codec;

import johnsmith.configoverhauled.api.core.Category;
import johnsmith.configoverhauled.api.core.ConfigContainer;
import johnsmith.configoverhauled.api.core.ConfigManager;
import johnsmith.configoverhauled.api.core.Group;
import johnsmith.configoverhauled.api.core.property.MirrorableProperty;
import johnsmith.configoverhauled.api.core.property.Property;
import johnsmith.configoverhauled.api.data.BoundConflictPolicy;
import johnsmith.configoverhauled.api.registry.ConfigRegistry;

import johnsmith.enchantingoverhauled.api.config.type.*;
import johnsmith.enchantingoverhauled.data.DataPacks;
import johnsmith.enchantmentcore.api.config.PackInclusionType;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;

public final class Config {
    private static final Identifier TOME_ICON_ID = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "enchanted_tome");
    private static final Identifier TOME_ICON_TEXTURE = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "textures/item/enchanted_tome.png");
    private static final Identifier PAGE_ICON_ID = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "enchanted_page");
    private static final Identifier PAGE_ICON_TEXTURE = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "textures/item/enchanted_page.png");
    private static final Identifier DISTURBED_ALTAR_ICON_ID = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "disturbed_enchanting_table");
    private static final Identifier DISTURBED_ALTAR_ICON_TEXTURE = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "textures/block/disturbed_enchanting_table_side.png");

    public static final ConfigManager MANAGER = ConfigRegistry.getOrCreateManager(Constants.MOD_ID)
            .withIntroduction()
            .setModIcon(TOME_ICON_TEXTURE)
            .withManifest()
            .withIcon(TOME_ICON_ID)
            .withFallbackTexture(TOME_ICON_TEXTURE);

    // region Sub-Configs
    public static final ConfigContainer ENCHANTMENTS_CONFIG = MANAGER.define("enchantments")
            .asSubConfig()
            .withManifest()
            .withIcon(Items.ENCHANTED_BOOK)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/enchanted_book.png"));

    public static final ConfigContainer CLIENT_CONFIG = MANAGER.define("client")
            .asSubConfig()
            .withManifest()
            .withIcon(Items.PAINTING)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/painting.png"));

    public static final ConfigContainer RESOURCES_CONFIG = MANAGER.define("resources")
            .asSubConfig()
            .withManifest()
            .withIcon(Items.KNOWLEDGE_BOOK)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/knowledge_book.png"));
    // endregion

    // region Categories
    private static final Category STATIONS = MANAGER.define("stations")
            .asCategory()
            .withManifest()
            .withIcon(DISTURBED_ALTAR_ICON_ID)
            .withFallbackTexture(DISTURBED_ALTAR_ICON_TEXTURE);

    private static final Category PROGRESSION = MANAGER.define("progression")
            .asCategory()
            .withManifest()
            .withIcon(Items.EXPERIENCE_BOTTLE)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/experience_bottle.png"));

    private static final Category INTEGRATION = MANAGER.define("integration")
            .asCategory()
            .withManifest()
            .withIcon(Items.SPYGLASS)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/spyglass.png"));

    private static final Category ENCHANTMENT_RULES = ENCHANTMENTS_CONFIG.define("rules")
            .asCategory()
            .withManifest()
            .withIcon(Items.ENCHANTED_BOOK)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/enchanted_book.png"));

    @SuppressWarnings("unused")
    public static final Category ENCHANTMENT = ENCHANTMENTS_CONFIG.define("enchantment")
            .asCategory()
            .withManifest()
            .withIcon(Items.WRITABLE_BOOK)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/writable_book.png"));

    private static final Category SCREENS = CLIENT_CONFIG.define("screens")
            .asCategory()
            .withManifest()
            .withIcon(PAGE_ICON_ID)
            .withFallbackTexture(PAGE_ICON_TEXTURE);

    private static final Category TOOLTIPS_AND_NAMING = CLIENT_CONFIG.define("tooltips_and_naming")
            .asCategory()
            .withManifest()
            .withIcon(Items.NAME_TAG)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/name_tag.png"));

    private static final Category BUILT_IN_PACKS = RESOURCES_CONFIG.define("built_in_packs")
            .asCategory()
            .withManifest()
            .withIcon(Items.KNOWLEDGE_BOOK)
            .withFallbackTexture(Identifier.withDefaultNamespace("textures/item/knowledge_book.png"));
    // endregion

    // region Groups & Sub-Groups — Stations
    private static final Group ENCHANTING_TABLE = STATIONS.define("enchanting_table").asGroup();
    private static final Group ENCHANT_MENU = STATIONS.define("enchant_menu").asGroup();

    private static final Group LECTERN = STATIONS.define("lectern").asGroup();
    private static final Group LECTERN_DIFFICULTY_AND_COSTS = LECTERN.define("difficulty_and_costs").asSubGroup();
    private static final Group LECTERN_ABORT_HANDLING = LECTERN.define("abort_handling").asSubGroup();
    private static final Group LECTERN_TOME_CONVERSION = LECTERN.define("tome_conversion").asSubGroup();

    private static final Group ANVIL = STATIONS.define("anvil").asGroup();
    // endregion

    // region Groups & Sub-Groups — Progression
    private static final Group EXPERIENCE = PROGRESSION.define("experience").asGroup();

    private static final Group TRADE = PROGRESSION.define("trade").asGroup();
    private static final Group TRADE_ENCHANTED_TOME = TRADE.define("enchanted_tome").asSubGroup();
    private static final Group TRADE_ENCHANTED_PAGE = TRADE.define("enchanted_page").asSubGroup();
    private static final Group TRADE_ENCHANTED_BOOK = TRADE.define("enchanted_book").asSubGroup();

    private static final Group ENTITY = PROGRESSION.define("entity").asGroup();
    private static final Group ENTITY_ENCHANTED_TOME = ENTITY.define("enchanted_tome").asSubGroup();
    private static final Group ENTITY_ENCHANTED_BOOK = ENTITY.define("enchanted_book").asSubGroup();
    private static final Group ENTITY_SPELLCASTING = ENTITY.define("spellcasting").asSubGroup();
    // endregion

    // region Groups — Integration
    private static final Group TOOLTIP_MODIFICATION = INTEGRATION.define("tooltip_modification").asGroup();
    private static final Group SCHOOL_VALIDATION = INTEGRATION.define("school_validation").asGroup();
    // endregion

    // region Groups & Sub-Groups — Enchantments
    private static final Group OVERRIDE = ENCHANTMENT_RULES.define("override").asGroup();
    private static final Group OVERRIDE_LEVELS_AND_CAPACITY = OVERRIDE.define("levels_and_capacity").asSubGroup();
    private static final Group OVERRIDE_TOMES = OVERRIDE.define("tomes").asSubGroup();
    private static final Group OVERRIDE_COST_BOUNDS = OVERRIDE.define("cost_bounds").asSubGroup();

    private static final Group COMBAT_RULES = ENCHANTMENT_RULES.define("combat_rules").asGroup();
    // endregion

    // region Groups & Sub-Groups — Client
    private static final Group ENCHANT_SCREEN = SCREENS.define("enchant_screen").asGroup();

    private static final Group SCRIBE_SCREEN = SCREENS.define("scribe_screen").asGroup();
    private static final Group SCRIBE_SCREEN_COLORS = SCRIBE_SCREEN.define("colors").asSubGroup();
    private static final Group SCRIBE_SCREEN_FORMATTING = SCRIBE_SCREEN.define("formatting").asSubGroup();

    private static final Group TOOLTIP_FORMATTING = TOOLTIPS_AND_NAMING.define("tooltip_formatting").asGroup();
    private static final Group TOOLTIP_FORMATTING_HEADERS = TOOLTIP_FORMATTING.define("headers").asSubGroup();
    private static final Group TOOLTIP_FORMATTING_ENCHANTMENTS = TOOLTIP_FORMATTING.define("enchantments").asSubGroup();
    private static final Group TOOLTIP_FORMATTING_DESCRIPTIONS = TOOLTIP_FORMATTING.define("descriptions").asSubGroup();

    private static final Group ARCANE_NAMING = TOOLTIPS_AND_NAMING.define("arcane_naming").asGroup();
    // endregion

    // region Groups — Built-in Packs
    public static final Group PACKS_CORE = BUILT_IN_PACKS.define("core_mechanics").asGroup();
    public static final Group PACKS_WORLD = BUILT_IN_PACKS.define("world_and_loot").asGroup();
    public static final Group PACKS_ADAPTATION = BUILT_IN_PACKS.define("adaptation_and_extras").asGroup();
    // endregion

    // region Enchanting Table Properties
    public static final Property<Boolean> ENABLE_ARCANE_RETRIBUTION = ENCHANTING_TABLE.define("arcane_retribution")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether or not trying to activate the altar with a book causes a violent explosion.")
            .register();

    public static final Property<Boolean> ENABLE_ALTAR_ACTIVATION_EFFECTS = ENCHANTING_TABLE.define("activation_effects")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether activating the enchanting altar should be spectacular or mundane.")
            .register();

    public static final Property<Boolean> ENABLE_MINEABLE_ENCHANTING_TABLE = ENCHANTING_TABLE.define("mineable_enchanting_table")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether the default enchanting table can be mined or instead drops its tome.")
            .register();
    // endregion

    // region Enchant Menu Properties
    public static final Property<Integer> SCROLL_STEP_SIZE = ENCHANT_MENU.define("scroll_step_size")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("How many enchantments are skipped when pressing the navigation buttons.")
            .register();

    public static final Property<UpgradeSourceType> UPGRADE_SOURCE_TYPE = ENCHANT_MENU.define("upgrade_source_type")
            .asProperty()
            .globalSide()
            .asEnum(UpgradeSourceType.EQUAL)
            .withComment("Defines the level requirement of the source item when upgrading enchantments at the Enchanting Altar.")
            .register();

    public static final Property<UpgradePriorityType> UPGRADE_PRIORITY_TYPE = ENCHANT_MENU.define("upgrade_priority_type")
            .asProperty()
            .globalSide()
            .asEnum(UpgradePriorityType.TRANSFER)
            .withComment("Defines the resolution behavior when a source item possesses a higher enchantment level than the target item.")
            .register();

    public static final Property<Integer> MAX_ENCHANTING_POWER = ENCHANT_MENU.define("max_enchanting_power")
            .asProperty()
            .globalSide()
            .asInteger(50)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("The maximum enchanting power the Enchanting Altar can utilize for slot generation and XP discounts.")
            .register();

    public static final Property<EnchantPowerHalvingType> ENCHANT_POWER_HALVING_TYPE = ENCHANT_MENU.define("enchant_power_halving_type")
            .asProperty()
            .globalSide()
            .asEnum(EnchantPowerHalvingType.PER_SLOT)
            .withComment("Defines how available enchanting power is halved across multiple enchantment slots (NONE, PER_TABLE_ROLL, PER_SLOT).")
            .register();
    // endregion

    // region Scribe Menu Properties
    public static final Property<ScribeVariant> SCRIBE_MINIGAME_VARIANT = LECTERN.define("scribe_minigame_variant")
            .asProperty()
            .globalSide()
            .asEnum(ScribeVariant.SUPERPOSITION)
            .withComment("Which variant of the Scribe minigame to play.")
            .register();

    public static final Property<Boolean> LETHAL_SCRIBING = LECTERN.define("lethal_scribing")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether losing a game of Scribe should be punished with a violent explosion or not.")
            .register();

    public static final Property<Integer> SCRIBE_FAILURE_DISPLAY_TIME = LECTERN.define("scribe_failure_display_time")
            .asProperty()
            .globalSide()
            .asInteger(10)
            .range(1, 60)
            .step(1)
            .withComment("How many seconds the failed grid is displayed before resetting (if Lethal Scribing is disabled).")
            .register();

    public static final Property<Integer> SCRIBE_MINE_SCALAR = LECTERN_DIFFICULTY_AND_COSTS.define("scribe_mine_scalar")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .range(1, 10)
            .step(1)
            .withComment("The multiplier for how many contradictions are added per enchantment level on the target.")
            .register();

    public static final Property<Float> SCRIBE_FUEL_COST_SCALAR = LECTERN_DIFFICULTY_AND_COSTS.define("scribe_fuel_cost_scalar")
            .asProperty()
            .globalSide()
            .asFloat(1.0F)
            .range(0.0F, 1.0F)
            .step(0.01F)
            .withComment("The multiplier for the lapis cost based on the number of contradictions. If 0, the cost is a constant 1.")
            .register();

    public static final Property<Integer> SCRIBE_XP_REWARD_SCALAR = LECTERN_DIFFICULTY_AND_COSTS.define("scribe_xp_reward_scalar")
            .asProperty()
            .globalSide()
            .asInteger(1)
            .range(0, 1000)
            .step(1)
            .withComment("The amount of XP points awarded per contradiction upon winning the Scribe minigame.")
            .register();

    public static final Property<AbortionRefundPolicy> SCRIBE_ABORTION_REFUND_POLICY = LECTERN_ABORT_HANDLING.define("abortion_refund_policy")
            .asProperty()
            .globalSide()
            .asEnum(AbortionRefundPolicy.UNTAGGED)
            .withComment("Controls when enchantment sources are processed during the Scribe minigame.")
            .register();

    public static final Property<Boolean> SCRIBE_REFUND_ENCHANT_FUEL = LECTERN_ABORT_HANDLING.define("refund_enchant_fuel")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether the Lapis Lazuli is refunded if the player aborts the Scribe minigame (i.e. processed at the end).")
            .register();

    public static final Property<TomeConversionUpgradeCondition> SCRIBE_TOME_CONVERSION_UPGRADE_CONDITION = LECTERN_TOME_CONVERSION.define("tome_conversion_upgrade_condition")
            .asProperty()
            .globalSide()
            .asEnum(TomeConversionUpgradeCondition.OVERLEVELED)
            .withComment("Determines at which enchantment level an Enchanted Book is converted into an Enchanted Tome when successfully upgrading an applied enchantment.")
            .register();

    public static final Property<Integer> SCRIBE_CUSTOM_TOME_CONVERSION_UPGRADE_LEVEL = LECTERN_TOME_CONVERSION.define("custom_tome_conversion_upgrade_level")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .range(2, Integer.MAX_VALUE)
            .step(1)
            .withComment("Sets the enchantment level at which an Enchanted Book is converted into an Enchanted Tome when successfully upgrading an applied enchantment. Only active if \"tome_conversion_upgrade_condition\" is set to CUSTOM.")
            .register();

    public static final Property<TomeConversionAppendCondition> SCRIBE_TOME_CONVERSION_APPEND_CONDITION = LECTERN_TOME_CONVERSION.define("tome_conversion_append_condition")
            .asProperty()
            .globalSide()
            .asEnum(TomeConversionAppendCondition.CAP)
            .withComment("Determines at which enchantment amount an Enchanted Book is converted into an Enchanted Tome when successfully appending a new enchantment.")
            .register();

    public static final Property<Integer> SCRIBE_CUSTOM_TOME_CONVERSION_APPEND_AMOUNT = LECTERN_TOME_CONVERSION.define("custom_tome_conversion_append_amount")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .range(2, Integer.MAX_VALUE)
            .step(1)
            .withComment("Sets the amount of enchantments at which an Enchanted Book is converted into an Enchanted Tome when successfully appending a new enchantment. Only active if \"tome_conversion_append_condition\" is set to CUSTOM.")
            .register();
    // endregion

    // region Anvil Properties
    public static final Property<Boolean> ENABLE_ANVIL_ENCHANTING = ANVIL.define("enchanting")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether items can be enchanted using the anvil.")
            .register();

    public static final Property<Boolean> ENABLE_ANVIL_XP_COST = ANVIL.define("xp_cost")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether using the anvil costs any xp.")
            .register();

    public static final Property<Integer> ANVIL_MAX_XP_COST = ANVIL.define("max_xp_cost")
            .asProperty()
            .globalSide()
            .asInteger(40)
            .range(0, Integer.MAX_VALUE)
            .step(1)
            .withComment("The xp cost limit at which using the anvil becomes \"Too Expensive!\".")
            .register();

    public static final Property<Integer> ANVIL_MAX_ITEM_COST = ANVIL.define("max_item_repair_cost")
            .asProperty()
            .globalSide()
            .asInteger(4)
            .range(1, 64)
            .step(1)
            .withComment("The maximum repair item cost for an item.")
            .register();

    public static final Property<Integer> ANVIL_REPAIR_BONUS = ANVIL.define("item_repair_bonus")
            .asProperty()
            .globalSide()
            .asInteger(12)
            .range(0, 100)
            .step(1)
            .withComment("Durability bonus (as percentage) added when combining damaged items.")
            .register();

    public static final Property<Float> ANVIL_BREAK_CHANCE = ANVIL.define("anvil_break_chance")
            .asProperty()
            .globalSide()
            .asFloat(0.12F)
            .range(0.F, 1.F)
            .step(0.01F)
            .withComment("Chance for the anvil to take damage on use.")
            .register();
    // endregion

    // region XP Properties
    public static final Property<Boolean> ENABLE_XP_MODIFICATIONS = EXPERIENCE.define("enable_xp_and_level_modifications")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether the XP requirement formula changes are applied or not.")
            .register();

    public static final Property<Integer> XP_GROWTH_FACTOR = EXPERIENCE.define("xp_growth_factor")
            .asProperty()
            .globalSide()
            .asInteger(1)
            .range(0, Integer.MAX_VALUE)
            .step(1)
            .withComment("XP requirement growth factor.")
            .register();

    public static final Property<Integer> XP_LEVEL_BRACKET_SIZE = EXPERIENCE.define("xp_level_bracket_size")
            .asProperty()
            .globalSide()
            .asInteger(2)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("Size of XP level brackets for growth calculation.")
            .register();

    public static final Property<Integer> XP_GROWTH_Y_OFFSET = EXPERIENCE.define("xp_growth_initial_value")
            .asProperty()
            .globalSide()
            .asInteger(2)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("Initial XP requirement value (Y-offset).")
            .register();

    public static final Property<Boolean> CAP_MAX_XP_LEVEL = EXPERIENCE.define("cap_max_xp_level")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether the player xp level should have a defined maximum or be unbound.")
            .register();

    public static final Property<Integer> XP_MAX_LEVEL = EXPERIENCE.define("xp_max_level")
            .asProperty()
            .globalSide()
            .asInteger(474)
            .range(0, Integer.MAX_VALUE)
            .step(1)
            .withComment("Maximum player level.")
            .register();
    // endregion

    // region Trade Properties
    public static final Property<Boolean> ENABLE_ENCHANTED_TOME_TRADES = TRADE_ENCHANTED_TOME.define("enable_enchanted_tome_trades")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether Librarians may trade Enchanted Tomes or not.")
            .register();

    public static final Property<List<Integer>> ENCHANTED_TOME_TRADE_LEVELS = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_levels")
            .asProperty()
            .globalSide()
            .asList(List.of(5), Codec.INT)
            .sizeRange(0, 5)
            .unique()
            .withValidator(levels -> levels.stream().allMatch(l -> l >= 1 && l <= 5), "Librarian profession levels must be between 1 and 5.")
            .withComment("The profession levels at which Librarians may trade Enchanted Tomes.")
            .register();

    public static final Property<List<Integer>> ENCHANTED_TOME_TRADE_XP = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_xp")
            .asProperty()
            .globalSide()
            .asList(List.of(0, 0, 0, 0, 0), Codec.INT)
            .sizeRange(1, 5)
            .withValidator(xp -> xp.stream().allMatch(v -> v >= 0), "Trade XP rewards must be 0 or greater.")
            .withComment("The amount of xp gained per Librarian profession level at which an Enchanted Tome trade is offered.")
            .register();

    public static final Property<Integer> ENCHANTED_TOME_TRADE_MIN_COST_MODIFIER = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_min_cost_modifier")
            .asProperty()
            .globalSide()
            .asInteger(64)
            .range(1, 64)
            .step(1)
            .withComment("The lower bound for calculating the base cost of Enchanted Tome trades.")
            .register();

    public static final Property<Integer> ENCHANTED_TOME_TRADE_MAX_COST_MODIFIER = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_max_cost_modifier")
            .asProperty()
            .globalSide()
            .asInteger(64)
            .min(ENCHANTED_TOME_TRADE_MIN_COST_MODIFIER)
            .max(64)
            .onBoundConflict(BoundConflictPolicy.PREFER_LOWER)
            .step(1)
            .withComment("The upper bound for calculating the base cost of Enchanted Tome trades.")
            .register();

    public static final Property<Float> ENCHANTED_TOME_TRADE_DEMAND_MARKUP = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_demand_markup")
            .asProperty()
            .globalSide()
            .asFloat(0.F)
            .range(0.F, 1.F)
            .step(0.01F)
            .withComment("The high-demand cost markup of Enchanted Tome trades.")
            .register();

    public static final Property<Boolean> ENABLE_ENCHANTED_TOME_SECONDARY_COST = TRADE_ENCHANTED_TOME.define("enable_enchanted_tome_trade_secondary_cost")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether Enchanted Tome trades should cost a secondary item.")
            .register();

    public static final Property<Item> ENCHANTED_TOME_SECONDARY_COST = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_secondary_cost")
            .asProperty()
            .globalSide()
            .asItem(Items.BOOK)
            .withComment("The secondary item required for purchasing an Enchanted Tome trade.")
            .register();

    public static final Property<Integer> ENCHANTED_TOME_TRADE_AMOUNT = TRADE_ENCHANTED_TOME.define("enchanted_tome_trade_amount")
            .asProperty()
            .globalSide()
            .asInteger(1)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("The amount of times an Enchanted Tome can be purchased until the Librarian is out of stock.")
            .register();

    public static final Property<Boolean> ALLOW_ENCHANTED_TOME_RESTOCK = TRADE_ENCHANTED_TOME.define("allow_enchanted_tome_restock")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether Librarians are allowed to restock their Enchanted Tome trade.")
            .register();

    public static final Property<Boolean> ENABLE_ENCHANTED_PAGE_TRADES = TRADE_ENCHANTED_PAGE.define("enable_enchanted_page_trades")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether Librarians can trade Enchanted Pages or not.")
            .register();

    public static final Property<List<Integer>> ENCHANTED_PAGE_TRADE_LEVELS = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_levels")
            .asProperty()
            .globalSide()
            .asList(List.of(1, 2), Codec.INT)
            .sizeRange(0, 5)
            .unique()
            .withValidator(levels -> levels.stream().allMatch(l -> l >= 1 && l <= 5), "Librarian profession levels must be between 1 and 5.")
            .withComment("The profession levels at which Librarians may trade Enchanted Pages.")
            .register();

    public static final Property<List<Integer>> ENCHANTED_PAGE_TRADE_XP = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_xp")
            .asProperty()
            .globalSide()
            .asList(List.of(2, 2, 2, 2, 2), Codec.INT)
            .sizeRange(1, 5)
            .withValidator(xp -> xp.stream().allMatch(v -> v >= 0), "Trade XP rewards must be 0 or greater.")
            .withComment("The amount of xp gained per Librarian profession level at which an Enchanted Page trade is offered.")
            .register();

    public static final Property<Integer> ENCHANTED_PAGE_TRADE_MIN_COST_MODIFIER = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_min_cost_modifier")
            .asProperty()
            .globalSide()
            .asInteger(1)
            .range(1, 64)
            .step(1)
            .withComment("The lower bound for calculating the base cost of Enchanted Page trades.")
            .register();

    public static final Property<Integer> ENCHANTED_PAGE_TRADE_MAX_COST_MODIFIER = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_max_cost_modifier")
            .asProperty()
            .globalSide()
            .asInteger(12)
            .min(ENCHANTED_PAGE_TRADE_MIN_COST_MODIFIER)
            .max(64)
            .onBoundConflict(BoundConflictPolicy.PREFER_LOWER)
            .step(1)
            .withComment("The upper bound for calculating the base cost of Enchanted Page trades.")
            .register();

    public static final Property<Float> ENCHANTED_PAGE_TRADE_DEMAND_MARKUP = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_demand_markup")
            .asProperty()
            .globalSide()
            .asFloat(0.05F)
            .range(0.F, 1.F)
            .step(0.01F)
            .withComment("The high-demand cost markup of Enchanted Page trades.")
            .register();

    public static final Property<Boolean> ENABLE_ENCHANTED_PAGE_SECONDARY_COST = TRADE_ENCHANTED_PAGE.define("enable_enchanted_page_trade_secondary_cost")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether Enchanted Page trades should cost a secondary item.")
            .register();

    public static final Property<Item> ENCHANTED_PAGE_SECONDARY_COST = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_secondary_cost")
            .asProperty()
            .globalSide()
            .asItem(Items.PAPER)
            .withComment("The secondary item required for purchasing an Enchanted Page trade.")
            .register();

    public static final Property<Integer> ENCHANTED_PAGE_TRADE_AMOUNT = TRADE_ENCHANTED_PAGE.define("enchanted_page_trade_amount")
            .asProperty()
            .globalSide()
            .asInteger(12)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("The amount of times an Enchanted Page can be purchased until the Librarian is out of stock.")
            .register();

    public static final Property<Boolean> ALLOW_ENCHANTED_PAGE_RESTOCK = TRADE_ENCHANTED_PAGE.define("allow_enchanted_page_restock")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether Librarians are allowed to restock their Enchanted Page trades.")
            .register();

    public static final Property<Boolean> DISABLE_ENCHANTED_BOOK_TRADES = TRADE_ENCHANTED_BOOK.define("disable_enchanted_book_trades")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether Enchanted Book trades should be removed at certain Librarian profession levels or not.")
            .register();

    public static final Property<List<Integer>> ENCHANTED_BOOK_TRADE_LEVELS = TRADE_ENCHANTED_BOOK.define("enchanted_book_trade_disable_levels")
            .asProperty()
            .globalSide()
            .asList(List.of(1), Codec.INT)
            .sizeRange(0, 5)
            .unique()
            .withValidator(levels -> levels.stream().allMatch(l -> l >= 1 && l <= 5), "Librarian profession levels must be between 1 and 5.")
            .withComment("The profession levels at which Librarians may not trade Enchanted Books.")
            .register();
    // endregion

    // region Entity Properties
    public static final Property<Double> ENCHANTED_TOME_HP = ENTITY_ENCHANTED_TOME.define("enchanted_tome_hp")
            .asProperty()
            .globalSide()
            .asDouble(40D)
            .range(1D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The HP value of Enchanted Tome Entities.")
            .register();

    public static final Property<Double> ENCHANTED_TOME_ARMOR = ENTITY_ENCHANTED_TOME.define("enchanted_tome_armor")
            .asProperty()
            .globalSide()
            .asDouble(12D)
            .range(0D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The Armor value of Enchanted Tome Entities.")
            .register();

    public static final Property<Double> ENCHANTED_TOME_ARMOR_TOUGHNESS = ENTITY_ENCHANTED_TOME.define("enchanted_tome_armor_toughness")
            .asProperty()
            .globalSide()
            .asDouble(0D)
            .range(0D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The Armor Toughness value of Enchanted Tome Entities.")
            .register();

    public static final Property<Double> ENCHANTED_TOME_FLYING_SPEED = ENTITY_ENCHANTED_TOME.define("enchanted_tome_flying_speed")
            .asProperty()
            .globalSide()
            .asDouble(0.5D)
            .range(0D, Double.MAX_VALUE)
            .step(0.05D)
            .withComment("The Flight Speed value of Enchanted Tome Entities.")
            .register();

    public static final Property<Double> ENCHANTED_TOME_MOVEMENT_SPEED = ENTITY_ENCHANTED_TOME.define("enchanted_tome_movement_speed")
            .asProperty()
            .globalSide()
            .asDouble(0.25D)
            .range(0D, Double.MAX_VALUE)
            .step(0.05D)
            .withComment("The Movement Speed value of Enchanted Tome Entities.")
            .register();

    public static final Property<Double> ENCHANTED_TOME_FOLLOW_RANGE = ENTITY_ENCHANTED_TOME.define("enchanted_tome_follow_range")
            .asProperty()
            .globalSide()
            .asDouble(32D)
            .range(0D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The Follow Range value of Enchanted Tome Entities.")
            .register();

    public static final Property<Double> ENCHANTED_BOOK_HP = ENTITY_ENCHANTED_BOOK.define("enchanted_book_hp")
            .asProperty()
            .globalSide()
            .asDouble(20D)
            .range(1D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The default HP value of Enchanted Book Entities.")
            .register();

    public static final Property<Double> ENCHANTED_BOOK_ARMOR = ENTITY_ENCHANTED_BOOK.define("enchanted_book_armor")
            .asProperty()
            .globalSide()
            .asDouble(4D)
            .range(0D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The default Armor value of Enchanted Book Entities.")
            .register();

    public static final Property<Double> ENCHANTED_BOOK_ARMOR_TOUGHNESS = ENTITY_ENCHANTED_BOOK.define("enchanted_book_armor_toughness")
            .asProperty()
            .globalSide()
            .asDouble(0D)
            .range(0D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The default Armor Toughness value of Enchanted Book Entities.")
            .register();

    public static final Property<Double> ENCHANTED_BOOK_FLYING_SPEED = ENTITY_ENCHANTED_BOOK.define("enchanted_book_flying_speed")
            .asProperty()
            .globalSide()
            .asDouble(0.5D)
            .range(0D, Double.MAX_VALUE)
            .step(0.05D)
            .withComment("The Flight Speed value of Enchanted Book Entities.")
            .register();

    public static final Property<Double> ENCHANTED_BOOK_MOVEMENT_SPEED = ENTITY_ENCHANTED_BOOK.define("enchanted_book_movement_speed")
            .asProperty()
            .globalSide()
            .asDouble(0.25D)
            .range(0D, Double.MAX_VALUE)
            .step(0.05D)
            .withComment("The Movement Speed value of Enchanted Book Entities.")
            .register();

    public static final Property<Double> ENCHANTED_BOOK_FOLLOW_RANGE = ENTITY_ENCHANTED_BOOK.define("enchanted_book_follow_range")
            .asProperty()
            .globalSide()
            .asDouble(32D)
            .range(0D, Double.MAX_VALUE)
            .step(1D)
            .withComment("The Follow Range value of Enchanted Book Entities.")
            .register();

    public static final Property<Boolean> ENABLE_SPELL_AREA_CLEARANCE_CHECKS = ENTITY_SPELLCASTING.define("enable_spell_area_clearance_checks")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Causes Enchanted Tome and Enchanted Book Entities to evaluate the area around their current target for collateral entities"
                       + "\nEnable this if your custom AI Spell data does not filter for #enchanting_overhauled:enchanted_tome_avoid_collateral.")
            .register();

    public static final Property<Integer> DEFENSIVE_ABSORPTION_AMOUNT = ENTITY_SPELLCASTING.define("defensive_absorption_amount")
            .asProperty()
            .globalSide()
            .asInteger(4)
            .range(0, Integer.MAX_VALUE)
            .step(1)
            .withComment("The amount of Absorption HP an Enchanted Tome or Enchanted Book Entity gains when casting a defensive spell.")
            .register();

    public static final Property<Integer> WEAKNESS_CAST_DURATION_TICKS = ENTITY_SPELLCASTING.define("weakness_cast_duration_ticks")
            .asProperty()
            .globalSide()
            .asInteger(600)
            .range(0, Integer.MAX_VALUE)
            .step(20)
            .withComment("The Weakness Potion Effect duration in ticks when an Enchanted Tome or Enchanted Book Entity casts a supportive spell on a hostile target.")
            .register();

    public static final Property<Integer> WEAKNESS_CAST_LEVEL = ENTITY_SPELLCASTING.define("weakness_cast_level")
            .asProperty()
            .globalSide()
            .asInteger(1)
            .range(0, 255)
            .step(1)
            .withComment("The Weakness Potion Effect level when an Enchanted Tome or Enchanted Book Entity casts a supportive spell on a hostile target.")
            .register();

    public static final Property<Integer> RESISTANCE_CAST_DURATION_TICKS = ENTITY_SPELLCASTING.define("resistance_cast_duration_ticks")
            .asProperty()
            .globalSide()
            .asInteger(600)
            .range(0, Integer.MAX_VALUE)
            .step(20)
            .withComment("The Resistance Potion Effect duration in ticks when an Enchanted Tome or Enchanted Book Entity casts a supportive spell on an ally.")
            .register();

    public static final Property<Integer> RESISTANCE_CAST_LEVEL = ENTITY_SPELLCASTING.define("resistance_cast_level")
            .asProperty()
            .globalSide()
            .asInteger(0)
            .range(0, 4)
            .step(1)
            .withComment("The Resistance Potion Effect level when an Enchanted Tome or Enchanted Book Entity casts a supportive spell on an ally.")
            .register();
    // endregion

    // region Integration Properties
    public static final Property<Boolean> ENABLE_TOOLTIP_MODIFICATIONS = TOOLTIP_MODIFICATION.define("enable")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether the Tooltip Formatter of Enchanting Overhauled should be enabled.")
            .register();

    public static final Property<Integer> TOOLTIP_FORMATTER_PRIORITY = TOOLTIP_MODIFICATION.define("formatter_priority")
            .asProperty()
            .globalSide()
            .asInteger(0)
            .range(Integer.MIN_VALUE, Integer.MAX_VALUE)
            .step(1)
            .withComment("The priority level of the Tooltip Formatter. Higher is earlier.")
            .register();

    public static final Property<ObfuscationLevel> OBFUSCATION_LEVEL = TOOLTIP_MODIFICATION.define("obfuscation_level")
            .asProperty()
            .globalSide()
            .asEnum(ObfuscationLevel.UNTAGGED)
            .withComment("Determines the level at which enchantment sources should be obfuscated.")
            .register();

    public static final Property<CurseConcealmentMode> CURSE_CONCEALMENT_MODE = TOOLTIP_MODIFICATION.define("curse_concealment_mode")
            .asProperty()
            .globalSide()
            .asEnum(CurseConcealmentMode.APPLIED)
            .withComment("Determines the component type to hide curses on.")
            .register();

    public static final Property<Boolean> ENABLE_ABERRANT_ENCHANTMENT_WARNING = SCHOOL_VALIDATION.define("enable_aberrant_enchantment_warning")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether operators and the server console are warned about unassigned (Aberrant) enchantments on startup, reload, and login.")
            .register();
    // endregion

    // region Enchantment Rules & Mirrored Combat Properties
    public static final Property<Boolean> NORMALIZE_ENCHANTMENT_MAX_LEVEL = OVERRIDE_LEVELS_AND_CAPACITY.define("normalize_max_level")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether the max level of scalable enchantments should be overridden by the \"max_level\" value.")
            .register();

    public static final Property<Integer> ENCHANTMENT_MAX_LEVEL = OVERRIDE_LEVELS_AND_CAPACITY.define("max_level")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .range(1, 3999)
            .step(1)
            .withComment("The maximum level an enchantment can be *naturally* obtained at.")
            .register();

    public static final Property<Integer> MAX_ENCHANTMENT_AMOUNT = OVERRIDE_LEVELS_AND_CAPACITY.define("max_enchantment_amount")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .range(1, Integer.MAX_VALUE)
            .step(1)
            .withComment("The maximum amount of enchantments an Item can entertain.")
            .register();

    public static final Property<Boolean> CURSES_COUNT_TOWARD_MAX_ENCHANTMENT_AMOUNT = OVERRIDE_LEVELS_AND_CAPACITY.define("curses_count_toward_max_enchantment_amount")
            .asProperty()
            .globalSide()
            .asBoolean(false)
            .withComment("Whether cursed enchantments count toward the \"max_enchantment_amount\" limit on an item.")
            .register();

    public static final Property<Integer> TOME_ENCHANTMENT_AMOUNT = OVERRIDE_TOMES.define("tome_enchantment_amount")
            .asProperty()
            .globalSide()
            .asInteger(3)
            .min(1)
            .max(MAX_ENCHANTMENT_AMOUNT)
            .onBoundConflict(BoundConflictPolicy.PREFER_UPPER)
            .step(1)
            .withComment("The amount of enchantments randomly generated Enchanted Tomes have. Bound by max_enchantment_amount.")
            .register();

    public static final Property<Boolean> CAN_TOMES_HAVE_GREATER_ENCHANTMENTS = OVERRIDE_TOMES.define("tomes_have_greater_enchantments")
            .asProperty()
            .globalSide()
            .asBoolean(true)
            .withComment("Whether Enchanted Tomes can contain enchantments of a higher level than *naturally* possible.")
            .register();

    public static final Property<Integer> GLOBAL_ENCHANTMENT_MIN_COST = OVERRIDE_COST_BOUNDS.define("min_cost")
            .asProperty()
            .globalSide()
            .asInteger(0)
            .range(0, Integer.MAX_VALUE)
            .step(1)
            .withComment("The global lower bound for the minimum cost of any enchantment.")
            .register();

    public static final Property<Integer> GLOBAL_ENCHANTMENT_MAX_COST = OVERRIDE_COST_BOUNDS.define("max_cost")
            .asProperty()
            .globalSide()
            .asInteger(Integer.MAX_VALUE)
            .min(GLOBAL_ENCHANTMENT_MIN_COST)
            .max(Integer.MAX_VALUE)
            .onBoundConflict(BoundConflictPolicy.PREFER_LOWER)
            .step(1)
            .withComment("The global upper bound for the maximum cost of any enchantment.")
            .register();

    public static final MirrorableProperty<Float> PROTECTION_NUMERATOR = COMBAT_RULES
            .mirrorProperty(johnsmith.enchantmentcore.config.Config.BOUNDED_PROTECTION_NUMERATOR, 30.0F);

    public static final MirrorableProperty<Float> PROTECTION_DENOMINATOR = COMBAT_RULES
            .mirrorProperty(johnsmith.enchantmentcore.config.Config.BOUNDED_PROTECTION_DENOMINATOR, 40.0F);
    // endregion

    // region Client — Enchant Screen Properties
    public static final Property<Boolean> USE_PLAIN_BACKGROUND = ENCHANT_SCREEN.define("use_plain_background")
            .asProperty()
            .clientSide()
            .asBoolean(false)
            .withComment("Whether the enchanting table buttons should be plain or have hidden messages.")
            .register();

    public static final Property<FormatApplicationMode> ENCHANTMENT_MENU_FORMAT_APPLICATION_MODE = ENCHANT_SCREEN.define("format_application_mode")
            .asProperty()
            .clientSide()
            .asEnum(FormatApplicationMode.ALL)
            .withComment("Determines where custom coloring and formatting rules are applied in the Enchanting Altar.")
            .register();

    public static final Property<ColoringMode> ENCHANTMENT_MENU_THEME_COLORING = ENCHANT_SCREEN.define("theme_coloring")
            .asProperty()
            .clientSide()
            .asEnum(ColoringMode.ENCHANTMENT)
            .withComment("Determines the name coloring mode by theme in the Enchanting Altar.")
            .register();

    public static final Property<ColoringMode> ENCHANTMENT_MENU_LEVEL_COLORING = ENCHANT_SCREEN.define("level_coloring")
            .asProperty()
            .clientSide()
            .asEnum(ColoringMode.ENCHANTMENT)
            .withComment("Determines the level coloring mode by level in the Enchanting Altar.")
            .register();

    public static final Property<Boolean> ENCHANTMENT_MENU_SHOW_FIRST_LEVEL = ENCHANT_SCREEN.define("show_first_level")
            .asProperty()
            .clientSide()
            .asBoolean(false)
            .withComment("Whether scaling enchantments should show their level numeral at level 1 in the Enchanting Altar.")
            .register();
    // endregion

    // region Client — Scribe Screen Properties
    public static final Property<Integer> UNREVEALED_GRID_COLOR = SCRIBE_SCREEN_COLORS.define("unrevealed_color")
            .asProperty()
            .clientSide()
            .asARGBColor(0x203E2613)
            .withComment("The ARGB color value for the borders of unrevealed cells on the Scribe grid.")
            .register();

    public static final Property<Integer> REVEALED_GRID_COLOR = SCRIBE_SCREEN_COLORS.define("revealed_color")
            .asProperty()
            .clientSide()
            .asARGBColor(0x00FFFFFF)
            .withComment("The ARGB color value for the background of revealed cells on the Scribe grid.")
            .register();

    public static final Property<Integer> SCRIBE_FAILURE_PROGRESS_COLOR = SCRIBE_SCREEN_COLORS.define("scribe_failure_progress_color")
            .asProperty()
            .clientSide()
            .asRGBColor(0xFF4444)
            .withComment("The color of the progress bar shown during a failed scribe display.")
            .register();

    public static final Property<FormatApplicationMode> SCRIBE_MENU_FORMAT_APPLICATION_MODE = SCRIBE_SCREEN_FORMATTING.define("format_application_mode")
            .asProperty()
            .clientSide()
            .asEnum(FormatApplicationMode.ALL)
            .withComment("Determines where custom coloring and formatting rules are applied in the Scribe Menu.")
            .register();

    public static final Property<ColoringMode> SCRIBE_MENU_THEME_COLORING = SCRIBE_SCREEN_FORMATTING.define("theme_coloring")
            .asProperty()
            .clientSide()
            .asEnum(ColoringMode.ENCHANTMENT)
            .withComment("Determines the name coloring mode by theme in the Scribe Menu.")
            .register();

    public static final Property<ColoringMode> SCRIBE_MENU_LEVEL_COLORING = SCRIBE_SCREEN_FORMATTING.define("level_coloring")
            .asProperty()
            .clientSide()
            .asEnum(ColoringMode.ENCHANTMENT)
            .withComment("Determines the level coloring mode by level in the Scribe Menu.")
            .register();

    public static final Property<Boolean> SCRIBE_MENU_SHOW_FIRST_LEVEL = SCRIBE_SCREEN_FORMATTING.define("show_first_level")
            .asProperty()
            .clientSide()
            .asBoolean(false)
            .withComment("Whether scaling enchantments should show their level numeral at level 1 in the Scribe Menu.")
            .register();
    // endregion

    // region Client — Tooltip Formatting & Arcane Naming Properties
    public static final Property<EnchantmentHeaderMode> ENCHANTMENT_HEADER_MODE = TOOLTIP_FORMATTING_HEADERS.define("enchantment_header_mode")
            .asProperty()
            .clientSide()
            .asEnum(EnchantmentHeaderMode.ALL)
            .withComment("Determines which Enchantment Component Headers to display.")
            .register();

    public static final Property<Integer> HEADER_COLOR_VALUE = TOOLTIP_FORMATTING_HEADERS.define("header_color")
            .asProperty()
            .clientSide()
            .asARGBColor(0xFFFFFF55)
            .withComment("The color of Enchantment Component Headers.")
            .register();

    public static final Property<ColoringMode> THEME_COLORING = TOOLTIP_FORMATTING_ENCHANTMENTS.define("theme_coloring")
            .asProperty()
            .clientSide()
            .asEnum(ColoringMode.ENCHANTMENT)
            .withComment("Determines the name coloring mode by theme.")
            .register();

    public static final Property<ColoringMode> LEVEL_COLORING_LEVEL = TOOLTIP_FORMATTING_ENCHANTMENTS.define("level_coloring")
            .asProperty()
            .clientSide()
            .asEnum(ColoringMode.ENCHANTMENT)
            .withComment("Determines the level coloring mode by level.")
            .register();

    public static final Property<Boolean> SHOW_FIRST_LEVEL = TOOLTIP_FORMATTING_ENCHANTMENTS.define("show_first_level")
            .asProperty()
            .clientSide()
            .asBoolean(false)
            .withComment("Whether scaling enchantments should show their level numeral at level 1.")
            .register();

    public static final Property<Boolean> ENABLE_DESCRIPTION = TOOLTIP_FORMATTING_DESCRIPTIONS.define("enable_description")
            .asProperty()
            .clientSide()
            .asBoolean(true)
            .withComment("Switch controlling the enchantment description.")
            .register();

    public static final Property<Integer> DESCRIPTION_COLOR = TOOLTIP_FORMATTING_DESCRIPTIONS.define("description_color")
            .asProperty()
            .clientSide()
            .asARGBColor(0xFFAAAAAA)
            .withComment("Controls the color of the description.")
            .register();

    public static final Property<Integer> DESCRIPTION_MAX_LINE_WIDTH = TOOLTIP_FORMATTING_DESCRIPTIONS.define("description_max_line_width")
            .asProperty()
            .clientSide()
            .asInteger(40)
            .range(10, 100)
            .step(1)
            .withComment("The character length to wrap enchantment descriptions at in tooltips.")
            .register();

    public static final Property<Integer> DESCRIPTION_INDENTATION_DEPTH = TOOLTIP_FORMATTING_DESCRIPTIONS.define("description_indentation_depth")
            .asProperty()
            .clientSide()
            .asInteger(2)
            .range(0, 10)
            .step(1)
            .withComment("The indentation depth for enchantment descriptions.")
            .register();

    public static final Property<Boolean> ENABLE_THEME_NAME_PREFIX = ARCANE_NAMING.define("enable_theme_name_prefix")
            .asProperty()
            .clientSide()
            .asBoolean(true)
            .withComment("Whether arcane items and flying book entities display their Enchantment Theme as a name prefix (e.g., \"Arcane\", \"Alpine\").")
            .register();

    public static final Property<Boolean> ENABLE_SCHOOL_NAME_SUFFIX = ARCANE_NAMING.define("enable_school_name_suffix")
            .asProperty()
            .clientSide()
            .asBoolean(true)
            .withComment("Whether arcane items and flying book entities display their Magic School as a name suffix (e.g., \"of Obliteration\").")
            .register();

    public static final Property<Boolean> ENABLE_ABERRANT_NAME_PREFIX = ARCANE_NAMING.define("enable_aberrant_name_prefix")
            .asProperty()
            .clientSide()
            .asBoolean(true)
            .withComment("Whether unassigned (Aberrant) arcane items and flying book entities display the \"Aberrant\" name prefix.")
            .register();
    // endregion

    // region Data & Resource Pack Inclusion Properties
    public static final Property<PackInclusionType> ENCHANTING_ALTAR_DATA_INCLUSION_TYPE = DataPacks.ENCHANTING_ALTAR.register();
    public static final Property<PackInclusionType> DEFAULT_ENCHANTMENT_THEMES_DATA_INCLUSION_TYPE = DataPacks.DEFAULT_ENCHANTMENT_THEMES.register();
    public static final Property<PackInclusionType> ENCHANTED_TOME_LOOT_INJECTION_DATA_INCLUSION_TYPE = DataPacks.ENCHANTED_TOME_LOOT_INJECTION.register();
    public static final Property<PackInclusionType> ENCHANTED_PAGE_LOOT_INJECTION_DATA_INCLUSION_TYPE = DataPacks.ENCHANTED_PAGE_LOOT_INJECTION.register();
    public static final Property<PackInclusionType> ENCHANTED_LIBRARY_DATA_INCLUSION_TYPE = DataPacks.ENCHANTED_LIBRARY.register();
    public static final Property<PackInclusionType> SCRIBES_RISE_DATA_INCLUSION_TYPE = DataPacks.SCRIBES_RISE.register();
    public static final Property<PackInclusionType> SCRIBE_MENU_DATA_INCLUSION_TYPE = DataPacks.SCRIBE_MENU.register();
    public static final Property<PackInclusionType> DEFAULT_ENCHANTMENT_SCHOOLS_DATA_INCLUSION_TYPE = DataPacks.DEFAULT_ENCHANTMENT_SCHOOLS.register();
    public static final Property<PackInclusionType> AI_SPELLS_DATA_INCLUSION_TYPE = DataPacks.AI_SPELLS.register();
    public static final Property<PackInclusionType> ADAPTED_DEFAULT_ENCHANTMENTS_DATA_INCLUSION_TYPE = DataPacks.ADAPTED_ENCHANTMENTS.register();
    public static final Property<PackInclusionType> CONFIGURABLE_ADAPTED_DEFAULT_ENCHANTMENTS_DATA_INCLUSION_TYPE = DataPacks.CONFIGURABLE_ADAPTED_ENCHANTMENTS.register();
    public static final Property<PackInclusionType> ENCHANTABLE_GOLDEN_APPLES_DATA_INCLUSION_TYPE = DataPacks.ENCHANTABLE_GOLDEN_APPLES.register();
    public static final Property<PackInclusionType> ENCHANTABLE_POTIONS_DATA_INCLUSION_TYPE = DataPacks.ENCHANTABLE_POTIONS.register();
    // endregion

    private Config() {}
}