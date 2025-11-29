package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.b */
/* loaded from: classes.dex */
public class C5139b extends AbstractC5142e {
    public C5139b(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        AbstractC5113b.EnumC5114a enumC5114a2;
        AbstractC5113b.EnumC5114a enumC5114a3;
        AbstractC5113b.EnumC5114a enumC5114a4;
        AbstractC5113b.EnumC5114a enumC5114a5;
        AbstractC5113b.EnumC5114a enumC5114a6;
        switch (this.f19959k) {
            case 0:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.4f);
                AbstractC5113b.EnumC5114a enumC5114a7 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a7, 0.5f);
                m8153p(2, 3, enumC5114a7);
                return;
            case 1:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.6f);
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(0, 3, enumC5114a);
                m8155n(3, enumC5114a, 0.5f);
                return;
            case 2:
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.4f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(0, 3, enumC5114a2);
                m8155n(1, enumC5114a2, 0.5f);
                return;
            case 3:
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.4f);
                enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(1, 3, enumC5114a3);
                m8155n(0, enumC5114a3, 0.5f);
                return;
            case 4:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.75f);
                enumC5114a4 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(1, 4, enumC5114a4);
                return;
            case 5:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.25f);
                enumC5114a5 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(0, 4, enumC5114a5);
                return;
            case 6:
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.75f);
                enumC5114a4 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(1, 4, enumC5114a4);
                return;
            case 7:
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.25f);
                enumC5114a5 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(0, 4, enumC5114a5);
                return;
            case 8:
                AbstractC5113b.EnumC5114a enumC5114a8 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a8, 0.25f);
                m8155n(1, enumC5114a8, 0.6666667f);
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a, 0.5f);
                m8155n(3, enumC5114a, 0.5f);
                return;
            case 9:
                AbstractC5113b.EnumC5114a enumC5114a9 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a9, 0.25f);
                m8155n(1, enumC5114a9, 0.6666667f);
                enumC5114a6 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a6, 0.5f);
                m8155n(2, enumC5114a6, 0.5f);
                return;
            case 10:
                m8158k(0, 0.33333334f);
                enumC5114a6 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(2, enumC5114a6, 0.5f);
                return;
            case 11:
                m8158k(0, 0.6666667f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(1, enumC5114a2, 0.5f);
                return;
            case 12:
                m8157l(0, 0.33333334f, 0.6666667f);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(3, enumC5114a, 0.5f);
                return;
            case 13:
                m8157l(0, 0.6666667f, 0.33333334f);
                enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a3, 0.5f);
                return;
            case 14:
                m8152q(0);
                return;
            default:
                m8153p(0, 5, AbstractC5113b.EnumC5114a.HORIZONTAL);
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 15;
    }
}
