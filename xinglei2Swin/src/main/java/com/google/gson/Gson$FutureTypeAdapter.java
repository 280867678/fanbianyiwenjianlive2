package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class Gson$FutureTypeAdapter<T> extends TypeAdapter<T> {
    private TypeAdapter<T> delegate;

    Gson$FutureTypeAdapter() {
    }

    public void setDelegate(TypeAdapter<T> typeAdapter) {
        if (this.delegate == null) {
            this.delegate = typeAdapter;
            return;
        }
        throw new AssertionError();
    }

    public T read(JsonReader jsonReader) throws IOException {
        TypeAdapter typeAdapter = this.delegate;
        if (typeAdapter != null) {
            return typeAdapter.read(jsonReader);
        }
        throw new IllegalStateException();
    }

    public void write(JsonWriter jsonWriter, T t) throws IOException {
        TypeAdapter typeAdapter = this.delegate;
        if (typeAdapter != null) {
            typeAdapter.write(jsonWriter, t);
            return;
        }
        throw new IllegalStateException();
    }
}
