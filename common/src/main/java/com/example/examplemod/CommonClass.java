package com.example.examplemod;

import com.example.examplemod.platform.Services;
import com.example.examplemod.platform.services.registry.object.RegistryObject;
import net.minecraft.world.item.Item;

public class CommonClass {
    public static final  RegistryObject<Item> test = Services.REGISTRY.registerItem(Constants.id("test"), () -> new Item(new Item.Properties()));
    public static void init() {

//        Services.REGISTRY.init();

    }
}