package com.google.gson.internal;

import java.util.concurrent.ConcurrentHashMap;

class ConstructorConstructor$10 implements ObjectConstructor<T> {
    final /* synthetic */ ConstructorConstructor this$0;

    ConstructorConstructor$10(ConstructorConstructor constructorConstructor) {
        this.this$0 = constructorConstructor;
    }

    public T construct() {
        return new ConcurrentHashMap();
    }
}
