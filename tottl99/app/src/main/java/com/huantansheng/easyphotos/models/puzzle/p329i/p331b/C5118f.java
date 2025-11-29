package com.huantansheng.easyphotos.models.puzzle.p329i.p331b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.f */
/* loaded from: classes.dex */
public class C5118f extends AbstractC5117e {
    public C5118f(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        int i = this.f19946k;
        if (i != 0) {
            if (i == 1) {
                enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
                mo18640n(0, enumC5089a, 0.5f);
            } else if (i == 2) {
                mo18638k(0, 0.5f);
                return;
            } else if (i == 3) {
                mo18641o(0, 2, 1);
                return;
            } else if (i == 4) {
                mo18641o(0, 1, 2);
                return;
            } else if (i == 5) {
                mo18641o(0, 2, 2);
                return;
            }
        }
        enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
        mo18640n(0, enumC5089a, 0.5f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e
    /* renamed from: y */
    public int mo18648y() {
        return 6;
    }
}
