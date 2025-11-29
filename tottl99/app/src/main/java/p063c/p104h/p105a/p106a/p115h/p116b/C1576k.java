package p063c.p104h.p105a.p106a.p115h.p116b;

import com.umeng.analytics.pro.C6510cb;
import p063c.p104h.p105a.p106a.p115h.p117c.C1581a;

/* renamed from: c.h.a.a.h.b.k */
/* loaded from: classes.dex */
public class C1576k extends C1570e {

    /* renamed from: d */
    static final int f7115d = C1570e.m7734a("VP8X");

    /* renamed from: e */
    byte f7116e;

    /* renamed from: f */
    public int f7117f;

    /* renamed from: g */
    public int f7118g;

    @Override // p063c.p104h.p105a.p106a.p115h.p116b.C1570e
    /* renamed from: b */
    void mo6940b(C1581a c1581a) {
        this.f7116e = c1581a.peek();
        c1581a.skip(3L);
        this.f7117f = c1581a.mo6950b();
        this.f7118g = c1581a.mo6950b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo6945d() {
        return (this.f7116e & C6510cb.f24270n) == 16;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean mo6946e() {
        return (this.f7116e & 2) == 2;
    }
}
