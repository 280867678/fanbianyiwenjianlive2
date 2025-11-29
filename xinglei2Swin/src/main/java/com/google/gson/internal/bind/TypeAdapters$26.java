package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

class TypeAdapters$26 implements TypeAdapterFactory {
    TypeAdapters$26() {
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (typeToken.getRawType() != Timestamp.class) {
            return null;
        }
        gson = gson.getAdapter(Date.class);
        return new TypeAdapter<Timestamp>() {
            public Timestamp read(JsonReader jsonReader) throws IOException {
                Date date = (Date) gson.read(jsonReader);
                return date != null ? new Timestamp(date.getTime()) : null;
            }

            public void write(JsonWriter jsonWriter, Timestamp timestamp) throws IOException {
                gson.write(jsonWriter, timestamp);
            }
        };
    }
}
