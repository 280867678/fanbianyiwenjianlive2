package com.google.gson.internal;

import java.util.concurrent.ConcurrentSkipListMap;

class ConstructorConstructor$9 implements ObjectConstructor<T> {
    final /* synthetic */ ConstructorConstructor this$0;

    ConstructorConstructor$9(ConstructorConstructor constructorConstructor) {
        this.this$0 = constructorConstructor;
    }

    public T construct() {
        return new ConcurrentSkipListMap();
    }
}
