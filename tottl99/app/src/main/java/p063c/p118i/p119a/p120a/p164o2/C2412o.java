package p063c.p118i.p119a.p120a.p164o2;

import p063c.p118i.p119a.p120a.C2498t1;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.o2.o */
/* loaded from: classes.dex */
public final class C2412o {

    /* renamed from: a */
    public final int f10374a;

    /* renamed from: b */
    public final C2498t1[] f10375b;

    /* renamed from: c */
    public final AbstractC2399h[] f10376c;

    /* renamed from: d */
    public final Object f10377d;

    public C2412o(C2498t1[] c2498t1Arr, AbstractC2399h[] abstractC2399hArr, Object obj) {
        this.f10375b = c2498t1Arr;
        this.f10376c = (AbstractC2399h[]) abstractC2399hArr.clone();
        this.f10377d = obj;
        this.f10374a = c2498t1Arr.length;
    }

    /* renamed from: a */
    public boolean mo8826a(C2412o c2412o) {
        if (c2412o == null || c2412o.f10376c.length != this.f10376c.length) {
            return false;
        }
        for (int i = 0; i < this.f10376c.length; i++) {
            if (!mo8827b(c2412o, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean mo8827b(C2412o c2412o, int i) {
        return c2412o != null && C2458p0.m11948b(this.f10375b[i], c2412o.f10375b[i]) && C2458p0.m11948b(this.f10376c[i], c2412o.f10376c[i]);
    }

    /* renamed from: c */
    public boolean mo8828c(int i) {
        return this.f10375b[i] != null;
    }
}
