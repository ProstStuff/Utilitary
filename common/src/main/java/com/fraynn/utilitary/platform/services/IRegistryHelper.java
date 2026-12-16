package com.fraynn.utilitary.platform.services;

import com.fraynn.utilitary.platform.PlatformSpecificRegistration;
import com.fraynn.utilitary.platform.RegistryEntry;
import com.fraynn.utilitary.platform.ServiceUtil;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.ApiStatus;

import java.util.function.Supplier;

@ApiStatus.Internal
public interface IRegistryHelper extends PlatformSpecificRegistration {
    IRegistryHelper INSTANCE = ServiceUtil.load(IRegistryHelper.class);

    <T> RegistryEntry<T> register(Registry<? super T> registry, Identifier id, Supplier<T> value);
    <T> Registry<T> createRegistry(ResourceKey<Registry<T>> key, boolean sync);
}