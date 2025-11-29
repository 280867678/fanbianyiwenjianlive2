package com.huantansheng.easyphotos.models.puzzle.p328i.p329a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.b */
/* loaded from: classes.dex */
public class C5134b extends AbstractC5133a {
    public C5134b(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        int i = this.f19958k;
        if (i == 0) {
            enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
        } else if (i != 1) {
            if (i == 2) {
                m8233k(0, 0.56f, 0.44f, 0.56f, 0.44f);
                return;
            } else if (i != 3) {
                return;
            } else {
                m8230n(0, 1, 2);
                return;
            }
        } else {
            enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
        }
        m8231m(0, enumC5114a, 0.56f, 0.44f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p329a.AbstractC5133a
    /* renamed from: w */
    public int mo8138w() {
        return 4;
    }
}
