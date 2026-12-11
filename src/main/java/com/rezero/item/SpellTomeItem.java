package com.rezero.item;

import com.rezero.registry.ModItems;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SpellTomeItem extends Item {
    public enum Spell { FIRE, ICE, WIND, HEAL, LIGHTNING, SHADOW, BARRIER, WATER }
    private final Spell spell;

    public SpellTomeItem(Settings settings, Spell spell) {
        super(settings.maxCount(1));
        this.spell = spell;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.getItemCooldownManager().isCoolingDown(this)) return TypedActionResult.pass(stack);
        if (!world.isClient) {
            if (!user.getAbilities().creativeMode && !consumeMana(user)) {
                user.sendMessage(Text.translatable("message.rezero.no_mana"), true);
                return TypedActionResult.fail(stack);
            }
            ServerWorld sw = (ServerWorld) world;
            switch (spell) {
                case FIRE -> {
                    sw.spawnParticles(ParticleTypes.FLAME, user.getX(), user.getY()+1, user.getZ(), 45, 1.8, 0.8, 1.8, 0.04);
                    sw.spawnParticles(ParticleTypes.SMOKE, user.getX(), user.getY()+1, user.getZ(), 18, 1.5, 0.5, 1.5, 0.02);
                    affectNearby(user, 4.5, target -> target.damage(world.getDamageSources().magic(), 7.0F));
                    user.sendMessage(Text.translatable("message.rezero.fire_cast"), true);
                }
                case ICE -> {
                    sw.spawnParticles(ParticleTypes.SNOWFLAKE, user.getX(), user.getY()+1, user.getZ(), 55, 2, 1, 2, 0.03);
                    affectNearby(user, 6.0, target -> {
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 2));
                        target.damage(world.getDamageSources().magic(), 3.0F);
                    });
                    user.sendMessage(Text.translatable("message.rezero.ice_cast"), true);
                }
                case WIND -> {
                    sw.spawnParticles(ParticleTypes.CLOUD, user.getX(), user.getY()+1, user.getZ(), 60, 2.2, 0.8, 2.2, 0.12);
                    affectNearby(user, 5.0, target -> {
                        double dx = target.getX()-user.getX(), dz = target.getZ()-user.getZ();
                        double len = Math.max(0.1, Math.sqrt(dx*dx+dz*dz));
                        target.addVelocity(dx/len*1.25, 0.55, dz/len*1.25);
                        target.velocityModified = true;
                    });
                    user.sendMessage(Text.translatable("message.rezero.wind_cast"), true);
                }
                case HEAL -> {
                    user.heal(8.0F);
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1));
                    sw.spawnParticles(ParticleTypes.HAPPY_VILLAGER, user.getX(), user.getY()+1, user.getZ(), 35, 0.8, 0.8, 0.8, 0.04);
                    user.sendMessage(Text.translatable("message.rezero.heal_cast"), true);
                }
                case LIGHTNING -> {
                    sw.spawnParticles(ParticleTypes.ELECTRIC_SPARK, user.getX(), user.getY()+1, user.getZ(), 70, 2.0, 1.0, 2.0, 0.12);
                    affectNearby(user, 7.0, target -> target.damage(world.getDamageSources().magic(), 9.0F));
                    user.sendMessage(Text.translatable("message.rezero.lightning_cast"), true);
                }
                case SHADOW -> {
                    sw.spawnParticles(ParticleTypes.PORTAL, user.getX(), user.getY()+1, user.getZ(), 65, 1.8, 0.9, 1.8, 0.08);
                    affectNearby(user, 6.0, target -> {
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 80, 0));
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 100, 1));
                    });
                    user.sendMessage(Text.translatable("message.rezero.shadow_cast"), true);
                }
                case BARRIER -> {
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 240, 1));
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 240, 1));
                    sw.spawnParticles(ParticleTypes.END_ROD, user.getX(), user.getY()+1, user.getZ(), 55, 1.0, 1.0, 1.0, 0.06);
                    user.sendMessage(Text.translatable("message.rezero.barrier_cast"), true);
                }
                case WATER -> {
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 600, 0));
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 120, 0));
                    sw.spawnParticles(ParticleTypes.BUBBLE, user.getX(), user.getY()+1, user.getZ(), 55, 1.0, 1.0, 1.0, 0.08);
                    user.sendMessage(Text.translatable("message.rezero.water_cast"), true);
                }
                case LIGHTNING -> {
                    sw.spawnParticles(ParticleTypes.ELECTRIC_SPARK, user.getX(), user.getY()+1, user.getZ(), 70, 2.0, 1.0, 2.0, 0.12);
                    affectNearby(user, 7.0, target -> target.damage(world.getDamageSources().magic(), 9.0F));
                    user.sendMessage(Text.translatable("message.rezero.lightning_cast"), true);
                }
                case SHADOW -> {
                    sw.spawnParticles(ParticleTypes.PORTAL, user.getX(), user.getY()+1, user.getZ(), 65, 1.8, 0.9, 1.8, 0.08);
                    affectNearby(user, 6.0, target -> {
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 80, 0));
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 100, 1));
                    });
                    user.sendMessage(Text.translatable("message.rezero.shadow_cast"), true);
                }
                case BARRIER -> {
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 240, 1));
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 240, 1));
                    sw.spawnParticles(ParticleTypes.END_ROD, user.getX(), user.getY()+1, user.getZ(), 55, 1.0, 1.0, 1.0, 0.06);
                    user.sendMessage(Text.translatable("message.rezero.barrier_cast"), true);
                }
                case WATER -> {
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 600, 0));
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 120, 0));
                    sw.spawnParticles(ParticleTypes.BUBBLE, user.getX(), user.getY()+1, user.getZ(), 55, 1.0, 1.0, 1.0, 0.08);
                    user.sendMessage(Text.translatable("message.rezero.water_cast"), true);
                }
                case LIGHTNING -> {
                    sw.spawnParticles(ParticleTypes.ELECTRIC_SPARK, user.getX(), user.getY()+1, user.getZ(), 70, 2.0, 1.0, 2.0, 0.12);
                    affectNearby(user, 7.0, target -> target.damage(world.getDamageSources().magic(), 9.0F));
                    user.sendMessage(Text.translatable("message.rezero.lightning_cast"), true);
                }
                case SHADOW -> {
                    sw.spawnParticles(ParticleTypes.PORTAL, user.getX(), user.getY()+1, user.getZ(), 65, 1.8, 0.9, 1.8, 0.08);
                    affectNearby(user, 6.0, target -> {
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 80, 0));
                        target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 100, 1));
                    });
                    user.sendMessage(Text.translatable("message.rezero.shadow_cast"), true);
                }
                case BARRIER -> {
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 240, 1));
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 240, 1));
                    sw.spawnParticles(ParticleTypes.END_ROD, user.getX(), user.getY()+1, user.getZ(), 55, 1.0, 1.0, 1.0, 0.06);
                    user.sendMessage(Text.translatable("message.rezero.barrier_cast"), true);
                }
                case WATER -> {
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 600, 0));
                    user.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 120, 0));
                    sw.spawnParticles(ParticleTypes.BUBBLE, user.getX(), user.getY()+1, user.getZ(), 55, 1.0, 1.0, 1.0, 0.08);
                    user.sendMessage(Text.translatable("message.rezero.water_cast"), true);
                }
            }
        }
        user.getItemCooldownManager().set(this, spell == Spell.HEAL || spell == Spell.BARRIER || spell == Spell.WATER ? 160 : 80);
        return TypedActionResult.success(stack, world.isClient);
    }

    private void affectNearby(PlayerEntity user, double radius, java.util.function.Consumer<LivingEntity> action) {
        for (var entity : user.getWorld().getOtherEntities(user, user.getBoundingBox().expand(radius))) {
            if (entity instanceof LivingEntity target && !(target instanceof PlayerEntity)) action.accept(target);
        }
    }

    private boolean consumeMana(PlayerEntity player) {
        for (int i=0; i<player.getInventory().size(); i++) {
            ItemStack item = player.getInventory().getStack(i);
            if (item.isOf(ModItems.MANA_CRYSTAL)) { item.decrement(1); return true; }
        }
        return false;
    }
}
