package com.huantansheng.easyphotos.models.puzzle.p333i.p335b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.h */
/* loaded from: classes.dex */
public class C5218h extends AbstractC5215e {
    public C5218h(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: f */
    public void mo9045f() {
        AbstractC5186b.EnumC5187a enumC5187a;
        AbstractC5186b.EnumC5187a enumC5187a2;
        AbstractC5186b.EnumC5187a enumC5187a3;
        switch (this.f20132k) {
            case 0:
                m9064o(0, 2, 1);
                return;
            case 1:
                m9064o(0, 1, 2);
                return;
            case 2:
            default:
                m9067l(0, 0.6666667f, 0.5f);
                AbstractC5186b.EnumC5187a enumC5187a4 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(3, enumC5187a4, 0.5f);
                m9065n(2, enumC5187a4, 0.5f);
                return;
            case 3:
                m9067l(0, 0.5f, 0.6666667f);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(3, enumC5187a, 0.5f);
                m9065n(1, enumC5187a, 0.5f);
                return;
            case 4:
                m9067l(0, 0.5f, 0.33333334f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(2, enumC5187a2, 0.5f);
                m9065n(0, enumC5187a2, 0.5f);
                return;
            case 5:
                m9067l(0, 0.33333334f, 0.5f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(1, enumC5187a2, 0.5f);
                m9065n(0, enumC5187a2, 0.5f);
                return;
            case 6:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.8f);
                m9063p(1, 5, AbstractC5186b.EnumC5187a.VERTICAL);
                return;
            case 7:
                AbstractC5186b.EnumC5187a enumC5187a5 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a5, 0.25f);
                m9065n(1, enumC5187a5, 0.6666667f);
                enumC5187a3 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(1, enumC5187a3, 0.25f);
                m9065n(2, enumC5187a3, 0.6666667f);
                m9065n(4, enumC5187a3, 0.5f);
                return;
            case 8:
                m9068k(0, 0.33333334f);
                m9065n(1, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                enumC5187a3 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(4, enumC5187a3, 0.5f);
                return;
            case 9:
                m9067l(0, 0.6666667f, 0.33333334f);
                m9065n(3, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a2, 0.5f);
                return;
            case 10:
                m9068k(0, 0.6666667f);
                m9065n(2, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(1, enumC5187a, 0.5f);
                return;
            case 11:
                m9067l(0, 0.33333334f, 0.6666667f);
                m9065n(3, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.5f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a2, 0.5f);
                return;
            case 12:
                m9068k(0, 0.33333334f);
                m9065n(2, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.5f);
                enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(1, enumC5187a, 0.5f);
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p333i.p335b.AbstractC5215e
    /* renamed from: y */
    public int mo9044y() {
        return 12;
    }
}
