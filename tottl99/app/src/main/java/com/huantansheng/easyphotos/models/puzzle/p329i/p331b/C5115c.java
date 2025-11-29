package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.c */
/* loaded from: classes.dex */
public class C5115c extends AbstractC5117e {
    public C5115c(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        AbstractC5088b.EnumC5089a enumC5089a2;
        int i = this.f19946k;
        if (i == 0) {
            mo18638k(0, 0.5f);
            return;
        }
        if (i != 1) {
            if (i == 2) {
                mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.6666667f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
            } else if (i == 3) {
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.33333334f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
            } else if (i != 4) {
                if (i != 5) {
                    mo18642p(0, 4, AbstractC5088b.EnumC5089a.HORIZONTAL);
                    return;
                }
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                AbstractC5088b.EnumC5089a enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18640n(1, enumC5089a3, 0.6666667f);
                mo18640n(1, enumC5089a3, 0.33333334f);
                return;
            } else {
                mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.6666667f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
            }
            mo18642p(1, 3, enumC5089a2);
            return;
        }
        mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.33333334f);
        enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
        mo18642p(0, 3, enumC5089a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 6;
    }
}
