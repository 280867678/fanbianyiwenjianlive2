package com.google.gson;

import com.google.gson.internal.p240a.JsonTreeReader;
import com.google.gson.internal.p240a.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: com.google.gson.s */
/* loaded from: classes2.dex */
public abstract class TypeAdapter<T> {
    /* renamed from: a */
    public abstract void mo12166a(JsonWriter cVar, T t) throws IOException;

    /* renamed from: b */
    public abstract T mo12164b(JsonReader aVar) throws IOException;

    /* renamed from: a */
    public final void m16076a(Writer writer, T t) throws IOException {
        mo12166a(new JsonWriter(writer), (JsonWriter) t);
    }

    /* renamed from: a */
    public final TypeAdapter<T> m16079a() {
        return new TypeAdapter<T>() { // from class: com.google.gson.s.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public void mo12166a(JsonWriter cVar, T t) throws IOException {
                if (t == null) {
                    cVar.mo16014f();
                } else {
                    TypeAdapter.this.mo12166a(cVar, (JsonWriter) t);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: b */
            public T mo12164b(JsonReader aVar) throws IOException {
                if (aVar.mo16058f() != JsonToken.NULL) {
                    return (T) TypeAdapter.this.mo12164b(aVar);
                }
                aVar.mo16054j();
                return null;
            }
        };
    }

    /* renamed from: a */
    public final String m16075a(T t) {
        StringWriter stringWriter = new StringWriter();
        try {
            m16076a((Writer) stringWriter, (StringWriter) t);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public final JsonElement m16073b(T t) {
        try {
            JsonTreeWriter fVar = new JsonTreeWriter();
            mo12166a((JsonWriter) fVar, (JsonTreeWriter) t);
            return fVar.m16293a();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public final T m16077a(Reader reader) throws IOException {
        return mo12164b(new JsonReader(reader));
    }

    /* renamed from: a */
    public final T m16074a(String str) throws IOException {
        return m16077a((Reader) new StringReader(str));
    }

    /* renamed from: a */
    public final T m16078a(JsonElement kVar) {
        try {
            return mo12164b((JsonReader) new JsonTreeReader(kVar));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }
}
