package com.fraynn.utilitary.platform;

import com.fraynn.utilitary.util.Phantom;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

public record RegistryEntry<T>(ResourceKey<T> key, Identifier id, Registry<? super T> registry, Supplier<T> value) implements Phantom<T> {
    @SuppressWarnings("unchecked")
    public RegistryEntry(Identifier id, Registry<? super T> registry, Supplier<T> value) {
        this((ResourceKey<T>) ResourceKey.create(registry.key(), id), id, registry, value);
    }

    public RegistryEntry(Identifier id, Registry<? super T> registry, T value) {
        this(id, registry, () -> value);
    }

    @Override
    public T get() {
        return value.get();
    }
}