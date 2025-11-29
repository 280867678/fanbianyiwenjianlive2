package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.g */
/* loaded from: classes.dex */
public class C5144g extends AbstractC5142e {
    public C5144g(int i) {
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
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.5f);
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(1, 4, enumC5114a);
                m8153p(0, 3, enumC5114a);
                return;
            case 1:
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(1, 4, enumC5114a);
                m8153p(0, 3, enumC5114a);
                return;
            case 2:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.5f);
                m8154o(1, 1, 2);
                return;
            case 3:
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.6666667f);
                m8153p(1, 3, AbstractC5113b.EnumC5114a.VERTICAL);
                m8158k(0, 0.5f);
                return;
            case 4:
                m8153p(0, 3, AbstractC5113b.EnumC5114a.VERTICAL);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(2, 3, enumC5114a);
                m8153p(0, 3, enumC5114a);
                return;
            case 5:
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a2, 0.6666667f);
                enumC5114a3 = AbstractC5113b.EnumC5114a.VERTICAL;
                break;
            case 6:
                enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a2, 0.6666667f);
                enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                break;
            case 7:
                AbstractC5113b.EnumC5114a enumC5114a4 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a4, 0.25f);
                m8155n(1, enumC5114a4, 0.6666667f);
                AbstractC5113b.EnumC5114a enumC5114a5 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(2, enumC5114a5, 0.5f);
                m8155n(1, enumC5114a5, 0.75f);
                m8155n(1, enumC5114a5, 0.33333334f);
                m8155n(0, enumC5114a5, 0.5f);
                return;
            case 8:
                AbstractC5113b.EnumC5114a enumC5114a6 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a6, 0.25f);
                m8155n(1, enumC5114a6, 0.6666667f);
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(2, 3, enumC5114a);
                m8153p(0, 3, enumC5114a);
                return;
            default:
                return;
        }
        m8155n(1, enumC5114a3, 0.75f);
        m8155n(0, enumC5114a2, 0.5f);
        m8155n(1, enumC5114a3, 0.4f);
        m8153p(0, 3, enumC5114a3);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 9;
    }
}
