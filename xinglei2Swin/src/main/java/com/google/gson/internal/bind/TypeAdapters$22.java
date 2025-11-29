package com.google.gson.internal.bind;

import com.amazonaws.services.s3.internal.Constants;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.net.URI;

class TypeAdapters$22 extends TypeAdapter<URI> {
    TypeAdapters$22() {
    }

    public URI read(JsonReader jsonReader) throws IOException {
        URI uri = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            jsonReader = jsonReader.nextString();
            if (!Constants.NULL_VERSION_ID.equals(jsonReader)) {
                uri = new URI(jsonReader);
            }
            return uri;
        } catch (Throwable e) {
            throw new JsonIOException(e);
        }
    }

    public void write(JsonWriter jsonWriter, URI uri) throws IOException {
        jsonWriter.value(uri == null ? null : uri.toASCIIString());
    }
}
