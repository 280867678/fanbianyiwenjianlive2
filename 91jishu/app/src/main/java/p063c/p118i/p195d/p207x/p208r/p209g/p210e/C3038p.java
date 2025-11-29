package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2937g;

/* renamed from: c.i.d.x.r.g.e.p */
/* loaded from: classes.dex */
final class C3038p extends AbstractC3039q {

    /* renamed from: b */
    private final int f12708b;

    /* renamed from: c */
    private final int f12709c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3038p(int i, int i2, int i3) {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw C2937g.m15758a();
        }
        this.f12708b = i2;
        this.f12709c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15387b() {
        return this.f12708b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15386c() {
        return this.f12709c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m15385d() {
        return this.f12708b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m15384e() {
        return this.f12709c == 10;
    }
}
