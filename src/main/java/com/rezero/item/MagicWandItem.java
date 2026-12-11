package com.rezero.item;

import com.rezero.registry.ModItems;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class MagicWandItem extends Item {
    public MagicWandItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack wand = user.getStackInHand(hand);

        if (user.getItemCooldownManager().isCoolingDown(this)) {
            return TypedActionResult.pass(wand);
        }

        if (!world.isClient) {
            if (!user.getAbilities().creativeMode && !consumeManaCrystal(user)) {
                user.sendMessage(Text.translatable("message.rezero.no_mana"), true);
                return TypedActionResult.fail(wand);
            }

            ServerWorld serverWorld = (ServerWorld) world;

            // Visual effect around the caster.
            serverWorld.spawnParticles(
                    ParticleTypes.FLAME,
                    user.getX(), user.getY() + 1.0, user.getZ(),
                    28, 0.65, 0.45, 0.65, 0.025
            );
            serverWorld.spawnParticles(
                    ParticleTypes.SMOKE,
                    user.getX(), user.getY() + 1.0, user.getZ(),
                    12, 0.45, 0.35, 0.45, 0.01
            );

            // Damage nearby living creatures, but never other players.
            for (var entity : world.getOtherEntities(user, user.getBoundingBox().expand(4.0))) {
                if (entity instanceof LivingEntity target && !(entity instanceof PlayerEntity)) {
                    target.damage(world.getDamageSources().magic(), 5.0F);
                    serverWorld.spawnParticles(
                            ParticleTypes.CRIT,
                            target.getX(), target.getBodyY(0.5), target.getZ(),
                            8, 0.25, 0.25, 0.25, 0.08
                    );
                }
            }

            user.sendMessage(Text.translatable("message.rezero.fire_cast"), true);
        }

        user.getItemCooldownManager().set(this, 40);
        return TypedActionResult.success(wand, world.isClient);
    }

    private boolean consumeManaCrystal(PlayerEntity player) {
        for (int slot = 0; slot < player.getInventory().size(); slot++) {
            ItemStack stack = player.getInventory().getStack(slot);

            if (stack.isOf(ModItems.MANA_CRYSTAL)) {
                stack.decrement(1);
                return true;
            }
        }

        return false;
    }
}
