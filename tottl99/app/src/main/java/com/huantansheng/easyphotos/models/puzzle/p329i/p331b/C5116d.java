package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.d */
/* loaded from: classes.dex */
public class C5116d extends AbstractC5117e {
    public C5116d(int i) {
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
                mo18641o(0, 2, 2);
                return;
            case 1:
                AbstractC5088b.EnumC5089a enumC5089a4 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a4, 0.75f);
                mo18640n(0, enumC5089a4, 0.33333334f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(2, 4, enumC5089a);
                mo18642p(0, 4, enumC5089a);
                return;
            case 2:
                AbstractC5088b.EnumC5089a enumC5089a5 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a5, 0.75f);
                mo18640n(0, enumC5089a5, 0.33333334f);
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(2, 4, enumC5089a);
                mo18642p(0, 4, enumC5089a);
                return;
            case 3:
                AbstractC5088b.EnumC5089a enumC5089a6 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(0, enumC5089a6, 0.75f);
                mo18640n(0, enumC5089a6, 0.33333334f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(2, 3, enumC5089a2);
                mo18640n(1, enumC5089a2, 0.75f);
                mo18640n(1, enumC5089a2, 0.33333334f);
                mo18642p(0, 3, enumC5089a2);
                return;
            case 4:
                AbstractC5088b.EnumC5089a enumC5089a7 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a7, 0.75f);
                mo18640n(0, enumC5089a7, 0.33333334f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18642p(2, 3, enumC5089a2);
                mo18640n(1, enumC5089a2, 0.75f);
                mo18640n(1, enumC5089a2, 0.33333334f);
                mo18642p(0, 3, enumC5089a2);
                return;
            case 5:
                mo18642p(0, 3, AbstractC5088b.EnumC5089a.VERTICAL);
                enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(2, enumC5089a3, 0.75f);
                mo18640n(2, enumC5089a3, 0.33333334f);
                mo18642p(1, 3, enumC5089a3);
                mo18640n(0, enumC5089a3, 0.75f);
                mo18640n(0, enumC5089a3, 0.33333334f);
                return;
            case 6:
                mo18642p(0, 3, AbstractC5088b.EnumC5089a.HORIZONTAL);
                enumC5089a3 = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(2, enumC5089a3, 0.75f);
                mo18640n(2, enumC5089a3, 0.33333334f);
                mo18642p(1, 3, enumC5089a3);
                mo18640n(0, enumC5089a3, 0.75f);
                mo18640n(0, enumC5089a3, 0.33333334f);
                return;
            case 7:
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                mo18641o(1, 1, 3);
                return;
            default:
                return;
        }
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 8;
    }
}
