package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerArray;

class TypeAdapters$10 extends TypeAdapter<AtomicIntegerArray> {
    TypeAdapters$10() {
    }

    public AtomicIntegerArray read(JsonReader jsonReader) throws IOException {
        List arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            try {
                arrayList.add(Integer.valueOf(jsonReader.nextInt()));
            } catch (Throwable e) {
                throw new JsonSyntaxException(e);
            }
        }
        jsonReader.endArray();
        jsonReader = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(jsonReader);
        for (int i = 0; i < jsonReader; i++) {
            atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
        }
        return atomicIntegerArray;
    }

    public void write(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
        jsonWriter.beginArray();
        int length = atomicIntegerArray.length();
        for (int i = 0; i < length; i++) {
            jsonWriter.value((long) atomicIntegerArray.get(i));
        }
        jsonWriter.endArray();
    }
}
