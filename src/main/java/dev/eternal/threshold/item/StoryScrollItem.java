package dev.eternal.threshold.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class StoryScrollItem extends Item {
    private final int actNumber;
    private final String title;
    private final String subtitle;
    private final String description;
    private final String[] milestones;

    public StoryScrollItem(Settings settings, int actNumber, String title, String subtitle, String description, String[] milestones) {
        super(settings);
        this.actNumber = actNumber;
        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
        this.milestones = milestones;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            world.playSound(null, user.getBlockPos(), SoundEvents.ITEM_BOOK_PAGE_TURN, SoundCategory.PLAYERS, 1.0F, 1.05F);
            user.sendMessage(Text.literal("═══ Акт " + this.actNumber + ": " + this.title + " ═══").formatted(Formatting.GOLD, Formatting.BOLD), false);
            user.sendMessage(Text.literal(this.subtitle).formatted(Formatting.YELLOW), false);
            user.sendMessage(Text.literal(this.description).formatted(Formatting.GRAY), false);
            for (String m : this.milestones) {
                user.sendMessage(Text.literal("• " + m).formatted(Formatting.WHITE), false);
            }
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
