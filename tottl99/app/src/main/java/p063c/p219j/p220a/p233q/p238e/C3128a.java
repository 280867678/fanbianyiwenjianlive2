package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import p006b.p021e.p024b.C0937c;

/* renamed from: b.e.b.k.m */
/* loaded from: classes.dex */
public class C0968m extends C0956e {

    /* renamed from: N0 */
    public ArrayList<C0956e> f5320N0 = new ArrayList<>();

    /* renamed from: a */
    public void mo5761a(C0956e c0956e) {
        this.f5320N0.add(c0956e);
        if (c0956e.mo5597L() != null) {
            ((C0968m) c0956e.mo5597L()).mo5763g1(c0956e);
        }
        c0956e.mo5608Q0(this);
    }

    /* renamed from: e1 */
    public ArrayList<C0956e> mo5762e1() {
        return this.f5320N0;
    }

    /* renamed from: f1 */
    public void mo5683f1() {
        ArrayList<C0956e> arrayList = this.f5320N0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0956e c0956e = this.f5320N0.get(i);
            if (c0956e instanceof C0968m) {
                ((C0968m) c0956e).mo5683f1();
            }
        }
    }

    /* renamed from: g1 */
    public void mo5763g1(C0956e c0956e) {
        this.f5320N0.remove(c0956e);
        c0956e.mo5642k0();
    }

    /* renamed from: h1 */
    public void mo5764h1() {
        this.f5320N0.clear();
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: k0 */
    public void mo5642k0() {
        this.f5320N0.clear();
        super.mo5642k0();
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: n0 */
    public void mo5647n0(C0937c c0937c) {
        super.mo5647n0(c0937c);
        int size = this.f5320N0.size();
        for (int i = 0; i < size; i++) {
            this.f5320N0.get(i).mo5647n0(c0937c);
        }
    }
}
