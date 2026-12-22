package dev.eternal.threshold.entity;

import java.util.function.Supplier;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.village.Merchant;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.world.World;

public class ModNpcEntity extends PathAwareEntity implements Merchant {
    private final Supplier<TradeOfferList> offersFactory;
    private TradeOfferList offers;
    private PlayerEntity customer;
    private int experience = 0;

    public ModNpcEntity(EntityType<? extends PathAwareEntity> entityType, World world, Supplier<TradeOfferList> offersFactory) {
        super(entityType, world);
        this.offersFactory = offersFactory;
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.5D));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(4, new LookAroundGoal(this));
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!this.getWorld().isClient && hand == Hand.MAIN_HAND && this.isAlive() && this.customer == null) {
            this.setCustomer(player);
            this.sendOffers(player, this.getDisplayName(), 1);
            return ActionResult.CONSUME;
        }
        return ActionResult.success(this.getWorld().isClient);
    }

    @Override
    public void setCustomer(PlayerEntity customer) {
        this.customer = customer;
    }

    @Override
    public PlayerEntity getCustomer() {
        return this.customer;
    }

    @Override
    public TradeOfferList getOffers() {
        if (this.offers == null) {
            this.offers = this.offersFactory.get();
        }
        return this.offers;
    }

    @Override
    public void setOffersFromServer(TradeOfferList offers) {
        this.offers = offers;
    }

    @Override
    public void trade(TradeOffer offer) {
        offer.use();
        this.playSound(this.getYesSound(), 1.0F, 1.0F);
    }

    @Override
    public void onSellingItem(ItemStack stack) {
        if (!this.getWorld().isClient) {
            this.playSound(this.getYesSound(), 1.0F, 1.0F);
        }
    }

    @Override
    public int getExperience() {
        return this.experience;
    }

    @Override
    public void setExperienceFromServer(int experience) {
        this.experience = experience;
    }

    @Override
    public boolean isLeveledMerchant() {
        return false;
    }

    @Override
    public SoundEvent getYesSound() {
        return SoundEvents.ENTITY_VILLAGER_YES;
    }

    @Override
    public boolean isClient() {
        return this.getWorld().isClient;
    }

    @Override
    public boolean canImmediatelyDespawn(double distanceSquared) {
        return false;
    }
}
