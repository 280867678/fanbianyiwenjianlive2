package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.p025k.p026n.C0980i;
import p006b.p021e.p024b.p025k.p026n.C0988o;

/* renamed from: b.e.b.k.j */
/* loaded from: classes.dex */
public class C0965j extends C0956e implements AbstractC0964i {

    /* renamed from: N0 */
    public C0956e[] f5304N0 = new C0956e[4];

    /* renamed from: O0 */
    public int f5305O0 = 0;

    @Override // p006b.p021e.p024b.p025k.AbstractC0964i
    /* renamed from: a */
    public void mo5736a(C0956e c0956e) {
        if (c0956e == this || c0956e == null) {
            return;
        }
        int i = this.f5305O0 + 1;
        C0956e[] c0956eArr = this.f5304N0;
        if (i > c0956eArr.length) {
            this.f5304N0 = (C0956e[]) Arrays.copyOf(c0956eArr, c0956eArr.length * 2);
        }
        C0956e[] c0956eArr2 = this.f5304N0;
        int i2 = this.f5305O0;
        c0956eArr2[i2] = c0956e;
        this.f5305O0 = i2 + 1;
    }

    @Override // p006b.p021e.p024b.p025k.AbstractC0964i
    /* renamed from: b */
    public void mo5737b() {
        this.f5305O0 = 0;
        Arrays.fill(this.f5304N0, (Object) null);
    }

    @Override // p006b.p021e.p024b.p025k.AbstractC0964i
    /* renamed from: c */
    public void mo5738c(C0959f c0959f) {
    }

    /* renamed from: e1 */
    public void mo5739e1(ArrayList<C0988o> arrayList, int i, C0988o c0988o) {
        for (int i2 = 0; i2 < this.f5305O0; i2++) {
            c0988o.mo5793a(this.f5304N0[i2]);
        }
        for (int i3 = 0; i3 < this.f5305O0; i3++) {
            C0980i.m5700a(this.f5304N0[i3], i, arrayList, c0988o);
        }
    }

    /* renamed from: f1 */
    public int mo5740f1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.f5305O0; i4++) {
            C0956e c0956e = this.f5304N0[i4];
            if (i == 0 && (i3 = c0956e.f5155L0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = c0956e.f5157M0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: m */
    public void mo5547m(C0956e c0956e, HashMap<C0956e, C0956e> hashMap) {
        super.mo5547m(c0956e, hashMap);
        C0965j c0965j = (C0965j) c0956e;
        this.f5305O0 = 0;
        int i = c0965j.f5305O0;
        for (int i2 = 0; i2 < i; i2++) {
            mo5736a(hashMap.get(c0965j.f5304N0[i2]));
        }
    }
}
