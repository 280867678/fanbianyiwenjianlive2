package p063c.p106i.p107a.p108a.p117h.p118b;

import com.umeng.analytics.pro.C6879cb;
import p063c.p106i.p107a.p108a.p117h.p119c.C1623a;

/* renamed from: c.i.a.a.h.b.k */
/* loaded from: classes.dex */
public class C1618k extends C1612e {

    /* renamed from: d */
    static final int f7149d = C1612e.m21380a("VP8X");

    /* renamed from: e */
    byte f7150e;

    /* renamed from: f */
    public int f7151f;

    /* renamed from: g */
    public int f7152g;

    @Override // p063c.p106i.p107a.p108a.p117h.p118b.C1612e
    /* renamed from: b */
    void mo21378b(C1623a c1623a) {
        this.f7150e = c1623a.peek();
        c1623a.skip(3L);
        this.f7151f = c1623a.m21368b();
        this.f7152g = c1623a.m21368b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m21377d() {
        return (this.f7150e & C6879cb.f27189n) == 16;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m21376e() {
        return (this.f7150e & 2) == 2;
    }
}
