package com.mormkillen.chromaticaberration.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Set;

/**
 * Player states that can be used as trigger conditions in this version.
 */
public final class PlayerStates {
    public static final String MOVEMENT = "movement";
    public static final String POSE = "pose";
    public static final String RIDING = "riding";
    public static final String ENVIRONMENT = "environment";

    public static final String WALKING = "walking";
    public static final String SPRINTING = "sprinting";
    public static final String SNEAKING = "sneaking";
    public static final String CRAWLING = "crawling";
    public static final String JUMPING = "jumping";
    public static final String FALLING = "falling";
    public static final String SWIMMING = "swimming";
    public static final String UNDERWATER_MOVEMENT = "underwater_movement";
    public static final String FLOATING = "floating";
    public static final String ELYTRA = "elytra";
    public static final String CREATIVE_FLYING = "creative_flying";
    public static final String SPECTATOR_FLYING = "spectator_flying";
    public static final String CLIMBING = "climbing";
    public static final String VINE_CLIMBING = "vine_climbing";

    public static final String POSE_STANDING = "pose_standing";
    public static final String POSE_CROUCHING = "pose_crouching";
    public static final String POSE_SWIMMING = "pose_swimming";
    public static final String POSE_FALL_FLYING = "pose_fall_flying";
    public static final String POSE_SLEEPING = "pose_sleeping";
    public static final String SPIN_ATTACK = "spin_attack";
    public static final String SPEAR_CHARGE = "spear_charge";

    public static final String RIDE_HORSE = "ride_horse";
    public static final String RIDE_PIG = "ride_pig";
    public static final String RIDE_STRIDER = "ride_strider";
    public static final String RIDE_BOAT = "ride_boat";
    public static final String RIDE_MINECART = "ride_minecart";
    public static final String RIDE_CAMEL = "ride_camel";
    public static final String RIDE_HAPPY_GHAST = "ride_happy_ghast";
    public static final String RIDE_OTHER = "ride_other";

    public static final String UNDERWATER = "underwater";
    public static final String IN_LAVA = "in_lava";
    public static final String NAUSEA = "nausea";
    public static final String NIGHT_VISION = "night_vision";
    public static final String WATER_BREATHING = "water_breathing";
    public static final String HURT = "hurt";
    public static final String VIEW_BOBBING = "view_bobbing";

    public static final List<Group> GROUPS = List.of(
            new Group(MOVEMENT, List.of(
                    WALKING, SPRINTING, SNEAKING, CRAWLING, JUMPING, FALLING, SWIMMING,
                    UNDERWATER_MOVEMENT, FLOATING, ELYTRA, CREATIVE_FLYING, SPECTATOR_FLYING,
                    CLIMBING, VINE_CLIMBING)),
            new Group(POSE, List.of(
                    POSE_STANDING, POSE_CROUCHING, POSE_SWIMMING, POSE_FALL_FLYING,
                    POSE_SLEEPING, SPIN_ATTACK, SPEAR_CHARGE)),
            new Group(RIDING, List.of(
                    RIDE_HORSE, RIDE_PIG, RIDE_STRIDER, RIDE_BOAT, RIDE_MINECART,
                    RIDE_CAMEL, RIDE_HAPPY_GHAST, RIDE_OTHER)),
            new Group(ENVIRONMENT, List.of(
                    UNDERWATER, IN_LAVA, NAUSEA, NIGHT_VISION, WATER_BREATHING, HURT,
                    VIEW_BOBBING)));

    private PlayerStates() {
    }

    public record Group(String id, List<String> states) {
    }

    public static boolean isValid(String id) {
        if (id == null) {
            return false;
        }
        for (Group group : GROUPS) {
            if (group.states().contains(id)) {
                return true;
            }
        }
        return false;
    }

