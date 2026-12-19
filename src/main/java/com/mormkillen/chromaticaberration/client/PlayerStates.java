package com.mormkillen.chromaticaberration.client;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.entity.passive.HappyGhastEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.util.List;
import java.util.Set;

public final class PlayerStates {
    public static final String MOVEMENT = "movement";
    public static final String POSE = "pose";
    public static final String RIDING = "riding";
    public static final String ENVIRONMENT = "environment";

    private static final String WALKING = "walking";
    private static final String SPRINTING = "sprinting";
    private static final String SNEAKING = "sneaking";
    private static final String CRAWLING = "crawling";
    private static final String JUMPING = "jumping";
    private static final String FALLING = "falling";
    private static final String SWIMMING = "swimming";
    private static final String UNDERWATER_MOVEMENT = "underwater_movement";
    private static final String FLOATING = "floating";
    private static final String ELYTRA = "elytra";
    private static final String CREATIVE_FLYING = "creative_flying";
    private static final String SPECTATOR_FLYING = "spectator_flying";
    private static final String CLIMBING = "climbing";
    private static final String VINE_CLIMBING = "vine_climbing";
    private static final String POSE_STANDING = "pose_standing";
    private static final String POSE_CROUCHING = "pose_crouching";
    private static final String POSE_SWIMMING = "pose_swimming";
    private static final String POSE_FALL_FLYING = "pose_fall_flying";
    private static final String POSE_SLEEPING = "pose_sleeping";
    private static final String SPIN_ATTACK = "spin_attack";
    private static final String SPEAR_CHARGE = "spear_charge";
    private static final String RIDE_HORSE = "ride_horse";
    private static final String RIDE_PIG = "ride_pig";
    private static final String RIDE_STRIDER = "ride_strider";
    private static final String RIDE_BOAT = "ride_boat";
    private static final String RIDE_MINECART = "ride_minecart";
    private static final String RIDE_CAMEL = "ride_camel";
    private static final String RIDE_HAPPY_GHAST = "ride_happy_ghast";
    private static final String RIDE_OTHER = "ride_other";
    private static final String UNDERWATER = "underwater";
    private static final String IN_LAVA = "in_lava";
    private static final String NAUSEA = "nausea";
    private static final String NIGHT_VISION = "night_vision";
    private static final String WATER_BREATHING = "water_breathing";
    private static final String HURT = "hurt";
    private static final String VIEW_BOBBING = "view_bobbing";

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

    public static boolean matches(MinecraftClient client, Set<String> selected) {
        if (selected == null || selected.isEmpty()) {
            return false;
        }
        ClientPlayerEntity player = client.player;
        if (player == null) {
            return false;
        }
        for (String id : selected) {
            if (isActive(client, player, id)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isActive(MinecraftClient client, ClientPlayerEntity player, String id) {
        Vec3d velocity = player.getVelocity();
        double horizontal = Math.hypot(velocity.x, velocity.z);
        EntityPose pose = player.getPose();
        Entity vehicle = player.getVehicle();

        return switch (id) {
            case WALKING -> player.isOnGround() && horizontal > 0.06
                    && !player.isSprinting() && !player.isSneaking();
            case SPRINTING -> player.isSprinting();
            case SNEAKING -> player.isSneaking();
            case CRAWLING -> player.isCrawling();
            case JUMPING -> !player.isOnGround() && velocity.y > 0.0
                    && !player.isGliding() && !player.isSwimming() && !player.isClimbing();
            case FALLING -> !player.isOnGround() && velocity.y < -0.1
                    && !player.isGliding() && !player.isSwimming() && !player.isClimbing();
            case SWIMMING -> player.isSwimming();
            case UNDERWATER_MOVEMENT -> player.isSubmergedInWater() && horizontal > 0.02;
            case FLOATING -> player.isTouchingWater() && !player.isSubmergedInWater();
            case ELYTRA -> player.isGliding();
            case CREATIVE_FLYING -> player.isCreative() && player.getAbilities().flying;
            case SPECTATOR_FLYING -> player.isSpectator();
            case CLIMBING -> player.isClimbing() && player.getEntityWorld()
                    .getBlockState(player.getBlockPos()).isOf(Blocks.LADDER);
            case VINE_CLIMBING -> player.isClimbing() && isVine(player);
            case POSE_STANDING -> pose == EntityPose.STANDING;
            case POSE_CROUCHING -> pose == EntityPose.CROUCHING;
            case POSE_SWIMMING -> pose == EntityPose.SWIMMING;
            case POSE_FALL_FLYING -> pose == EntityPose.GLIDING;
            case POSE_SLEEPING -> pose == EntityPose.SLEEPING;
            case SPIN_ATTACK -> player.isUsingRiptide();
            case SPEAR_CHARGE -> player.isUsingItem()
                    && player.getActiveItem().isIn(ItemTags.SPEARS);
            case RIDE_HORSE -> vehicle instanceof AbstractHorseEntity && !(vehicle instanceof CamelEntity);
            case RIDE_PIG -> vehicle instanceof PigEntity;
            case RIDE_STRIDER -> vehicle instanceof StriderEntity;
            case RIDE_BOAT -> vehicle instanceof BoatEntity;
            case RIDE_MINECART -> vehicle instanceof AbstractMinecartEntity;
            case RIDE_CAMEL -> vehicle instanceof CamelEntity;
            case RIDE_HAPPY_GHAST -> vehicle instanceof HappyGhastEntity;
            case RIDE_OTHER -> vehicle != null && !(vehicle instanceof AbstractHorseEntity)
                    && !(vehicle instanceof PigEntity) && !(vehicle instanceof StriderEntity)
                    && !(vehicle instanceof BoatEntity) && !(vehicle instanceof AbstractMinecartEntity)
                    && !(vehicle instanceof HappyGhastEntity);
            case UNDERWATER -> player.isSubmergedInWater();
            case IN_LAVA -> player.isInLava();
            case NAUSEA -> player.hasStatusEffect(StatusEffects.NAUSEA);
            case NIGHT_VISION -> player.hasStatusEffect(StatusEffects.NIGHT_VISION);
            case WATER_BREATHING -> player.hasStatusEffect(StatusEffects.WATER_BREATHING);
            case HURT -> player.hurtTime > 0;
            case VIEW_BOBBING -> client.options.getBobView().getValue() && horizontal > 0.02;
            default -> false;
        };
    }

    private static boolean isVine(ClientPlayerEntity player) {
        return player.getEntityWorld().getBlockState(player.getBlockPos()).isOf(Blocks.VINE)
                || player.getEntityWorld().getBlockState(player.getBlockPos()).isOf(Blocks.WEEPING_VINES)
                || player.getEntityWorld().getBlockState(player.getBlockPos()).isOf(Blocks.TWISTING_VINES);
    }
}
