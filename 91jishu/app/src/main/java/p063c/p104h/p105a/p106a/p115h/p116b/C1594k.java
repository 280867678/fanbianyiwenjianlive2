package p063c.p104h.p105a.p106a.p115h.p116b;

import com.umeng.analytics.pro.C6537cb;
import p063c.p104h.p105a.p106a.p115h.p117c.C1599a;

/* renamed from: c.h.a.a.h.b.k */
/* loaded from: classes.dex */
public class C1594k extends C1588e {

    /* renamed from: d */
    static final int f7121d = C1588e.m20373a("VP8X");

    /* renamed from: e */
    byte f7122e;

    /* renamed from: f */
    public int f7123f;

    /* renamed from: g */
    public int f7124g;

    @Override // p063c.p104h.p105a.p106a.p115h.p116b.C1588e
    /* renamed from: b */
    void mo20371b(C1599a c1599a) {
        this.f7122e = c1599a.peek();
        c1599a.skip(3L);
        this.f7123f = c1599a.m20361b();
        this.f7124g = c1599a.m20361b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m20370d() {
        return (this.f7122e & C6537cb.f26431n) == 16;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m20369e() {
        return (this.f7122e & 2) == 2;
    }
}
