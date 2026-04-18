package com.github.darkpred.nocreativedrift;

import net.minecraft.client.entity.EntityPlayerSP;

public class DriftUtil {
    private static final float EPSILON = 1.0E-5f;

    private boolean keyJumpPressed = false;
    private boolean keySneakPressed = false;

    public void onClientPlayerTick(EntityPlayerSP player) {
        boolean creative = player.capabilities.isCreativeMode;
        if ((NoCreativeDrift.CONFIG.enableNonCreativeDrift() || creative) && player.capabilities.isFlying) {
            stopDrift(player);
        }
    }

    private void stopDrift(EntityPlayerSP player) {
        stopHorizontalDrift(player);
        if (!NoCreativeDrift.CONFIG.disableVerticalDrift) {
            return;
        }
        if (keyJumpPressed && !player.movementInput.jump) {
            player.motionY = 0;
            keyJumpPressed = false;
        } else if (player.movementInput.jump) {
            keyJumpPressed = true;
        }
        if (keySneakPressed && !player.movementInput.sneak) {
            player.motionY = 0;
            keySneakPressed = false;
        } else if (player.movementInput.sneak) {
            keySneakPressed = true;
        }
    }

    private void stopHorizontalDrift(EntityPlayerSP player) {
        if (!horizontalControlsUsed(player)) {
            player.motionX = 0;
            player.motionZ = 0;
        }
    }

    private boolean horizontalControlsUsed(EntityPlayerSP player) {
        return Math.abs(player.movementInput.moveForward) > EPSILON
                || Math.abs(player.movementInput.moveStrafe) > EPSILON;
    }
}
