package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$35 implements TypeAdapterFactory {
    final /* synthetic */ Class val$clazz;
    final /* synthetic */ TypeAdapter val$typeAdapter;

    TypeAdapters$35(Class cls, TypeAdapter typeAdapter) {
        this.val$clazz = cls;
        this.val$typeAdapter = typeAdapter;
    }

    public <T2> TypeAdapter<T2> create(Gson gson, TypeToken<T2> typeToken) {
        gson = typeToken.getRawType();
        if (this.val$clazz.isAssignableFrom(gson) == null) {
            return null;
        }
        return new TypeAdapter<T1>() {
            public void write(JsonWriter jsonWriter, T1 t1) throws IOException {
                TypeAdapters$35.this.val$typeAdapter.write(jsonWriter, t1);
            }

            public T1 read(JsonReader jsonReader) throws IOException {
                jsonReader = TypeAdapters$35.this.val$typeAdapter.read(jsonReader);
                if (jsonReader != null) {
                    if (!gson.isInstance(jsonReader)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Expected a ");
                        stringBuilder.append(gson.getName());
                        stringBuilder.append(" but was ");
                        stringBuilder.append(jsonReader.getClass().getName());
                        throw new JsonSyntaxException(stringBuilder.toString());
                    }
                }
                return jsonReader;
            }
        };
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Factory[typeHierarchy=");
        stringBuilder.append(this.val$clazz.getName());
        stringBuilder.append(",adapter=");
        stringBuilder.append(this.val$typeAdapter);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
