package com.example.examplemod.platform.services.registry.object;

import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public class RegistryObject<T> implements Supplier<T> {

    private final Identifier id;
    private final Supplier<T> t;

    public RegistryObject(Identifier id, Supplier<T> t) {
        this.id = id;
        this.t = t;
    }

    public Identifier getId() {
        return id;
    }

    @Override
    public T get() {
        return t.get();
    }
}
