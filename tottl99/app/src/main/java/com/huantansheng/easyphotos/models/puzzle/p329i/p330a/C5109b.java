package com.huantansheng.easyphotos.models.puzzle.p329i.p330a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.b */
/* loaded from: classes.dex */
public class C5109b extends AbstractC5108a {
    public C5109b(int i) {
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
            if (i == 2) {
                mo18622k(0, 0.56f, 0.44f, 0.56f, 0.44f);
                return;
            } else if (i != 3) {
                return;
            } else {
                mo18625n(0, 1, 2);
                return;
            }
        } else {
            enumC5089a = AbstractC5088b.EnumC5089a.VERTICAL;
        }
        mo18624m(0, enumC5089a, 0.56f, 0.44f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p329i.p330a.AbstractC5108a
    /* renamed from: w */
    public int mo18647w() {
        return 4;
    }
}
