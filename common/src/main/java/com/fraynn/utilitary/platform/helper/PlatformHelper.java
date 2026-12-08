package com.fraynn.utilitary.platform.helper;

import com.fraynn.utilitary.platform.ModInfo;
import com.fraynn.utilitary.platform.ModPlatform;
import com.fraynn.utilitary.platform.services.IPlatformHelper;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;

public interface PlatformHelper {
    RandomSource RANDOM = RandomSource.create();

    static ModPlatform getPlatform() {
        return IPlatformHelper.INSTANCE.getPlatform();
    }

    static boolean isModLoaded(String modId) {
        return IPlatformHelper.INSTANCE.isModLoaded(modId);
    }

    static @Nullable ModInfo getModInfo(String modId) {
        return IPlatformHelper.INSTANCE.getModInfo(modId);
    }

    static boolean isDevelopmentEnvironment() {
        return IPlatformHelper.INSTANCE.isDevelopmentEnvironment();
    }

    static Path getConfigPath() {
        return IPlatformHelper.INSTANCE.getConfigPath();
    }

    static Path getGamePath() {
        return IPlatformHelper.INSTANCE.getGamePath();
    }

    static Path getModsPath() {
        return IPlatformHelper.INSTANCE.getModsPath();
    }

    default String getPlatformName() {
        return IPlatformHelper.INSTANCE.getPlatformName();
    }

    default String getEnvironmentName() {
        return IPlatformHelper.INSTANCE.getEnvironmentName();
    }
}