    /** True when at least one of the selected conditions is currently active. */
    public static boolean matches(Minecraft minecraft, Set<String> selected) {
        if (selected == null || selected.isEmpty()) {
            return false;
        }
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return false;
        }
        for (String id : selected) {
            if (isActive(minecraft, player, id)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isActive(Minecraft minecraft, LocalPlayer player, String id) {
        Vec3 velocity = player.getDeltaMovement();
        double horizontal = Math.hypot(velocity.x, velocity.z);
        Pose pose = player.getPose();
        Entity vehicle = player.getVehicle();

        return switch (id) {
            case WALKING -> player.onGround() && horizontal > 0.06
                    && !player.isSprinting() && pose != Pose.CROUCHING;
            case SPRINTING -> player.isSprinting();
            case SNEAKING -> pose == Pose.CROUCHING;
            case CRAWLING -> pose == Pose.SWIMMING && !player.isInWater();
            case JUMPING -> !player.onGround() && velocity.y > 0.0
                    && !player.isFallFlying() && !player.isSwimming() && !player.onClimbable();
            case FALLING -> !player.onGround() && velocity.y < -0.1
                    && !player.isFallFlying() && !player.isSwimming() && !player.onClimbable();
            case SWIMMING -> player.isSwimming();
            case UNDERWATER_MOVEMENT -> player.isUnderWater() && horizontal > 0.02;
            case FLOATING -> player.isInWater() && !player.isUnderWater();
            case ELYTRA -> player.isFallFlying();
            case CREATIVE_FLYING -> player.isCreative() && player.getAbilities().flying;
            case SPECTATOR_FLYING -> player.isSpectator();
            case CLIMBING -> player.onClimbable() && player.level()
                    .getBlockState(player.blockPosition()).is(Blocks.LADDER);
            case VINE_CLIMBING -> player.onClimbable() && isVine(player);
            case POSE_STANDING -> pose == Pose.STANDING;
            case POSE_CROUCHING -> pose == Pose.CROUCHING;
            case POSE_SWIMMING -> pose == Pose.SWIMMING;
            case POSE_FALL_FLYING -> pose == Pose.FALL_FLYING;
            case POSE_SLEEPING -> pose == Pose.SLEEPING;
            case SPIN_ATTACK -> player.isAutoSpinAttack();
            case SPEAR_CHARGE -> player.isUsingItem() && player.getUseItem().is(ItemTags.SPEARS);
            case RIDE_HORSE -> vehicle instanceof AbstractHorse && !(vehicle instanceof Camel);
            case RIDE_PIG -> vehicle instanceof Pig;
            case RIDE_STRIDER -> vehicle instanceof Strider;
            case RIDE_BOAT -> vehicle instanceof Boat;
            case RIDE_MINECART -> vehicle instanceof AbstractMinecart;
            case RIDE_CAMEL -> vehicle instanceof Camel;
            case RIDE_HAPPY_GHAST -> vehicle instanceof HappyGhast;
            case RIDE_OTHER -> vehicle != null && !(vehicle instanceof AbstractHorse)
                    && !(vehicle instanceof Pig) && !(vehicle instanceof Strider)
                    && !(vehicle instanceof Boat) && !(vehicle instanceof AbstractMinecart)
                    && !(vehicle instanceof HappyGhast);
            case UNDERWATER -> player.isUnderWater();
            case IN_LAVA -> player.isInLava();
            case NAUSEA -> player.hasEffect(MobEffects.NAUSEA);
            case NIGHT_VISION -> player.hasEffect(MobEffects.NIGHT_VISION);
            case WATER_BREATHING -> player.hasEffect(MobEffects.WATER_BREATHING);
            case HURT -> player.hurtTime > 0;
            case VIEW_BOBBING -> minecraft.options.bobView().get() && horizontal > 0.02;
            default -> false;
        };
    }

    private static boolean isVine(LocalPlayer player) {
        BlockPos position = player.blockPosition();
        return player.level().getBlockState(position).is(Blocks.VINE)
                || player.level().getBlockState(position).is(Blocks.WEEPING_VINES)
                || player.level().getBlockState(position).is(Blocks.TWISTING_VINES);
    }
}
