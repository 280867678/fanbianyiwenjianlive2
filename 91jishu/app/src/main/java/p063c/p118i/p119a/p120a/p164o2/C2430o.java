package p063c.p118i.p119a.p120a.p164o2;

import p063c.p118i.p119a.p120a.C2516t1;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.o2.o */
/* loaded from: classes.dex */
public final class C2430o {

    /* renamed from: a */
    public final int f10380a;

    /* renamed from: b */
    public final C2516t1[] f10381b;

    /* renamed from: c */
    public final AbstractC2417h[] f10382c;

    /* renamed from: d */
    public final Object f10383d;

    public C2430o(C2516t1[] c2516t1Arr, AbstractC2417h[] abstractC2417hArr, Object obj) {
        this.f10381b = c2516t1Arr;
        this.f10382c = (AbstractC2417h[]) abstractC2417hArr.clone();
        this.f10383d = obj;
        this.f10380a = c2516t1Arr.length;
    }

    /* renamed from: a */
    public boolean m17653a(C2430o c2430o) {
        if (c2430o == null || c2430o.f10382c.length != this.f10382c.length) {
            return false;
        }
        for (int i = 0; i < this.f10382c.length; i++) {
            if (!m17652b(c2430o, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m17652b(C2430o c2430o, int i) {
        return c2430o != null && C2476p0.m17401b(this.f10381b[i], c2430o.f10381b[i]) && C2476p0.m17401b(this.f10382c[i], c2430o.f10382c[i]);
    }

    /* renamed from: c */
    public boolean m17651c(int i) {
        return this.f10381b[i] != null;
    }
}
