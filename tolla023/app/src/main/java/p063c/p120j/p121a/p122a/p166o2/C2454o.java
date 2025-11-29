package p063c.p120j.p121a.p122a.p166o2;

import p063c.p120j.p121a.p122a.C2540t1;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.o2.o */
/* loaded from: classes.dex */
public final class C2454o {

    /* renamed from: a */
    public final int f10408a;

    /* renamed from: b */
    public final C2540t1[] f10409b;

    /* renamed from: c */
    public final AbstractC2441h[] f10410c;

    /* renamed from: d */
    public final Object f10411d;

    public C2454o(C2540t1[] c2540t1Arr, AbstractC2441h[] abstractC2441hArr, Object obj) {
        this.f10409b = c2540t1Arr;
        this.f10410c = (AbstractC2441h[]) abstractC2441hArr.clone();
        this.f10411d = obj;
        this.f10408a = c2540t1Arr.length;
    }

    /* renamed from: a */
    public boolean m18660a(C2454o c2454o) {
        if (c2454o == null || c2454o.f10410c.length != this.f10410c.length) {
            return false;
        }
        for (int i = 0; i < this.f10410c.length; i++) {
            if (!m18659b(c2454o, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m18659b(C2454o c2454o, int i) {
        return c2454o != null && C2500p0.m18408b(this.f10409b[i], c2454o.f10409b[i]) && C2500p0.m18408b(this.f10410c[i], c2454o.f10410c[i]);
    }

    /* renamed from: c */
    public boolean m18658c(int i) {
        return this.f10409b[i] != null;
    }
}
