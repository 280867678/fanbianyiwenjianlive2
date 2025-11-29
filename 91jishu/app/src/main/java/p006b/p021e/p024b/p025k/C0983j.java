package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.p025k.p026n.C0998i;
import p006b.p021e.p024b.p025k.p026n.C1006o;

/* renamed from: b.e.b.k.j */
/* loaded from: classes.dex */
public class C0983j extends C0974e implements AbstractC0982i {

    /* renamed from: N0 */
    public C0974e[] f5310N0 = new C0974e[4];

    /* renamed from: O0 */
    public int f5311O0 = 0;

    @Override // p006b.p021e.p024b.p025k.AbstractC0982i
    /* renamed from: a */
    public void mo22137a(C0974e c0974e) {
        if (c0974e == this || c0974e == null) {
            return;
        }
        int i = this.f5311O0 + 1;
        C0974e[] c0974eArr = this.f5310N0;
        if (i > c0974eArr.length) {
            this.f5310N0 = (C0974e[]) Arrays.copyOf(c0974eArr, c0974eArr.length * 2);
        }
        C0974e[] c0974eArr2 = this.f5310N0;
        int i2 = this.f5311O0;
        c0974eArr2[i2] = c0974e;
        this.f5311O0 = i2 + 1;
    }

    @Override // p006b.p021e.p024b.p025k.AbstractC0982i
    /* renamed from: b */
    public void mo22136b() {
        this.f5311O0 = 0;
        Arrays.fill(this.f5310N0, (Object) null);
    }

    @Override // p006b.p021e.p024b.p025k.AbstractC0982i
    /* renamed from: c */
    public void mo22129c(C0977f c0977f) {
    }

    /* renamed from: e1 */
    public void m22135e1(ArrayList<C1006o> arrayList, int i, C1006o c1006o) {
        for (int i2 = 0; i2 < this.f5311O0; i2++) {
            c1006o.m22052a(this.f5310N0[i2]);
        }
        for (int i3 = 0; i3 < this.f5311O0; i3++) {
            C0998i.m22065a(this.f5310N0[i3], i, arrayList, c1006o);
        }
    }

    /* renamed from: f1 */
    public int m22134f1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.f5311O0; i4++) {
            C0974e c0974e = this.f5310N0[i4];
            if (i == 0 && (i3 = c0974e.f5161L0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = c0974e.f5163M0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: m */
    public void mo22133m(C0974e c0974e, HashMap<C0974e, C0974e> hashMap) {
        super.mo22133m(c0974e, hashMap);
        C0983j c0983j = (C0983j) c0974e;
        this.f5311O0 = 0;
        int i = c0983j.f5311O0;
        for (int i2 = 0; i2 < i; i2++) {
            mo22137a(hashMap.get(c0983j.f5310N0[i2]));
        }
    }
}
