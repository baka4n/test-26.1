package com.example.examplemod.platform.services.registry;

import com.example.examplemod.platform.services.registry.object.RegistryObject;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public interface IRegistry {
    <T extends Item> RegistryObject<T> registerItem(Identifier id, Supplier<T> t);

}
