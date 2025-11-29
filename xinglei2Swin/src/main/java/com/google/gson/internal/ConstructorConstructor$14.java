package com.google.gson.internal;

import java.lang.reflect.Type;

class ConstructorConstructor$14 implements ObjectConstructor<T> {
    final /* synthetic */ ConstructorConstructor this$0;
    private final UnsafeAllocator unsafeAllocator = UnsafeAllocator.create();
    final /* synthetic */ Class val$rawType;
    final /* synthetic */ Type val$type;

    ConstructorConstructor$14(ConstructorConstructor constructorConstructor, Class cls, Type type) {
        this.this$0 = constructorConstructor;
        this.val$rawType = cls;
        this.val$type = type;
    }

    public T construct() {
        try {
            return this.unsafeAllocator.newInstance(this.val$rawType);
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to invoke no-args constructor for ");
            stringBuilder.append(this.val$type);
            stringBuilder.append(". Registering an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(stringBuilder.toString(), e);
        }
    }
}
