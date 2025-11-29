package p063c.p118i.p119a.p120a.p141j2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1672d0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.j2.p */
/* loaded from: classes.dex */
final class C2068p {

    /* renamed from: a */
    private long f9090a;

    /* renamed from: b */
    private long f9091b;

    /* renamed from: c */
    private boolean f9092c;

    /* renamed from: a */
    private long m9956a(C2503v0 c2503v0) {
        return (this.f9090a * 1000000) / c2503v0.f10676z;
    }

    /* renamed from: b */
    public void mo7916b() {
        this.f9090a = 0L;
        this.f9091b = 0L;
        this.f9092c = false;
    }

    /* renamed from: c */
    public long mo7917c(C2503v0 c2503v0, C1748f c1748f) {
        if (this.f9092c) {
            return c1748f.f7725e;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C2427f.m11766e(c1748f.f7723c);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer.get(i2) & 255);
        }
        int m8054m = C1672d0.m8054m(i);
        if (m8054m == -1) {
            this.f9092c = true;
            C2467u.m12054h("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return c1748f.f7725e;
        } else if (this.f9090a != 0) {
            long m9956a = m9956a(c2503v0);
            this.f9090a += m8054m;
            return this.f9091b + m9956a;
        } else {
            long j = c1748f.f7725e;
            this.f9091b = j;
            this.f9090a = m8054m - 529;
            return j;
        }
    }
}
