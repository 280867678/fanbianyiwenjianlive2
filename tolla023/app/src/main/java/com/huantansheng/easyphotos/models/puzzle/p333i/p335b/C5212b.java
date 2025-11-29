package com.huantansheng.easyphotos.models.puzzle.p333i.p335b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.b */
/* loaded from: classes.dex */
public class C5212b extends AbstractC5215e {
    public C5212b(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: f */
    public void mo9045f() {
        AbstractC5186b.EnumC5187a enumC5187a;
        AbstractC5186b.EnumC5187a enumC5187a2;
        AbstractC5186b.EnumC5187a enumC5187a3;
        AbstractC5186b.EnumC5187a enumC5187a4;
        AbstractC5186b.EnumC5187a enumC5187a5;
        AbstractC5186b.EnumC5187a enumC5187a6;
        switch (this.f20132k) {
            case 0:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.4f);
                AbstractC5186b.EnumC5187a enumC5187a7 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a7, 0.5f);
                m9063p(2, 3, enumC5187a7);
                return;
            case 1:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.6f);
                enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
                m9063p(0, 3, enumC5187a);
                m9065n(3, enumC5187a, 0.5f);
                return;
            case 2:
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.4f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9063p(0, 3, enumC5187a2);
                m9065n(1, enumC5187a2, 0.5f);
                return;
            case 3:
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.4f);
                enumC5187a3 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9063p(1, 3, enumC5187a3);
                m9065n(0, enumC5187a3, 0.5f);
                return;
            case 4:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.75f);
                enumC5187a4 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9063p(1, 4, enumC5187a4);
                return;
            case 5:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.25f);
                enumC5187a5 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9063p(0, 4, enumC5187a5);
                return;
            case 6:
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.75f);
                enumC5187a4 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9063p(1, 4, enumC5187a4);
                return;
            case 7:
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.25f);
                enumC5187a5 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9063p(0, 4, enumC5187a5);
                return;
            case 8:
                AbstractC5186b.EnumC5187a enumC5187a8 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a8, 0.25f);
                m9065n(1, enumC5187a8, 0.6666667f);
                enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a, 0.5f);
                m9065n(3, enumC5187a, 0.5f);
                return;
            case 9:
                AbstractC5186b.EnumC5187a enumC5187a9 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a9, 0.25f);
                m9065n(1, enumC5187a9, 0.6666667f);
                enumC5187a6 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a6, 0.5f);
                m9065n(2, enumC5187a6, 0.5f);
                return;
            case 10:
                m9068k(0, 0.33333334f);
                enumC5187a6 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(2, enumC5187a6, 0.5f);
                return;
            case 11:
                m9068k(0, 0.6666667f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(1, enumC5187a2, 0.5f);
                return;
            case 12:
                m9067l(0, 0.33333334f, 0.6666667f);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(3, enumC5187a, 0.5f);
                return;
            case 13:
                m9067l(0, 0.6666667f, 0.33333334f);
                enumC5187a3 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a3, 0.5f);
                return;
            case 14:
                m9062q(0);
                return;
            default:
                m9063p(0, 5, AbstractC5186b.EnumC5187a.HORIZONTAL);
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p333i.p335b.AbstractC5215e
    /* renamed from: y */
    public int mo9044y() {
        return 15;
    }
}
