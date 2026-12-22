package dev.eternal.threshold.item;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public enum BedrockArmorMaterial implements ArmorMaterial {
    INSTANCE;

    private static final int[] PROTECTION = {12, 18, 24, 14}; // boots, legs, chest, helm

    @Override
    public int getDurability(ArmorItem.Type type) {
        return 0; // Unbreakable in final bedrock forging
    }

    @Override
    public int getProtection(ArmorItem.Type type) {
        return PROTECTION[type.getEquipmentSlot().getEntitySlotId()];
    }

    @Override
    public int getEnchantability() {
        return 30;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(ModItems.BEDROCK_INGOT);
    }

    @Override
    public String getName() {
        return "eternal_threshold:bedrock_eternity";
    }

    @Override
    public float getToughness() {
        return 14.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.25F;
    }
}
