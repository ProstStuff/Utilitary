package com.fraynn.utilitary.platform.services;

import com.fraynn.utilitary.platform.ModInfo;
import com.fraynn.utilitary.platform.ModPlatform;
import com.fraynn.utilitary.platform.ServiceUtil;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;

@ApiStatus.Internal
public interface IPlatformHelper {
    IPlatformHelper INSTANCE = ServiceUtil.load(IPlatformHelper.class);

    @NonNull ModPlatform getPlatform();
    boolean isModLoaded(String modId);
    @Nullable ModInfo getModInfo(String modId);
    boolean isDevelopmentEnvironment();

    Path getConfigPath();
    Path getGamePath();

    default Path getModsPath() {
        return getGamePath().resolve("mods");
    }

    default String getPlatformName() {
        return getPlatform().getSerializedName();
    }

    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }
}