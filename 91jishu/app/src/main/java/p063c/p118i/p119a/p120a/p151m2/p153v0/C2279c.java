package p063c.p118i.p119a.p120a.p151m2.p153v0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.C1903i;
import p063c.p118i.p119a.p120a.p151m2.C2244m0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.m2.v0.c */
/* loaded from: classes.dex */
public final class C2279c implements AbstractC2283f.AbstractC2284a {

    /* renamed from: a */
    private final int[] f9671a;

    /* renamed from: b */
    private final C2244m0[] f9672b;

    public C2279c(int[] iArr, C2244m0[] c2244m0Arr) {
        this.f9671a = iArr;
        this.f9672b = c2244m0Arr;
    }

    /* renamed from: a */
    public int[] m18242a() {
        int[] iArr = new int[this.f9672b.length];
        int i = 0;
        while (true) {
            C2244m0[] c2244m0Arr = this.f9672b;
            if (i < c2244m0Arr.length) {
                iArr[i] = c2244m0Arr[i].m18340F();
                i++;
            } else {
                return iArr;
            }
        }
    }

    /* renamed from: b */
    public void m18241b(long j) {
        for (C2244m0 c2244m0 : this.f9672b) {
            c2244m0.m18321Y(j);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f.AbstractC2284a
    /* renamed from: f */
    public AbstractC1867b0 mo18231f(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f9671a;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i2);
                C2485u.m17301c("BaseMediaChunkOutput", sb.toString());
                return new C1903i();
            } else if (i2 == iArr[i3]) {
                return this.f9672b[i3];
            } else {
                i3++;
            }
        }
    }
}
