package com.google.gson;

import com.google.gson.internal.m.e;
import com.google.gson.internal.m.f;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* compiled from: TypeAdapter.java */
/* loaded from: classes.dex */
public abstract class s<T> {
    public abstract T a(com.google.gson.stream.a aVar) throws IOException;

    public abstract void a(c cVar, T t) throws IOException;

    public final void a(Writer writer, T t) throws IOException {
        a(new c(writer), (c) t);
    }

    public final k b(T t) {
        try {
            f fVar = new f();
            a((c) fVar, (f) t);
            return fVar.Y();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapter.java */
    /* loaded from: classes.dex */
    public class a extends s<T> {
        a() {
        }

        @Override // com.google.gson.s
        public void a(c cVar, T t) throws IOException {
            if (t == null) {
                cVar.X();
            } else {
                s.this.a(cVar, (c) t);
            }
        }

        @Override // com.google.gson.s
        public T a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return (T) s.this.a(aVar);
            }
            aVar.d0();
            return null;
        }
    }

    public final s<T> a() {
        return new a();
    }

    public final String a(T t) {
        StringWriter stringWriter = new StringWriter();
        try {
            a((Writer) stringWriter, (StringWriter) t);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final T a(Reader reader) throws IOException {
        return a(new com.google.gson.stream.a(reader));
    }

    public final T a(String str) throws IOException {
        return a((Reader) new StringReader(str));
    }

    public final T a(k kVar) {
        try {
            return a((com.google.gson.stream.a) new e(kVar));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }
}
