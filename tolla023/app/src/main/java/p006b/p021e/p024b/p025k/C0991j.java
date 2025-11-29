package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.p025k.p026n.C1006i;
import p006b.p021e.p024b.p025k.p026n.C1014o;

/* renamed from: b.e.b.k.j */
/* loaded from: classes.dex */
public class C0991j extends C0982e implements AbstractC0990i {

    /* renamed from: N0 */
    public C0982e[] f5295N0 = new C0982e[4];

    /* renamed from: O0 */
    public int f5296O0 = 0;

    @Override // p006b.p021e.p024b.p025k.AbstractC0990i
    /* renamed from: a */
    public void mo23182a(C0982e c0982e) {
        if (c0982e == this || c0982e == null) {
            return;
        }
        int i = this.f5296O0 + 1;
        C0982e[] c0982eArr = this.f5295N0;
        if (i > c0982eArr.length) {
            this.f5295N0 = (C0982e[]) Arrays.copyOf(c0982eArr, c0982eArr.length * 2);
        }
        C0982e[] c0982eArr2 = this.f5295N0;
        int i2 = this.f5296O0;
        c0982eArr2[i2] = c0982e;
        this.f5296O0 = i2 + 1;
    }

    @Override // p006b.p021e.p024b.p025k.AbstractC0990i
    /* renamed from: b */
    public void mo23181b() {
        this.f5296O0 = 0;
        Arrays.fill(this.f5295N0, (Object) null);
    }

    @Override // p006b.p021e.p024b.p025k.AbstractC0990i
    /* renamed from: c */
    public void mo23174c(C0985f c0985f) {
    }

    /* renamed from: e1 */
    public void m23180e1(ArrayList<C1014o> arrayList, int i, C1014o c1014o) {
        for (int i2 = 0; i2 < this.f5296O0; i2++) {
            c1014o.m23097a(this.f5295N0[i2]);
        }
        for (int i3 = 0; i3 < this.f5296O0; i3++) {
            C1006i.m23110a(this.f5295N0[i3], i, arrayList, c1014o);
        }
    }

    /* renamed from: f1 */
    public int m23179f1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.f5296O0; i4++) {
            C0982e c0982e = this.f5295N0[i4];
            if (i == 0 && (i3 = c0982e.f5146L0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = c0982e.f5148M0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: m */
    public void mo23178m(C0982e c0982e, HashMap<C0982e, C0982e> hashMap) {
        super.mo23178m(c0982e, hashMap);
        C0991j c0991j = (C0991j) c0982e;
        this.f5296O0 = 0;
        int i = c0991j.f5296O0;
        for (int i2 = 0; i2 < i; i2++) {
            mo23182a(hashMap.get(c0991j.f5295N0[i2]));
        }
    }
}
