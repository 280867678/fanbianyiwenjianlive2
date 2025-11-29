package p063c.p118i.p119a.p120a.p151m2.p153v0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.C1885i;
import p063c.p118i.p119a.p120a.p151m2.C2226m0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.m2.v0.c */
/* loaded from: classes.dex */
public final class C2261c implements AbstractC2265f.AbstractC2266a {

    /* renamed from: a */
    private final int[] f9665a;

    /* renamed from: b */
    private final C2226m0[] f9666b;

    public C2261c(int[] iArr, C2226m0[] c2226m0Arr) {
        this.f9665a = iArr;
        this.f9666b = c2226m0Arr;
    }

    /* renamed from: a */
    public int[] mo8490a() {
        int[] iArr = new int[this.f9666b.length];
        int i = 0;
        while (true) {
            C2226m0[] c2226m0Arr = this.f9666b;
            if (i < c2226m0Arr.length) {
                iArr[i] = c2226m0Arr[i].mo8403F();
                i++;
            } else {
                return iArr;
            }
        }
    }

    /* renamed from: b */
    public void mo8491b(long j) {
        for (C2226m0 c2226m0 : this.f9666b) {
            c2226m0.mo8416Y(j);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f.AbstractC2266a
    /* renamed from: f */
    public AbstractC1849b0 mo8492f(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f9665a;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i2);
                C2467u.m12049c("BaseMediaChunkOutput", sb.toString());
                return new C1885i();
            } else if (i2 == iArr[i3]) {
                return this.f9666b[i3];
            } else {
                i3++;
            }
        }
    }
}
