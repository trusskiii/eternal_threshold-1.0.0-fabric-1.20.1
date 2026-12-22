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

public class QuestBookItem extends Item {
    public QuestBookItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            world.playSound(null, user.getBlockPos(), SoundEvents.ITEM_BOOK_PAGE_TURN, SoundCategory.PLAYERS, 1.0F, 1.0F);
            user.sendMessage(Text.literal("═══ Хроника «Предел Вечности» (8 актов · 48 ч) ═══").formatted(Formatting.GOLD, Formatting.BOLD), false);
            user.sendMessage(Text.literal("§6Акт 1: §fКрай, Дракон и Сталь §7(4.5 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 2: §fЛеса Сумрака и Запретные Чары §7(5.5 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 3: §fПепел, Турбины и Кремний §7(6 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 4: §fКостяные Пустоши и Чума §7(6 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 5: §fКвантовая Цитадель и Плазма §7(6.5 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 6: §fЗеркальный Лабиринт §7(6 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 7: §fПантеон и Кузня Бедрока §7(6.5 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("§6Акт 8: §fСуд Тьмы и Света §7(7 ч)").formatted(Formatting.GOLD), false);
            user.sendMessage(Text.literal("Открывайте Свитки Актов (1–8), чтобы читать главы сюжета, и заглядывайте во вкладку Достижений (L)!").formatted(Formatting.GRAY), false);
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
