package com.fraynn.utilitary.platform;

import com.fraynn.utilitary.platform.services.IRegistryHelper;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class NeoForgeRegistryHelper implements IRegistryHelper {
    public static final Map<String, Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>>> REGISTRIES = new HashMap<>();

    @Deprecated
    public void registerFor(String modId, IEventBus eventBus) {
        registerNeoForge(modId, eventBus);
    }

    @Override
    public void registerNeoForge(String modId, Object eventBus) {
        if (eventBus instanceof IEventBus bus) {
            Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> registrations = REGISTRIES.get(modId);
            if (registrations == null) return;
            registrations.values().forEach(deferredRegister -> deferredRegister.register(bus));
        }
    }

    @SuppressWarnings("unchecked")
    public <T> DeferredRegister<T> getOrCreateRegister(String modId, Registry<T> registry) {
        return (DeferredRegister<T>) REGISTRIES
                .computeIfAbsent(modId, (_) -> new HashMap<>())
                .computeIfAbsent(registry.key(), (_) -> DeferredRegister.create(registry, modId));
    }

    @Override
    public <T> RegistryEntry<T> register(Registry<? super T> registry, Identifier id, Supplier<T> value) {
        DeferredHolder<? super T, T> holder = getOrCreateRegister(id.getNamespace(), registry).register(id.getPath(), value);
        return new RegistryEntry<>(id, registry, holder);
    }

    @Override
    public <T> Registry<T> createRegistry(ResourceKey<Registry<T>> key, boolean sync) {
        DeferredRegister<T> deferredRegister = DeferredRegister.create(key, key.identifier().getNamespace());
        Registry<T> registry = deferredRegister.makeRegistry(builder -> builder.sync(sync));
        REGISTRIES.computeIfAbsent(key.identifier().getNamespace(), _ -> new HashMap<>()).put(key, deferredRegister);
        return registry;
    }
}
