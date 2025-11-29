package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

class TypeAdapters$30 implements TypeAdapterFactory {
    TypeAdapters$30() {
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        gson = typeToken.getRawType();
        if (Enum.class.isAssignableFrom(gson) != null) {
            if (gson != Enum.class) {
                if (gson.isEnum() == null) {
                    gson = gson.getSuperclass();
                }
                return new TypeAdapters$EnumTypeAdapter(gson);
            }
        }
        return null;
    }
}
