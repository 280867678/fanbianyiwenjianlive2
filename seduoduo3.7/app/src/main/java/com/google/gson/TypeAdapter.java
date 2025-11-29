package com.google.gson;

import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class TypeAdapter<T> {
    /* renamed from: a */
    public final TypeAdapter<T> m15392a() {
        return new TypeAdapter<T>() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public void mo15233a(JsonWriter jsonWriter, T t) throws IOException {
                if (t == null) {
                    jsonWriter.mo15187S();
                } else {
                    TypeAdapter.this.mo15233a(jsonWriter, t);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public T mo15235a(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo15209aa() != JsonToken.NULL) {
                    return (T) TypeAdapter.this.mo15235a(jsonReader);
                }
                jsonReader.mo15217X();
                return null;
            }
        };
    }

    /* renamed from: a */
    public abstract T mo15235a(JsonReader jsonReader) throws IOException;

    /* renamed from: a */
    public abstract void mo15233a(JsonWriter jsonWriter, T t) throws IOException;

    /* renamed from: a */
    public final JsonElement m15391a(T t) {
        try {
            JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
            mo15233a(jsonTreeWriter, t);
            return jsonTreeWriter.m15288V();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }
}
