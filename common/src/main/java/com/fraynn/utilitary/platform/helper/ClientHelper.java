package com.fraynn.utilitary.platform.helper;

import com.fraynn.utilitary.platform.services.IClientHelper;
import com.fraynn.utilitary.platform.services.IRegistryHelper;
import com.fraynn.utilitary.util.Phantom;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public interface ClientHelper {
    static Phantom<KeyMapping> registerKeyMapping(String modId, String name, int value, KeyMapping.Category category) {
        return IClientHelper.INSTANCE.registerKeyMapping(modId, name, value, category);
    }

    static Phantom<KeyMapping> registerKeyMapping(String modId, String name, InputConstants.Type type, int value, KeyMapping.Category category) {
        return IClientHelper.INSTANCE.registerKeyMapping(modId, name, value, category);
    }

    static Phantom<KeyMapping> registerKeyMapping(String modId, String name, InputConstants.Type type, int value, KeyMapping.Category category, int order) {
        return IClientHelper.INSTANCE.registerKeyMapping(modId, name, value, category);
    }

    static void registerNeoForge(String modId, Object eventBus) {
        IRegistryHelper.INSTANCE.registerNeoForge(modId, eventBus);
    }
}
