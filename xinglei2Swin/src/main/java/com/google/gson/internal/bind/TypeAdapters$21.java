package com.google.gson.internal.bind;

import com.amazonaws.services.s3.internal.Constants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.net.URL;

class TypeAdapters$21 extends TypeAdapter<URL> {
    TypeAdapters$21() {
    }

    public URL read(JsonReader jsonReader) throws IOException {
        URL url = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader = jsonReader.nextString();
        if (!Constants.NULL_VERSION_ID.equals(jsonReader)) {
            url = new URL(jsonReader);
        }
        return url;
    }

    public void write(JsonWriter jsonWriter, URL url) throws IOException {
        jsonWriter.value(url == null ? null : url.toExternalForm());
    }
}
