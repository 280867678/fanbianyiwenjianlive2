package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Marker;

class TypeAdapters$33 implements TypeAdapterFactory {
    final /* synthetic */ Class val$boxed;
    final /* synthetic */ TypeAdapter val$typeAdapter;
    final /* synthetic */ Class val$unboxed;

    TypeAdapters$33(Class cls, Class cls2, TypeAdapter typeAdapter) {
        this.val$unboxed = cls;
        this.val$boxed = cls2;
        this.val$typeAdapter = typeAdapter;
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        gson = typeToken.getRawType();
        if (gson != this.val$unboxed) {
            if (gson != this.val$boxed) {
                return null;
            }
        }
        return this.val$typeAdapter;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Factory[type=");
        stringBuilder.append(this.val$boxed.getName());
        stringBuilder.append(Marker.ANY_NON_NULL_MARKER);
        stringBuilder.append(this.val$unboxed.getName());
        stringBuilder.append(",adapter=");
        stringBuilder.append(this.val$typeAdapter);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
