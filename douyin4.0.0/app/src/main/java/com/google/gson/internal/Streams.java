package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.p240a.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* renamed from: com.google.gson.internal.k */
/* loaded from: classes2.dex */
public final class Streams {
    private Streams() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static JsonElement m16138a(JsonReader aVar) throws JsonParseException {
        EOFException e;
        boolean z;
        try {
            try {
                aVar.mo16058f();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return TypeAdapters.f25473X.mo12164b(aVar);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return JsonNull.f25584a;
                }
                throw new JsonSyntaxException(e);
            }
        } catch (MalformedJsonException e4) {
            throw new JsonSyntaxException(e4);
        } catch (IOException e5) {
            throw new JsonIOException(e5);
        } catch (NumberFormatException e6) {
            throw new JsonSyntaxException(e6);
        }
    }

    /* renamed from: a */
    public static void m16139a(JsonElement kVar, JsonWriter cVar) throws IOException {
        TypeAdapters.f25473X.mo12166a(cVar, (JsonWriter) kVar);
    }

    /* renamed from: a */
    public static Writer m16137a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C4610a(appendable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Streams.java */
    /* renamed from: com.google.gson.internal.k$a */
    /* loaded from: classes2.dex */
    public static final class C4610a extends Writer {

        /* renamed from: a */
        private final Appendable f25576a;

        /* renamed from: b */
        private final C4611a f25577b = new C4611a();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        C4610a(Appendable appendable) {
            this.f25576a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C4611a aVar = this.f25577b;
            aVar.f25578a = cArr;
            this.f25576a.append(aVar, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f25576a.append((char) i);
        }

        /* compiled from: Streams.java */
        /* renamed from: com.google.gson.internal.k$a$a */
        /* loaded from: classes2.dex */
        static class C4611a implements CharSequence {

            /* renamed from: a */
            char[] f25578a;

            C4611a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f25578a.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f25578a[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f25578a, i, i2 - i);
            }
        }
    }
}
