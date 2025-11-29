package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2919g;

/* renamed from: c.i.d.x.r.g.e.p */
/* loaded from: classes.dex */
final class C3020p extends AbstractC3021q {

    /* renamed from: b */
    private final int f12702b;

    /* renamed from: c */
    private final int f12703c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3020p(int i, int i2, int i3) {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw C2919g.m13951a();
        }
        this.f12702b = i2;
        this.f12703c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo10347b() {
        return this.f12702b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10348c() {
        return this.f12703c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo10349d() {
        return this.f12702b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean mo10350e() {
        return this.f12703c == 10;
    }
}
