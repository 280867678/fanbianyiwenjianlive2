package com.huantansheng.easyphotos.models.puzzle.p333i.p335b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.c */
/* loaded from: classes.dex */
public class C5213c extends AbstractC5215e {
    public C5213c(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: f */
    public void mo9045f() {
        AbstractC5186b.EnumC5187a enumC5187a;
        AbstractC5186b.EnumC5187a enumC5187a2;
        int i = this.f20132k;
        if (i == 0) {
            m9068k(0, 0.5f);
            return;
        }
        if (i != 1) {
            if (i == 2) {
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.6666667f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.VERTICAL;
            } else if (i == 3) {
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.33333334f);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
            } else if (i != 4) {
                if (i != 5) {
                    m9063p(0, 4, AbstractC5186b.EnumC5187a.HORIZONTAL);
                    return;
                }
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                AbstractC5186b.EnumC5187a enumC5187a3 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(1, enumC5187a3, 0.6666667f);
                m9065n(1, enumC5187a3, 0.33333334f);
                return;
            } else {
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.6666667f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
            }
            m9063p(1, 3, enumC5187a2);
            return;
        }
        m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.33333334f);
        enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
        m9063p(0, 3, enumC5187a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p333i.p335b.AbstractC5215e
    /* renamed from: y */
    public int mo9044y() {
        return 6;
    }
}
