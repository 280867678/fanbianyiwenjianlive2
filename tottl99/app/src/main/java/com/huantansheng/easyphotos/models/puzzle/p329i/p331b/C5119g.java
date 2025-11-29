package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.g */
/* loaded from: classes.dex */
public class C5119g extends AbstractC5117e {
    public C5119g(int i) {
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
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(1, 4, enumC5089a);
                mo18642p(0, 3, enumC5089a);
                return;
            case 1:
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(1, 4, enumC5089a);
                mo18642p(0, 3, enumC5089a);
                return;
            case 2:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                mo18641o(1, 1, 2);
                return;
            case 3:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.6666667f);
                mo18642p(1, 3, AbstractC5088b.EnumC5089a.VERTICAL);
                mo18638k(0, 0.5f);
                return;
            case 4:
                mo18642p(0, 3, AbstractC5088b.EnumC5089a.VERTICAL);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(2, 3, enumC5089a);
                mo18642p(0, 3, enumC5089a);
                return;
            case 5:
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a2, 0.6666667f);
                enumC5089a3 = AbstractC5088b.EnumC5089a.VERTICAL;
                break;
            case 6:
                enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a2, 0.6666667f);
                enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                break;
            case 7:
                AbstractC5088b.EnumC5089a enumC5089a4 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a4, 0.25f);
                mo18640n(1, enumC5089a4, 0.6666667f);
                AbstractC5088b.EnumC5089a enumC5089a5 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(2, enumC5089a5, 0.5f);
                mo18640n(1, enumC5089a5, 0.75f);
                mo18640n(1, enumC5089a5, 0.33333334f);
                mo18640n(0, enumC5089a5, 0.5f);
                return;
            case 8:
                AbstractC5088b.EnumC5089a enumC5089a6 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a6, 0.25f);
                mo18640n(1, enumC5089a6, 0.6666667f);
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(2, 3, enumC5089a);
                mo18642p(0, 3, enumC5089a);
                return;
            default:
                return;
        }
        mo18640n(1, enumC5089a3, 0.75f);
        mo18640n(0, enumC5089a2, 0.5f);
        mo18640n(1, enumC5089a3, 0.4f);
        mo18642p(0, 3, enumC5089a3);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 9;
    }
}
