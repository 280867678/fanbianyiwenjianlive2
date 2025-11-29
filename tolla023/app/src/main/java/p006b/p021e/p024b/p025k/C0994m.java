package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import p006b.p021e.p024b.C0963c;

/* renamed from: b.e.b.k.m */
/* loaded from: classes.dex */
public class C0994m extends C0982e {

    /* renamed from: N0 */
    public ArrayList<C0982e> f5311N0 = new ArrayList<>();

    /* renamed from: a */
    public void m23153a(C0982e c0982e) {
        this.f5311N0.add(c0982e);
        if (c0982e.m23358L() != null) {
            ((C0994m) c0982e.m23358L()).m23150g1(c0982e);
        }
        c0982e.m23347Q0(this);
    }

    /* renamed from: e1 */
    public ArrayList<C0982e> m23152e1() {
        return this.f5311N0;
    }

    /* renamed from: f1 */
    public void mo23151f1() {
        ArrayList<C0982e> arrayList = this.f5311N0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0982e c0982e = this.f5311N0.get(i);
            if (c0982e instanceof C0994m) {
                ((C0994m) c0982e).mo23151f1();
            }
        }
    }

    /* renamed from: g1 */
    public void m23150g1(C0982e c0982e) {
        this.f5311N0.remove(c0982e);
        c0982e.mo23148k0();
    }

    /* renamed from: h1 */
    public void m23149h1() {
        this.f5311N0.clear();
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: k0 */
    public void mo23148k0() {
        this.f5311N0.clear();
        super.mo23148k0();
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: n0 */
    public void mo23147n0(C0963c c0963c) {
        super.mo23147n0(c0963c);
        int size = this.f5311N0.size();
        for (int i = 0; i < size; i++) {
            this.f5311N0.get(i).mo23147n0(c0963c);
        }
    }
}
