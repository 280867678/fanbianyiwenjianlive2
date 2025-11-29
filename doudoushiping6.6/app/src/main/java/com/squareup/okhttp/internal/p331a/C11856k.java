package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.internal.C11892i;
import java.io.IOException;
import java.net.ProtocolException;
import okio.AbstractC20177d;
import okio.AbstractC20203v;
import okio.C20173c;
import okio.C20205x;

/* renamed from: com.squareup.okhttp.internal.a.k */
/* loaded from: classes5.dex */
public final class C11856k implements AbstractC20203v {

    /* renamed from: a */
    private boolean f40263a;

    /* renamed from: b */
    private final int f40264b;

    /* renamed from: c */
    private final C20173c f40265c;

    @Override // okio.AbstractC20203v, java.io.Flushable
    public void flush() throws IOException {
    }

    public C11856k(int i) {
        this.f40265c = new C20173c();
        this.f40264b = i;
    }

    public C11856k() {
        this(-1);
    }

    @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f40263a) {
            this.f40263a = true;
            if (this.f40265c.m7488a() < this.f40264b) {
                throw new ProtocolException("content-length promised " + this.f40264b + " bytes, but received " + this.f40265c.m7488a());
            }
        }
    }

    @Override // okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        if (!this.f40263a) {
            C11892i.m32367a(cVar.m7488a(), 0L, j);
            if (this.f40264b == -1 || this.f40265c.m7488a() <= this.f40264b - j) {
                this.f40265c.write(cVar, j);
                return;
            }
            throw new ProtocolException("exceeded content-length limit of " + this.f40264b + " bytes");
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20203v
    public C20205x timeout() {
        return C20205x.f62472c;
    }

    /* renamed from: a */
    public long m32536a() throws IOException {
        return this.f40265c.m7488a();
    }

    /* renamed from: a */
    public void m32535a(AbstractC20177d dVar) throws IOException {
        dVar.mo7386a(this.f40265c.clone());
    }
}
