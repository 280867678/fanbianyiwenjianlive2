package p063c.p120j.p121a.p122a.p153m2.p155v0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.C1927i;
import p063c.p120j.p121a.p122a.p153m2.C2268m0;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.m2.v0.c */
/* loaded from: classes.dex */
public final class C2303c implements AbstractC2307f.AbstractC2308a {

    /* renamed from: a */
    private final int[] f9699a;

    /* renamed from: b */
    private final C2268m0[] f9700b;

    public C2303c(int[] iArr, C2268m0[] c2268m0Arr) {
        this.f9699a = iArr;
        this.f9700b = c2268m0Arr;
    }

    /* renamed from: a */
    public int[] m19249a() {
        int[] iArr = new int[this.f9700b.length];
        int i = 0;
        while (true) {
            C2268m0[] c2268m0Arr = this.f9700b;
            if (i < c2268m0Arr.length) {
                iArr[i] = c2268m0Arr[i].m19347F();
                i++;
            } else {
                return iArr;
            }
        }
    }

    /* renamed from: b */
    public void m19248b(long j) {
        for (C2268m0 c2268m0 : this.f9700b) {
            c2268m0.m19328Y(j);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f.AbstractC2308a
    /* renamed from: f */
    public AbstractC1891b0 mo19238f(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f9699a;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i2);
                C2509u.m18308c("BaseMediaChunkOutput", sb.toString());
                return new C1927i();
            } else if (i2 == iArr[i3]) {
                return this.f9700b[i3];
            } else {
                i3++;
            }
        }
    }
}
