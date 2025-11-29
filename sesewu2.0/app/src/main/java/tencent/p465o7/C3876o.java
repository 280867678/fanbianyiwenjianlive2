package tencent.p465o7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.o */
/* loaded from: classes.dex */
public final class C3876o extends AbstractC3801j implements AbstractC3831l {

    /* renamed from: c */
    public final List f15960c;

    /* renamed from: d */
    public final List f15961d;

    /* renamed from: e */
    public C3806j4 f15962e;

    public C3876o(C3876o oVar) {
        super(oVar.f15729a);
        ArrayList arrayList = new ArrayList(oVar.f15960c.size());
        this.f15960c = arrayList;
        arrayList.addAll(oVar.f15960c);
        ArrayList arrayList2 = new ArrayList(oVar.f15961d.size());
        this.f15961d = arrayList2;
        arrayList2.addAll(oVar.f15961d);
        this.f15962e = oVar.f15962e;
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        C3806j4 a = this.f15962e.m6108a();
        for (int i = 0; i < this.f15960c.size(); i++) {
            if (i < list.size()) {
                a.m6104e((String) this.f15960c.get(i), j4Var.m6107b((AbstractC3891p) list.get(i)));
            } else {
                a.m6104e((String) this.f15960c.get(i), AbstractC3891p.f15993G);
            }
        }
        for (AbstractC3891p pVar : this.f15961d) {
            AbstractC3891p b = a.m6107b(pVar);
            if (b instanceof C3906q) {
                b = a.m6107b(pVar);
            }
            if (b instanceof C3771h) {
                return ((C3771h) b).f15672a;
            }
        }
        return AbstractC3891p.f15993G;
    }

    @Override // tencent.p465o7.AbstractC3801j, tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        return new C3876o(this);
    }

    public C3876o(String str, List list, List list2, C3806j4 j4Var) {
        super(str);
        this.f15960c = new ArrayList();
        this.f15962e = j4Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f15960c.add(((AbstractC3891p) it.next()).mo5676h());
            }
        }
        this.f15961d = new ArrayList(list2);
    }
}
