package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.b */
/* loaded from: classes.dex */
public class C5114b extends AbstractC5117e {
    public C5114b(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        AbstractC5088b.EnumC5089a enumC5089a2;
        AbstractC5088b.EnumC5089a enumC5089a3;
        AbstractC5088b.EnumC5089a enumC5089a4;
        AbstractC5088b.EnumC5089a enumC5089a5;
        AbstractC5088b.EnumC5089a enumC5089a6;
        switch (this.f19946k) {
            case 0:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.4f);
                AbstractC5088b.EnumC5089a enumC5089a7 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a7, 0.5f);
                mo18642p(2, 3, enumC5089a7);
                return;
            case 1:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.6f);
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(0, 3, enumC5089a);
                mo18640n(3, enumC5089a, 0.5f);
                return;
            case 2:
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.4f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(0, 3, enumC5089a2);
                mo18640n(1, enumC5089a2, 0.5f);
                return;
            case 3:
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.4f);
                enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(1, 3, enumC5089a3);
                mo18640n(0, enumC5089a3, 0.5f);
                return;
            case 4:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.75f);
                enumC5089a4 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(1, 4, enumC5089a4);
                return;
            case 5:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.25f);
                enumC5089a5 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(0, 4, enumC5089a5);
                return;
            case 6:
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.75f);
                enumC5089a4 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(1, 4, enumC5089a4);
                return;
            case 7:
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.25f);
                enumC5089a5 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(0, 4, enumC5089a5);
                return;
            case 8:
                AbstractC5088b.EnumC5089a enumC5089a8 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a8, 0.25f);
                mo18640n(1, enumC5089a8, 0.6666667f);
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a, 0.5f);
                mo18640n(3, enumC5089a, 0.5f);
                return;
            case 9:
                AbstractC5088b.EnumC5089a enumC5089a9 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a9, 0.25f);
                mo18640n(1, enumC5089a9, 0.6666667f);
                enumC5089a6 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a6, 0.5f);
                mo18640n(2, enumC5089a6, 0.5f);
                return;
            case 10:
                mo18638k(0, 0.33333334f);
                enumC5089a6 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(2, enumC5089a6, 0.5f);
                return;
            case 11:
                mo18638k(0, 0.6666667f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(1, enumC5089a2, 0.5f);
                return;
            case 12:
                mo18639l(0, 0.33333334f, 0.6666667f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(3, enumC5089a, 0.5f);
                return;
            case 13:
                mo18639l(0, 0.6666667f, 0.33333334f);
                enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a3, 0.5f);
                return;
            case 14:
                mo18643q(0);
                return;
            default:
                mo18642p(0, 5, AbstractC5088b.EnumC5089a.HORIZONTAL);
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 15;
    }
}
