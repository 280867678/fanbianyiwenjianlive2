package com.google.gson.internal;

import java.util.ArrayDeque;

class ConstructorConstructor$7 implements ObjectConstructor<T> {
    final /* synthetic */ ConstructorConstructor this$0;

    ConstructorConstructor$7(ConstructorConstructor constructorConstructor) {
        this.this$0 = constructorConstructor;
    }

    public T construct() {
        return new ArrayDeque();
    }
}
