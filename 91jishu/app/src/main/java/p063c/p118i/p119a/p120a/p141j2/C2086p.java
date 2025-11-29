package p063c.p118i.p119a.p120a.p141j2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1690d0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.j2.p */
/* loaded from: classes.dex */
final class C2086p {

    /* renamed from: a */
    private long f9096a;

    /* renamed from: b */
    private long f9097b;

    /* renamed from: c */
    private boolean f9098c;

    /* renamed from: a */
    private long m18822a(C2521v0 c2521v0) {
        return (this.f9096a * 1000000) / c2521v0.f10682z;
    }

    /* renamed from: b */
    public void m18821b() {
        this.f9096a = 0L;
        this.f9097b = 0L;
        this.f9098c = false;
    }

    /* renamed from: c */
    public long m18820c(C2521v0 c2521v0, C1766f c1766f) {
        if (this.f9098c) {
            return c1766f.f7731e;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C2445f.m17560e(c1766f.f7729c);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer.get(i2) & 255);
        }
        int m20159m = C1690d0.m20159m(i);
        if (m20159m == -1) {
            this.f9098c = true;
            C2485u.m17296h("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return c1766f.f7731e;
        } else if (this.f9096a != 0) {
            long m18822a = m18822a(c2521v0);
            this.f9096a += m20159m;
            return this.f9097b + m18822a;
        } else {
            long j = c1766f.f7731e;
            this.f9097b = j;
            this.f9096a = m20159m - 529;
            return j;
        }
    }
}
