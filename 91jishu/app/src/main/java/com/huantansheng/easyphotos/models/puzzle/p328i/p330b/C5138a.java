package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.a */
/* loaded from: classes.dex */
public class C5138a extends AbstractC5142e {
    public C5138a(int i) {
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
                m8154o(0, 3, 1);
                return;
            case 1:
                m8154o(0, 1, 3);
                return;
            case 2:
                m8153p(0, 4, AbstractC5113b.EnumC5114a.VERTICAL);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(3, enumC5114a, 0.8f);
                m8155n(2, enumC5114a, 0.6f);
                m8155n(1, enumC5114a, 0.4f);
                m8155n(0, enumC5114a, 0.2f);
                return;
            case 3:
                m8153p(0, 4, AbstractC5113b.EnumC5114a.HORIZONTAL);
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(3, enumC5114a, 0.8f);
                m8155n(2, enumC5114a, 0.6f);
                m8155n(1, enumC5114a, 0.4f);
                m8155n(0, enumC5114a, 0.2f);
                return;
            case 4:
                m8153p(0, 4, AbstractC5113b.EnumC5114a.VERTICAL);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(3, enumC5114a2, 0.2f);
                m8155n(2, enumC5114a2, 0.4f);
                m8155n(1, enumC5114a2, 0.6f);
                m8155n(0, enumC5114a2, 0.8f);
                return;
            case 5:
                m8153p(0, 4, AbstractC5113b.EnumC5114a.HORIZONTAL);
                enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(3, enumC5114a2, 0.2f);
                m8155n(2, enumC5114a2, 0.4f);
                m8155n(1, enumC5114a2, 0.6f);
                m8155n(0, enumC5114a2, 0.8f);
                return;
            case 6:
                m8153p(0, 3, AbstractC5113b.EnumC5114a.HORIZONTAL);
                enumC5114a3 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(2, 3, enumC5114a3);
                m8153p(1, 2, enumC5114a3);
                m8153p(0, 3, enumC5114a3);
                return;
            case 7:
                m8153p(0, 3, AbstractC5113b.EnumC5114a.VERTICAL);
                enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8153p(2, 3, enumC5114a3);
                m8153p(1, 2, enumC5114a3);
                m8153p(0, 3, enumC5114a3);
                return;
            case 8:
                AbstractC5113b.EnumC5114a enumC5114a4 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(0, enumC5114a4, 0.8f);
                AbstractC5113b.EnumC5114a enumC5114a5 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(1, 5, enumC5114a5);
                m8155n(0, enumC5114a4, 0.5f);
                m8155n(1, enumC5114a5, 0.5f);
                return;
            case 9:
                m8153p(0, 3, AbstractC5113b.EnumC5114a.HORIZONTAL);
                AbstractC5113b.EnumC5114a enumC5114a6 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8153p(2, 2, enumC5114a6);
                m8153p(1, 3, enumC5114a6);
                m8155n(0, enumC5114a6, 0.75f);
                m8155n(0, enumC5114a6, 0.33333334f);
                return;
            case 10:
                m8154o(0, 2, 1);
                AbstractC5113b.EnumC5114a enumC5114a7 = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(5, enumC5114a7, 0.5f);
                m8155n(4, enumC5114a7, 0.5f);
                return;
            default:
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 11;
    }
}
