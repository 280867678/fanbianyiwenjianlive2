package com.google.gson.internal;

import com.google.gson.JsonIOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

class ConstructorConstructor$5 implements ObjectConstructor<T> {
    final /* synthetic */ ConstructorConstructor this$0;
    final /* synthetic */ Type val$type;

    ConstructorConstructor$5(ConstructorConstructor constructorConstructor, Type type) {
        this.this$0 = constructorConstructor;
        this.val$type = type;
    }

    public T construct() {
        Type type = this.val$type;
        String str = "Invalid EnumSet type: ";
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type instanceof Class) {
                return EnumSet.noneOf((Class) type);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this.val$type.toString());
            throw new JsonIOException(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(this.val$type.toString());
        throw new JsonIOException(stringBuilder.toString());
    }
}
