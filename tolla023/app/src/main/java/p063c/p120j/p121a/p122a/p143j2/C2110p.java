package p063c.p120j.p121a.p122a.p143j2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1714d0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.j2.p */
/* loaded from: classes.dex */
final class C2110p {

    /* renamed from: a */
    private long f9124a;

    /* renamed from: b */
    private long f9125b;

    /* renamed from: c */
    private boolean f9126c;

    /* renamed from: a */
    private long m19829a(C2545v0 c2545v0) {
        return (this.f9124a * 1000000) / c2545v0.f10710z;
    }

    /* renamed from: b */
    public void m19828b() {
        this.f9124a = 0L;
        this.f9125b = 0L;
        this.f9126c = false;
    }

    /* renamed from: c */
    public long m19827c(C2545v0 c2545v0, C1790f c1790f) {
        if (this.f9126c) {
            return c1790f.f7759e;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C2469f.m18567e(c1790f.f7757c);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer.get(i2) & 255);
        }
        int m21166m = C1714d0.m21166m(i);
        if (m21166m == -1) {
            this.f9126c = true;
            C2509u.m18303h("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return c1790f.f7759e;
        } else if (this.f9124a != 0) {
            long m19829a = m19829a(c2545v0);
            this.f9124a += m21166m;
            return this.f9125b + m19829a;
        } else {
            long j = c1790f.f7759e;
            this.f9125b = j;
            this.f9124a = m21166m - 529;
            return j;
        }
    }
}
