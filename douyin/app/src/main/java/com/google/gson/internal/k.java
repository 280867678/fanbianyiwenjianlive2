package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.m.n;
import com.google.gson.l;
import com.google.gson.stream.MalformedJsonException;
import com.google.gson.stream.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* compiled from: Streams.java */
/* loaded from: classes.dex */
public final class k {
    private k() {
        throw new UnsupportedOperationException();
    }

    public static com.google.gson.k a(com.google.gson.stream.a aVar) throws JsonParseException {
        EOFException e;
        boolean z;
        try {
            try {
                aVar.f0();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return n.X.a(aVar);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return l.f7293a;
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
    /* compiled from: Streams.java */
    /* loaded from: classes.dex */
    public static final class a extends Writer {
        private final Appendable o0;
        private final C0246a p0 = new C0246a();

        /* compiled from: Streams.java */
        /* renamed from: com.google.gson.internal.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0246a implements CharSequence {
            char[] o0;

            C0246a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.o0[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.o0.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.o0, i, i2 - i);
            }
        }

        a(Appendable appendable) {
            this.o0 = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C0246a aVar = this.p0;
            aVar.o0 = cArr;
            this.o0.append(aVar, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.o0.append((char) i);
        }
    }

    public static void a(com.google.gson.k kVar, c cVar) throws IOException {
        n.X.a(cVar, (c) kVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }
}
