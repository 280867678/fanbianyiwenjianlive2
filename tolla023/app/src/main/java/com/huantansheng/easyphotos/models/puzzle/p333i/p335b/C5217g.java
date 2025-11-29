package com.huantansheng.easyphotos.models.puzzle.p333i.p335b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.g */
/* loaded from: classes.dex */
public class C5217g extends AbstractC5215e {
    public C5217g(int i) {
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
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.5f);
                enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
                m9063p(1, 4, enumC5187a);
                m9063p(0, 3, enumC5187a);
                return;
            case 1:
                m9065n(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9063p(1, 4, enumC5187a);
                m9063p(0, 3, enumC5187a);
                return;
            case 2:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.5f);
                m9064o(1, 1, 2);
                return;
            case 3:
                m9065n(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.6666667f);
                m9063p(1, 3, AbstractC5186b.EnumC5187a.VERTICAL);
                m9068k(0, 0.5f);
                return;
            case 4:
                m9063p(0, 3, AbstractC5186b.EnumC5187a.VERTICAL);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9063p(2, 3, enumC5187a);
                m9063p(0, 3, enumC5187a);
                return;
            case 5:
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a2, 0.6666667f);
                enumC5187a3 = AbstractC5186b.EnumC5187a.VERTICAL;
                break;
            case 6:
                enumC5187a2 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a2, 0.6666667f);
                enumC5187a3 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                break;
            case 7:
                AbstractC5186b.EnumC5187a enumC5187a4 = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a4, 0.25f);
                m9065n(1, enumC5187a4, 0.6666667f);
                AbstractC5186b.EnumC5187a enumC5187a5 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(2, enumC5187a5, 0.5f);
                m9065n(1, enumC5187a5, 0.75f);
                m9065n(1, enumC5187a5, 0.33333334f);
                m9065n(0, enumC5187a5, 0.5f);
                return;
            case 8:
                AbstractC5186b.EnumC5187a enumC5187a6 = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9065n(0, enumC5187a6, 0.25f);
                m9065n(1, enumC5187a6, 0.6666667f);
                enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
                m9063p(2, 3, enumC5187a);
                m9063p(0, 3, enumC5187a);
                return;
            default:
                return;
        }
        m9065n(1, enumC5187a3, 0.75f);
        m9065n(0, enumC5187a2, 0.5f);
        m9065n(1, enumC5187a3, 0.4f);
        m9063p(0, 3, enumC5187a3);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p333i.p335b.AbstractC5215e
    /* renamed from: y */
    public int mo9044y() {
        return 9;
    }
}
