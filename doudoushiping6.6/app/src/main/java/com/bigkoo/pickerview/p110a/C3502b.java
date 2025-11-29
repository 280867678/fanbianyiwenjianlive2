package com.bigkoo.pickerview.p110a;

import com.contrarywind.p132a.AbstractC4102a;

/* renamed from: com.bigkoo.pickerview.a.b */
/* loaded from: classes2.dex */
public class C3502b implements AbstractC4102a {

    /* renamed from: a */
    private int f10416a;

    /* renamed from: b */
    private int f10417b;

    public C3502b(int i, int i2) {
        this.f10416a = i;
        this.f10417b = i2;
    }

    @Override // com.contrarywind.p132a.AbstractC4102a
    /* renamed from: a */
    public Object mo56907a(int i) {
        if (i < 0 || i >= mo56908a()) {
            return 0;
        }
        return Integer.valueOf(this.f10416a + i);
    }

    @Override // com.contrarywind.p132a.AbstractC4102a
    /* renamed from: a */
    public int mo56908a() {
        return (this.f10417b - this.f10416a) + 1;
    }

    @Override // com.contrarywind.p132a.AbstractC4102a
    /* renamed from: a */
    public int mo56906a(Object obj) {
        try {
            return ((Integer) obj).intValue() - this.f10416a;
        } catch (Exception unused) {
            return -1;
        }
    }
}
