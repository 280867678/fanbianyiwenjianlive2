package com.google.gson;

import com.google.gson.internal.p220a.JsonTreeReader;
import com.google.gson.internal.p220a.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: com.google.gson.s */
/* loaded from: classes.dex */
public abstract class TypeAdapter<T> {
    /* renamed from: a */
    public abstract void mo9776a(JsonWriter cVar, T t) throws IOException;

    /* renamed from: b */
    public abstract T mo9774b(JsonReader aVar) throws IOException;

    /* renamed from: a */
    public final void m13491a(Writer writer, T t) throws IOException {
        mo9776a(new JsonWriter(writer), (JsonWriter) t);
    }

    /* renamed from: a */
    public final TypeAdapter<T> m13494a() {
        return new TypeAdapter<T>() { // from class: com.google.gson.s.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public void mo9776a(JsonWriter cVar, T t) throws IOException {
                if (t == null) {
                    cVar.mo13429f();
                } else {
                    TypeAdapter.this.mo9776a(cVar, (JsonWriter) t);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: b */
            public T mo9774b(JsonReader aVar) throws IOException {
                if (aVar.mo13473f() != JsonToken.NULL) {
                    return (T) TypeAdapter.this.mo9774b(aVar);
                }
                aVar.mo13469j();
                return null;
            }
        };
    }

    /* renamed from: a */
    public final String m13490a(T t) {
        StringWriter stringWriter = new StringWriter();
        try {
            m13491a((Writer) stringWriter, (StringWriter) t);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public final JsonElement m13488b(T t) {
        try {
            JsonTreeWriter fVar = new JsonTreeWriter();
            mo9776a((JsonWriter) fVar, (JsonTreeWriter) t);
            return fVar.m13708a();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public final T m13492a(Reader reader) throws IOException {
        return mo9774b(new JsonReader(reader));
    }

    /* renamed from: a */
    public final T m13489a(String str) throws IOException {
        return m13492a((Reader) new StringReader(str));
    }

    /* renamed from: a */
    public final T m13493a(JsonElement kVar) {
        try {
            return mo9774b((JsonReader) new JsonTreeReader(kVar));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }
}
