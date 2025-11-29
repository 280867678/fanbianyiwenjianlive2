package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$3 extends TypeAdapter<Boolean> {
    TypeAdapters$3() {
    }

    public Boolean read(JsonReader jsonReader) throws IOException {
        JsonToken peek = jsonReader.peek();
        if (peek == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        } else if (peek == JsonToken.STRING) {
            return Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString()));
        } else {
            return Boolean.valueOf(jsonReader.nextBoolean());
        }
    }

    public void write(JsonWriter jsonWriter, Boolean bool) throws IOException {
        jsonWriter.value(bool);
    }
}
