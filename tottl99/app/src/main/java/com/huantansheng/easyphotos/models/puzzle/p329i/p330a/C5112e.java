package com.huantansheng.easyphotos.models.puzzle.p329i.p330a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.e */
/* loaded from: classes.dex */
public class C5112e extends AbstractC5108a {
    public C5112e(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5091d
    /* renamed from: f */
    public void mo18577f() {
        AbstractC5088b.EnumC5089a enumC5089a;
        int i = this.f19945k;
        if (i == 0) {
            enumC5089a = AbstractC5088b.EnumC5089a.HORIZONTAL;
        } else if (i != 1) {
            return;
        } else {
            enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
        }
        mo18624m(0, enumC5089a, 0.56f, 0.44f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p330a.AbstractC5108a
    /* renamed from: w */
    public int mo18647w() {
        return 2;
    }
}
