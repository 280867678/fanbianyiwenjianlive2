package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$19 extends TypeAdapter<StringBuilder> {
    TypeAdapters$19() {
    }

    public StringBuilder read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return new StringBuilder(jsonReader.nextString());
        }
        jsonReader.nextNull();
        return null;
    }

    public void write(JsonWriter jsonWriter, StringBuilder stringBuilder) throws IOException {
        jsonWriter.value(stringBuilder == null ? null : stringBuilder.toString());
    }
}
