package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress */
/* loaded from: classes2.dex */
public final class TransferProgress {

    /* renamed from: c */
    private static final Log f7410c = LogFactory.m65837a(TransferProgress.class);

    /* renamed from: a */
    protected volatile long f7411a = 0;

    /* renamed from: b */
    protected volatile long f7412b = -1;

    @Deprecated
    /* renamed from: a */
    public long m64921a() {
        return m64919b();
    }

    /* renamed from: b */
    public long m64919b() {
        return this.f7411a;
    }

    /* renamed from: c */
    public long m64917c() {
        return this.f7412b;
    }

    @Deprecated
    /* renamed from: d */
    public synchronized double m64916d() {
        return m64915e();
    }

    /* renamed from: e */
    public synchronized double m64915e() {
        double d;
        if (m64919b() < 0) {
            return 0.0d;
        }
        if (this.f7412b < 0) {
            d = -1.0d;
        } else {
            double d2 = this.f7411a;
            double d3 = this.f7412b;
            Double.isNaN(d2);
            Double.isNaN(d3);
            d = (d2 / d3) * 100.0d;
        }
        return d;
    }

    /* renamed from: a */
    public synchronized void m64920a(long j) {
        this.f7411a += j;
        if (this.f7412b > -1 && this.f7411a > this.f7412b) {
            this.f7411a = this.f7412b;
            if (f7410c.mo65855a()) {
                f7410c.mo65850b("Number of bytes transfered is more than the actual total bytes to transfer. Total number of bytes to Transfer : " + this.f7412b + ". Bytes Transferred : " + (this.f7411a + j));
            }
        }
    }

    /* renamed from: b */
    public void m64918b(long j) {
        this.f7412b = j;
    }
}
