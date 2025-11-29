package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class TypeAdapters$20 extends TypeAdapter<StringBuffer> {
    TypeAdapters$20() {
    }

    public StringBuffer read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return new StringBuffer(jsonReader.nextString());
        }
        jsonReader.nextNull();
        return null;
    }

    public void write(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
        jsonWriter.value(stringBuffer == null ? null : stringBuffer.toString());
    }
}
