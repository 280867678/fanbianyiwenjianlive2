package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.f */
/* loaded from: classes.dex */
public class C5143f extends AbstractC5142e {
    public C5143f(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        int i = this.f19959k;
        if (i != 0) {
            if (i == 1) {
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a, 0.5f);
            } else if (i == 2) {
                m8158k(0, 0.5f);
                return;
            } else if (i == 3) {
                m8154o(0, 2, 1);
                return;
            } else if (i == 4) {
                m8154o(0, 1, 2);
                return;
            } else if (i == 5) {
                m8154o(0, 2, 2);
                return;
            }
        }
        enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
        m8155n(0, enumC5114a, 0.5f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 6;
    }
}
