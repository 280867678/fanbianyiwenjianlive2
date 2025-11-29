package com.bigkoo.pickerview.p110a;

import com.contrarywind.p132a.AbstractC4102a;
import java.util.List;

/* renamed from: com.bigkoo.pickerview.a.a */
/* loaded from: classes2.dex */
public class C3501a<T> implements AbstractC4102a {

    /* renamed from: a */
    private List<T> f10415a;

    public C3501a(List<T> list) {
        this.f10415a = list;
    }

    @Override // com.contrarywind.p132a.AbstractC4102a
    /* renamed from: a */
    public Object mo56907a(int i) {
        return (i < 0 || i >= this.f10415a.size()) ? "" : this.f10415a.get(i);
    }

    @Override // com.contrarywind.p132a.AbstractC4102a
    /* renamed from: a */
    public int mo56908a() {
        return this.f10415a.size();
    }

    @Override // com.contrarywind.p132a.AbstractC4102a
    /* renamed from: a */
    public int mo56906a(Object obj) {
        return this.f10415a.indexOf(obj);
    }
}
