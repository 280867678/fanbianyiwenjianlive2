package com;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ۖۢۢۖۖۢۖۢۖۖۖۖۢۖۖۖۖۢۖۢۢۖۢۢۢۢۢۖۢۢ */
/* renamed from: com.oU */
/* loaded from: classes6.dex */
public class C8587oU implements AbstractC2608ak {

    /* renamed from: a */
    public boolean f27681a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2609al f27682b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC11379qL f27683c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC7633hz f27684d;

    public C8587oU(C11403qj qjVar, AbstractC2609al alVar, AbstractC11379qL qLVar, AbstractC7633hz hzVar) {
        this.f27682b = alVar;
        this.f27683c = qLVar;
        this.f27684d = hzVar;
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        try {
            long b = this.f27682b.mo26140b(tfVar, j);
            if (b == -1) {
                if (!this.f27681a) {
                    this.f27681a = true;
                    this.f27684d.close();
                }
                return -1L;
            }
            tfVar.m26148a(this.f27684d.mo44262a(), tfVar.f47023b - b, b);
            this.f27684d.mo26134e();
            return b;
        } catch (IOException e) {
            if (!this.f27681a) {
                this.f27681a = true;
                this.f27683c.m33709a();
            }
            throw e;
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f27682b.mo26143b();
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f27681a && !C8600oh.m42082a(this, 100, TimeUnit.MILLISECONDS)) {
            this.f27681a = true;
            this.f27683c.m33709a();
        }
        this.f27682b.close();
    }
}
