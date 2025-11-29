package com.google.gson.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

class ConstructorConstructor$3 implements ObjectConstructor<T> {
    final /* synthetic */ ConstructorConstructor this$0;
    final /* synthetic */ Constructor val$constructor;

    ConstructorConstructor$3(ConstructorConstructor constructorConstructor, Constructor constructor) {
        this.this$0 = constructorConstructor;
        this.val$constructor = constructor;
    }

    public T construct() {
        StringBuilder stringBuilder;
        String str = " with no args";
        String str2 = "Failed to invoke ";
        try {
            str = this.val$constructor.newInstance(null);
            return str;
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(this.val$constructor);
            stringBuilder.append(str);
            throw new RuntimeException(stringBuilder.toString(), e);
        } catch (InvocationTargetException e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(this.val$constructor);
            stringBuilder.append(str);
            throw new RuntimeException(stringBuilder.toString(), e2.getTargetException());
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        }
    }
}
