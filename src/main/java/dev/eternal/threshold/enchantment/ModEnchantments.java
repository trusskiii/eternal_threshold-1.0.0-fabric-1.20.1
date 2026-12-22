package dev.eternal.threshold.enchantment;

import dev.eternal.threshold.EternalThresholdMod;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentTarget;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModEnchantments {
    // Жнец душ (max 5) — Мечи, косы, копья
    public static final Enchantment SOUL_REAPER = registerEnchant("soul_reaper", Enchantment.Rarity.RARE, EnchantmentTarget.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 5);

    // Крушитель бедрока (max 3) — Молоты и кирки
    public static final Enchantment BEDROCK_PIERCER = registerEnchant("bedrock_piercer", Enchantment.Rarity.VERY_RARE, EnchantmentTarget.DIGGER, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 3);

    // Пламя Бездны (max 4) — Мечи и топоры
    public static final Enchantment ABYSS_FLAME = registerEnchant("abyss_flame", Enchantment.Rarity.VERY_RARE, EnchantmentTarget.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 4);

    // Кровавый исток (max 3) — Мечи и косы
    public static final Enchantment VAMPIRIC_EDGE = registerEnchant("vampiric_edge", Enchantment.Rarity.RARE, EnchantmentTarget.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 3);

    // Ускорение Хроноса (max 5) — Инструменты и броня
    public static final Enchantment CHRONOS_HASTE = registerEnchant("chronos_haste", Enchantment.Rarity.RARE, EnchantmentTarget.BREAKABLE, new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}, 5);

    // Зеркальное отражение (max 4) — Щиты и нагрудники
    public static final Enchantment MIRROR_DEFLECT = registerEnchant("mirror_deflect", Enchantment.Rarity.VERY_RARE, EnchantmentTarget.BREAKABLE, new EquipmentSlot[]{EquipmentSlot.OFFHAND, EquipmentSlot.CHEST}, 4);

    // Небесный оберег (max 4) — Вся броня
    public static final Enchantment CELESTIAL_WARD = registerEnchant("celestial_ward", Enchantment.Rarity.VERY_RARE, EnchantmentTarget.ARMOR, new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}, 4);

    // Гравитационный якорь (max 2) — Поножи и сапоги
    public static final Enchantment GRAVITY_ANCHOR = registerEnchant("gravity_anchor", Enchantment.Rarity.UNCOMMON, EnchantmentTarget.ARMOR_LEGS, new EquipmentSlot[]{EquipmentSlot.LEGS, EquipmentSlot.FEET}, 2);

    // Гроза драконов (max 5) — Мечи и луки
    public static final Enchantment DRAGON_BANE = registerEnchant("dragon_bane", Enchantment.Rarity.UNCOMMON, EnchantmentTarget.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 5);

    // Сифон эфира (max 3) — Мечи, луки, шлемы
    public static final Enchantment MANA_SIPHON = registerEnchant("mana_siphon", Enchantment.Rarity.UNCOMMON, EnchantmentTarget.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 3);

    // Морозный всплеск (max 3) — Топоры, алебарды, луки
    public static final Enchantment FROST_NOVA = registerEnchant("frost_nova", Enchantment.Rarity.RARE, EnchantmentTarget.BOW, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 3);

    // Квантовый размах (max 3) — Мечи, кирки, молоты
    public static final Enchantment QUANTUM_REACH = registerEnchant("quantum_reach", Enchantment.Rarity.RARE, EnchantmentTarget.DIGGER, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 3);

    // Термопереплавка (max 1) — Кирки и буры
    public static final Enchantment AUTO_SMELT = registerEnchant("auto_smelt", Enchantment.Rarity.COMMON, EnchantmentTarget.DIGGER, new EquipmentSlot[]{EquipmentSlot.MAINHAND}, 1);

    // Самовосстановление (max 3) — Любая экипировка
    public static final Enchantment ETERNAL_REPAIR = registerEnchant("eternal_repair", Enchantment.Rarity.UNCOMMON, EnchantmentTarget.BREAKABLE, new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}, 3);

    private static Enchantment registerEnchant(String name, Enchantment.Rarity rarity, EnchantmentTarget target, EquipmentSlot[] slots, int maxLevel) {
        return Registry.register(
                Registries.ENCHANTMENT,
                EternalThresholdMod.id(name),
                new Enchantment(rarity, target, slots) {
                    @Override
                    public int getMaxLevel() {
                        return maxLevel;
                    }
                }
        );
    }

    public static void register() {
        EternalThresholdMod.LOGGER.info("Registered {} custom enchantments", 14);
    }
}
