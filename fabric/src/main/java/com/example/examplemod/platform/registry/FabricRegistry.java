package com.example.examplemod.platform.registry;

import com.example.examplemod.platform.services.registry.IRegistry;
import com.example.examplemod.platform.services.registry.object.RegistryObject;
import com.google.auto.service.AutoService;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;
@AutoService(IRegistry.class)
public class FabricRegistry implements IRegistry {
    @Override
    public <T extends Item> RegistryObject<T> registerItem(Identifier id, Supplier<T> t) {
        return new RegistryObject<>(id, t);
    }
}
