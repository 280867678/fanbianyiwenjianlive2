package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.h */
/* loaded from: classes.dex */
public class C5120h extends AbstractC5117e {
    public C5120h(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        AbstractC5088b.EnumC5089a enumC5089a2;
        AbstractC5088b.EnumC5089a enumC5089a3;
        switch (this.f19946k) {
            case 0:
                mo18641o(0, 2, 1);
                return;
            case 1:
                mo18641o(0, 1, 2);
                return;
            case 2:
            default:
                mo18639l(0, 0.6666667f, 0.5f);
                AbstractC5088b.EnumC5089a enumC5089a4 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(3, enumC5089a4, 0.5f);
                mo18640n(2, enumC5089a4, 0.5f);
                return;
            case 3:
                mo18639l(0, 0.5f, 0.6666667f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(3, enumC5089a, 0.5f);
                mo18640n(1, enumC5089a, 0.5f);
                return;
            case 4:
                mo18639l(0, 0.5f, 0.33333334f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(2, enumC5089a2, 0.5f);
                mo18640n(0, enumC5089a2, 0.5f);
                return;
            case 5:
                mo18639l(0, 0.33333334f, 0.5f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(1, enumC5089a2, 0.5f);
                mo18640n(0, enumC5089a2, 0.5f);
                return;
            case 6:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.8f);
                mo18642p(1, 5, AbstractC5088b.EnumC5089a.VERTICAL);
                return;
            case 7:
                AbstractC5088b.EnumC5089a enumC5089a5 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a5, 0.25f);
                mo18640n(1, enumC5089a5, 0.6666667f);
                enumC5089a3 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(1, enumC5089a3, 0.25f);
                mo18640n(2, enumC5089a3, 0.6666667f);
                mo18640n(4, enumC5089a3, 0.5f);
                return;
            case 8:
                mo18638k(0, 0.33333334f);
                mo18640n(1, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(4, enumC5089a3, 0.5f);
                return;
            case 9:
                mo18639l(0, 0.6666667f, 0.33333334f);
                mo18640n(3, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a2, 0.5f);
                return;
            case 10:
                mo18638k(0, 0.6666667f);
                mo18640n(2, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(1, enumC5089a, 0.5f);
                return;
            case 11:
                mo18639l(0, 0.33333334f, 0.6666667f);
                mo18640n(3, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a2, 0.5f);
                return;
            case 12:
                mo18638k(0, 0.33333334f);
                mo18640n(2, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(1, enumC5089a, 0.5f);
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 12;
    }
}
