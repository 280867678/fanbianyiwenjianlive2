package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;

class TypeAdapters$28 extends TypeAdapter<Locale> {
    TypeAdapters$28() {
    }

    public Locale read(JsonReader jsonReader) throws IOException {
        String str = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), "_");
        jsonReader = stringTokenizer.hasMoreElements() != null ? stringTokenizer.nextToken() : null;
        String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        if (stringTokenizer.hasMoreElements()) {
            str = stringTokenizer.nextToken();
        }
        if (nextToken == null && str == null) {
            return new Locale(jsonReader);
        }
        if (str == null) {
            return new Locale(jsonReader, nextToken);
        }
        return new Locale(jsonReader, nextToken, str);
    }

    public void write(JsonWriter jsonWriter, Locale locale) throws IOException {
        jsonWriter.value(locale == null ? null : locale.toString());
    }
}
