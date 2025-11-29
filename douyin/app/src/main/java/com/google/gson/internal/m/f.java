package com.google.gson.internal.m;

import com.google.gson.h;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.o;
import com.google.gson.stream.c;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JsonTreeWriter.java */
/* loaded from: classes.dex */
public final class f extends c {
    private static final Writer C0 = new a();
    private static final o D0 = new o("closed");
    private String A0;
    private final List<k> z0 = new ArrayList();
    private k B0 = l.f7293a;

    /* compiled from: JsonTreeWriter.java */
    /* loaded from: classes.dex */
    static class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public f() {
        super(C0);
    }

    private k Z() {
        List<k> list = this.z0;
        return list.get(list.size() - 1);
    }

    private void a(k kVar) {
        if (this.A0 != null) {
            if (!kVar.t() || U()) {
                ((m) Z()).a(this.A0, kVar);
            }
            this.A0 = null;
        } else if (this.z0.isEmpty()) {
            this.B0 = kVar;
        } else {
            k Z = Z();
            if (Z instanceof h) {
                ((h) Z).a(kVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.c
    public c Q() throws IOException {
        h hVar = new h();
        a(hVar);
        this.z0.add(hVar);
        return this;
    }

    @Override // com.google.gson.stream.c
    public c R() throws IOException {
        m mVar = new m();
        a(mVar);
        this.z0.add(mVar);
        return this;
    }

    @Override // com.google.gson.stream.c
    public c S() throws IOException {
        if (this.z0.isEmpty() || this.A0 != null) {
            throw new IllegalStateException();
        } else if (Z() instanceof h) {
            List<k> list = this.z0;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.c
    public c T() throws IOException {
        if (this.z0.isEmpty() || this.A0 != null) {
            throw new IllegalStateException();
        } else if (Z() instanceof m) {
            List<k> list = this.z0;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.c
    public c X() throws IOException {
        a(l.f7293a);
        return this;
    }

    public k Y() {
        if (this.z0.isEmpty()) {
            return this.B0;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.z0);
    }

    @Override // com.google.gson.stream.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.z0.isEmpty()) {
            this.z0.add(D0);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // com.google.gson.stream.c
    public c f(String str) throws IOException {
        if (this.z0.isEmpty() || this.A0 != null) {
            throw new IllegalStateException();
        } else if (Z() instanceof m) {
            this.A0 = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.c, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.gson.stream.c
    public c h(String str) throws IOException {
        if (str == null) {
            return X();
        }
        a(new o(str));
        return this;
    }

    @Override // com.google.gson.stream.c
    public c m(long j) throws IOException {
        a(new o((Number) Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.c
    public c f(boolean z) throws IOException {
        a(new o(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.stream.c
    public c a(Boolean bool) throws IOException {
        if (bool == null) {
            return X();
        }
        a(new o(bool));
        return this;
    }

    @Override // com.google.gson.stream.c
    public c a(double d2) throws IOException {
        if (W() || (!Double.isNaN(d2) && !Double.isInfinite(d2))) {
            a(new o((Number) Double.valueOf(d2)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d2);
    }

    @Override // com.google.gson.stream.c
    public c a(Number number) throws IOException {
        if (number == null) {
            return X();
        }
        if (!W()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a(new o(number));
        return this;
    }
}
