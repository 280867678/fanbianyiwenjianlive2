package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.j */
/* loaded from: classes.dex */
public class C5122j extends AbstractC5117e {
    public C5122j(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        AbstractC5088b.EnumC5089a enumC5089a2;
        AbstractC5088b.EnumC5089a enumC5089a3;
        int i = this.f19946k;
        if (i != 0) {
            if (i == 1) {
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18642p(0, 3, enumC5089a);
            }
            if (i != 2) {
                if (i == 3) {
                    mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                    enumC5089a3 = AbstractC5088b.EnumC5089a.VERTICAL;
                } else if (i == 4) {
                    mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                    enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                } else if (i == 5) {
                    mo18640n(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                    enumC5089a3 = AbstractC5088b.EnumC5089a.HORIZONTAL;
                }
                mo18640n(1, enumC5089a3, 0.5f);
                return;
            }
            mo18640n(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
            enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
            mo18640n(0, enumC5089a2, 0.5f);
            return;
        }
        enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
        mo18642p(0, 3, enumC5089a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 6;
    }
}
