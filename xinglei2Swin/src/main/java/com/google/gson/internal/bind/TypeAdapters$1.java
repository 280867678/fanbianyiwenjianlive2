package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$1 extends TypeAdapter<Class> {
    TypeAdapters$1() {
    }

    public void write(JsonWriter jsonWriter, Class cls) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Attempted to serialize java.lang.Class: ");
        stringBuilder.append(cls.getName());
        stringBuilder.append(". Forgot to register a type adapter?");
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    public Class read(JsonReader jsonReader) throws IOException {
        throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
    }
}
