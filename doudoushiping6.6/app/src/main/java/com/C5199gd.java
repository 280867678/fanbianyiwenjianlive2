package com;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۖۖۢۢۖۢۢۖۖۢۢۢۢۖۢۢۢۢۖۖۖۖۖۖۖۖۖۢۖۖ */
/* renamed from: com.gd */
/* loaded from: classes6.dex */
public class C5199gd implements AbstractC2608ak {

    /* renamed from: a */
    public final /* synthetic */ C3991cl f15458a;

    /* renamed from: b */
    public final /* synthetic */ InputStream f15459b;

    public C5199gd(C3991cl clVar, InputStream inputStream) {
        this.f15458a = clVar;
        this.f15459b = inputStream;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (j == 0) {
            return 0L;
        } else {
            try {
                this.f15458a.mo43464e();
                C7957jg a = tfVar.m26152a(1);
                int read = this.f15459b.read(a.f26006a, a.f26008c, (int) Math.min(j, 8192 - a.f26008c));
                if (read == -1) {
                    return -1L;
                }
                a.f26008c += read;
                long j2 = read;
                tfVar.f47023b += j2;
                return j2;
            } catch (AssertionError e) {
                if (C5200ge.m52355a(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f15458a;
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15459b.close();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("source(");
        a.append(this.f15459b);
        a.append(")");
        return a.toString();
    }
}
