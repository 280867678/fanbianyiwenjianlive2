package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Marker;

class TypeAdapters$34 implements TypeAdapterFactory {
    final /* synthetic */ Class val$base;
    final /* synthetic */ Class val$sub;
    final /* synthetic */ TypeAdapter val$typeAdapter;

    TypeAdapters$34(Class cls, Class cls2, TypeAdapter typeAdapter) {
        this.val$base = cls;
        this.val$sub = cls2;
        this.val$typeAdapter = typeAdapter;
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        gson = typeToken.getRawType();
        if (gson != this.val$base) {
            if (gson != this.val$sub) {
                return null;
            }
        }
        return this.val$typeAdapter;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Factory[type=");
        stringBuilder.append(this.val$base.getName());
        stringBuilder.append(Marker.ANY_NON_NULL_MARKER);
        stringBuilder.append(this.val$sub.getName());
        stringBuilder.append(",adapter=");
        stringBuilder.append(this.val$typeAdapter);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
