package com.fraynn.utilitary.platform;

import com.fraynn.utilitary.platform.services.IRegistryHelper;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

public class FabricRegistryHelper implements IRegistryHelper {
    @Override
    public <T> RegistryEntry<T> register(Registry<? super T> registry, Identifier id, Supplier<T> value) {
        return new RegistryEntry<>(id, registry, Registry.register(registry, id, value.get()));
    }

    @Override
    public <T> Registry<T> createRegistry(ResourceKey<Registry<T>> key, boolean sync) {
        var registryBuilder = FabricRegistryBuilder.create(key);
        if (sync) registryBuilder.attribute(RegistryAttribute.SYNCED);
        return registryBuilder.buildAndRegister();
    }
}
