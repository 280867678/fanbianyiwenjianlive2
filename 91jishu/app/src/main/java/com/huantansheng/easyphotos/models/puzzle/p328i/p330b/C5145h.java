package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.h */
/* loaded from: classes.dex */
public class C5145h extends AbstractC5142e {
    public C5145h(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        AbstractC5113b.EnumC5114a enumC5114a2;
        AbstractC5113b.EnumC5114a enumC5114a3;
        switch (this.f19959k) {
            case 0:
                m8154o(0, 2, 1);
                return;
            case 1:
                m8154o(0, 1, 2);
                return;
            case 2:
            default:
                m8157l(0, 0.6666667f, 0.5f);
                AbstractC5113b.EnumC5114a enumC5114a4 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(3, enumC5114a4, 0.5f);
                m8155n(2, enumC5114a4, 0.5f);
                return;
            case 3:
                m8157l(0, 0.5f, 0.6666667f);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(3, enumC5114a, 0.5f);
                m8155n(1, enumC5114a, 0.5f);
                return;
            case 4:
                m8157l(0, 0.5f, 0.33333334f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(2, enumC5114a2, 0.5f);
                m8155n(0, enumC5114a2, 0.5f);
                return;
            case 5:
                m8157l(0, 0.33333334f, 0.5f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(1, enumC5114a2, 0.5f);
                m8155n(0, enumC5114a2, 0.5f);
                return;
            case 6:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.8f);
                m8153p(1, 5, AbstractC5113b.EnumC5114a.VERTICAL);
                return;
            case 7:
                AbstractC5113b.EnumC5114a enumC5114a5 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a5, 0.25f);
                m8155n(1, enumC5114a5, 0.6666667f);
                enumC5114a3 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(1, enumC5114a3, 0.25f);
                m8155n(2, enumC5114a3, 0.6666667f);
                m8155n(4, enumC5114a3, 0.5f);
                return;
            case 8:
                m8158k(0, 0.33333334f);
                m8155n(1, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(4, enumC5114a3, 0.5f);
                return;
            case 9:
                m8157l(0, 0.6666667f, 0.33333334f);
                m8155n(3, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a2, 0.5f);
                return;
            case 10:
                m8158k(0, 0.6666667f);
                m8155n(2, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(1, enumC5114a, 0.5f);
                return;
            case 11:
                m8157l(0, 0.33333334f, 0.6666667f);
                m8155n(3, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.5f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a2, 0.5f);
                return;
            case 12:
                m8158k(0, 0.33333334f);
                m8155n(2, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.5f);
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(1, enumC5114a, 0.5f);
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 12;
    }
}
