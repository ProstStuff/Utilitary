package com.fraynn.utilitary.platform;

public interface PlatformSpecificRegistration {
    default void registerNeoForge(String modId, Object eventBus) {
        throw new UnsupportedOperationException("Not on NeoForge");
    }
}
