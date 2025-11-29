package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.p220a.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* renamed from: com.google.gson.internal.k */
/* loaded from: classes.dex */
public final class Streams {
    private Streams() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static JsonElement m13553a(JsonReader aVar) throws JsonParseException {
        EOFException e;
        boolean z;
        try {
            try {
                aVar.mo13473f();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return TypeAdapters.f23447X.mo9774b(aVar);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return JsonNull.f23558a;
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
    public static void m13554a(JsonElement kVar, JsonWriter cVar) throws IOException {
        TypeAdapters.f23447X.mo9776a(cVar, (JsonWriter) kVar);
    }

    /* renamed from: a */
    public static Writer m13552a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C4247a(appendable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Streams.java */
    /* renamed from: com.google.gson.internal.k$a */
    /* loaded from: classes.dex */
    public static final class C4247a extends Writer {

        /* renamed from: a */
        private final Appendable f23550a;

        /* renamed from: b */
        private final C4248a f23551b = new C4248a();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        C4247a(Appendable appendable) {
            this.f23550a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C4248a aVar = this.f23551b;
            aVar.f23552a = cArr;
            this.f23550a.append(aVar, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f23550a.append((char) i);
        }

        /* compiled from: Streams.java */
        /* renamed from: com.google.gson.internal.k$a$a */
        /* loaded from: classes.dex */
        static class C4248a implements CharSequence {

            /* renamed from: a */
            char[] f23552a;

            C4248a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f23552a.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f23552a[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f23552a, i, i2 - i);
            }
        }
    }
}
