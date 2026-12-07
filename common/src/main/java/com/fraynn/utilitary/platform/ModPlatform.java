package com.fraynn.utilitary.platform;

import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public enum ModPlatform implements StringRepresentable {
    FABRIC("fabric", "Fabric"),
    NEOFORGE("neoforge", "NeoForge");

    private final String id;
    private final String displayName;

    ModPlatform(String id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public boolean is(String id) {
        return this.id.equals(id) || this.displayName.equals(id);
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return id;
    }

    @Override
    public @NonNull String getSerializedName() {
        return displayName;
    }
}
