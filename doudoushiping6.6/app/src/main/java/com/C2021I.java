package com;

import arm.l7;
import arm.xa;
import arm.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۖۢۖۖۢۢۢۢۢۢۢۖۢۢۖۖۖۖۖۢۢۢۢۢۖۖۢۖۖۖ */
/* renamed from: com.I */
/* loaded from: classes6.dex */
public class C2021I<Model, Data> implements xa<Model, Data> {

    /* renamed from: a */
    public final List<xa<Model, Data>> f4012a;

    /* renamed from: b */
    public final y<List<Throwable>> f4013b;

    public C2021I(List<xa<Model, Data>> list, y<List<Throwable>> yVar) {
        this.f4012a = list;
        this.f4013b = yVar;
    }

    /* renamed from: a */
    public xa.a<Data> m68450a(Model model, int i, int i2, l7 l7Var) {
        C11437rQ a;
        int size = this.f4012a.size();
        ArrayList arrayList = new ArrayList(size);
        AbstractC4545dz dzVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC2020H h = this.f4012a.get(i3);
            if (h.m68453a(model) && (a = h.m68452a(model, i, i2, l7Var)) != null) {
                dzVar = a.f39159a;
                arrayList.add(a.f39161c);
            }
        }
        if (arrayList.isEmpty() || dzVar == null) {
            return null;
        }
        return new C11437rQ(dzVar, new C2019G(arrayList, this.f4013b));
    }

    /* renamed from: a */
    public boolean m68451a(Model model) {
        Iterator<xa<Model, Data>> it2 = this.f4012a.iterator();
        while (it2.hasNext()) {
            if (it2.next().m68453a(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("MultiModelLoader{modelLoaders=");
        a.append(Arrays.toString(this.f4012a.toArray()));
        a.append('}');
        return a.toString();
    }
}
