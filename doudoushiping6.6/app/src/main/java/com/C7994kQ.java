package com;

import arm.l7;
import arm.oa;
import arm.xa;

/* compiled from: ۢۢۢۢۢۖۖۢۢۖۢۢۢۖۖۖۖۢۖۖۖۢۖۢۢۖۖۖۖۖ */
/* renamed from: com.kQ */
/* loaded from: classes6.dex */
public final class C7994kQ<Model, Data> implements xa<Model, Data> {

    /* renamed from: a */
    public final oa.a<Data> f26097a;

    public C7994kQ(oa.a<Data> aVar) {
        this.f26097a = aVar;
    }

    /* renamed from: a */
    public xa.a<Data> m43638a(Model model, int i, int i2, l7 l7Var) {
        return new C11437rQ(new C8045lO(model), new C7991kN(model.toString(), this.f26097a));
    }

    /* renamed from: a */
    public boolean m43639a(Model model) {
        return model.toString().startsWith("data:image");
    }
}
