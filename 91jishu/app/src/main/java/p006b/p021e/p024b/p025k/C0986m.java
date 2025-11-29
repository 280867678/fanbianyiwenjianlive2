package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import p006b.p021e.p024b.C0955c;

/* renamed from: b.e.b.k.m */
/* loaded from: classes.dex */
public class C0986m extends C0974e {

    /* renamed from: N0 */
    public ArrayList<C0974e> f5326N0 = new ArrayList<>();

    /* renamed from: a */
    public void m22108a(C0974e c0974e) {
        this.f5326N0.add(c0974e);
        if (c0974e.m22313L() != null) {
            ((C0986m) c0974e.m22313L()).m22105g1(c0974e);
        }
        c0974e.m22302Q0(this);
    }

    /* renamed from: e1 */
    public ArrayList<C0974e> m22107e1() {
        return this.f5326N0;
    }

    /* renamed from: f1 */
    public void mo22106f1() {
        ArrayList<C0974e> arrayList = this.f5326N0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0974e c0974e = this.f5326N0.get(i);
            if (c0974e instanceof C0986m) {
                ((C0986m) c0974e).mo22106f1();
            }
        }
    }

    /* renamed from: g1 */
    public void m22105g1(C0974e c0974e) {
        this.f5326N0.remove(c0974e);
        c0974e.mo22103k0();
    }

    /* renamed from: h1 */
    public void m22104h1() {
        this.f5326N0.clear();
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: k0 */
    public void mo22103k0() {
        this.f5326N0.clear();
        super.mo22103k0();
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: n0 */
    public void mo22102n0(C0955c c0955c) {
        super.mo22102n0(c0955c);
        int size = this.f5326N0.size();
        for (int i = 0; i < size; i++) {
            this.f5326N0.get(i).mo22102n0(c0955c);
        }
    }
}
