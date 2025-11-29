package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$15 extends TypeAdapter<Character> {
    TypeAdapters$15() {
    }

    public Character read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader = jsonReader.nextString();
        if (jsonReader.length() == 1) {
            return Character.valueOf(jsonReader.charAt(0));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expecting character, got: ");
        stringBuilder.append(jsonReader);
        throw new JsonSyntaxException(stringBuilder.toString());
    }

    public void write(JsonWriter jsonWriter, Character ch) throws IOException {
        jsonWriter.value(ch == null ? null : String.valueOf(ch));
    }
}
