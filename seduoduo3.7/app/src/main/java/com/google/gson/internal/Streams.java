package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes2.dex */
public final class Streams {
    public Streams() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static JsonElement m15303a(JsonReader jsonReader) throws JsonParseException {
        EOFException e;
        boolean z;
        try {
            try {
                jsonReader.mo15209aa();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return TypeAdapters.f27852X.mo15235a(jsonReader);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return JsonNull.f27672a;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class AppendableWriter extends Writer {

        /* renamed from: a */
        public final Appendable f27758a;

        /* renamed from: b */
        public final CurrentWrite f27759b = new CurrentWrite();

        /* loaded from: classes2.dex */
        static class CurrentWrite implements CharSequence {

            /* renamed from: a */
            public char[] f27760a;

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f27760a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f27760a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f27760a, i, i2 - i);
            }
        }

        public AppendableWriter(Appendable appendable) {
            this.f27758a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            CurrentWrite currentWrite = this.f27759b;
            currentWrite.f27760a = cArr;
            this.f27758a.append(currentWrite, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f27758a.append((char) i);
        }
    }

    /* renamed from: a */
    public static void m15304a(JsonElement jsonElement, JsonWriter jsonWriter) throws IOException {
        TypeAdapters.f27852X.mo15233a(jsonWriter, jsonElement);
    }

    /* renamed from: a */
    public static Writer m15302a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new AppendableWriter(appendable);
    }
}
