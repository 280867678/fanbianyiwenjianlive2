package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Writer;

@GwtIncompatible
/* renamed from: com.google.common.io.CharStreams */
/* loaded from: classes2.dex */
public final class CharStreams {

    /* renamed from: com.google.common.io.CharStreams$NullWriter */
    /* loaded from: classes2.dex */
    private static final class NullWriter extends Writer {

        /* renamed from: a */
        public static final NullWriter f26000a = new NullWriter();

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c) {
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return "CharStreams.nullWriter()";
        }

        @Override // java.io.Writer
        public void write(int i) {
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            Preconditions.m19035a(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            Preconditions.m19021b(i, i2 + i, cArr.length);
        }

        @Override // java.io.Writer
        public void write(String str) {
            Preconditions.m19035a(str);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            Preconditions.m19035a(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) {
            Preconditions.m19021b(i, i2 + i, str.length());
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i, int i2) {
            Preconditions.m19021b(i, i2, charSequence.length());
            return this;
        }
    }
}
