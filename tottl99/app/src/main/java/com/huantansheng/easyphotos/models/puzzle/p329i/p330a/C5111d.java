package com.huantansheng.easyphotos.models.puzzle.p329i.p330a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.d */
/* loaded from: classes.dex */
public class C5111d extends AbstractC5108a {
    public C5111d(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        AbstractC5088b.EnumC5089a enumC5089a2;
        int i = this.f19945k;
        if (i != 0) {
            if (i == 1) {
                mo18623l(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.VERTICAL;
            } else if (i == 2) {
                mo18623l(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
                mo18624m(0, enumC5089a, 0.56f, 0.44f);
            } else if (i == 3) {
                mo18623l(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.5f);
                enumC5089a2 = AbstractC5088b.EnumC5089a.HORIZONTAL;
            } else if (i != 4) {
                if (i != 5) {
                    return;
                }
                mo18624m(0, AbstractC5088b.EnumC5089a.VERTICAL, 0.56f, 0.44f);
                mo18624m(1, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.44f, 0.56f);
                return;
            } else {
                mo18624m(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.44f, 0.56f);
            }
            mo18624m(1, enumC5089a2, 0.56f, 0.44f);
            return;
        }
        mo18623l(0, AbstractC5088b.EnumC5089a.HORIZONTAL, 0.5f);
        enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
        mo18624m(0, enumC5089a, 0.56f, 0.44f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p330a.AbstractC5108a
    /* renamed from: w */
    public int mo18647w() {
        return 6;
    }
}
