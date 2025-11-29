package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.k */
/* loaded from: classes.dex */
public class C5148k extends AbstractC5142e {

    /* renamed from: l */
    private float f19960l = 0.5f;

    public C5148k(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        AbstractC5113b.EnumC5114a enumC5114a2;
        AbstractC5113b.EnumC5114a enumC5114a3;
        int i = this.f19959k;
        if (i != 0) {
            if (i == 1) {
                enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
                m8155n(0, enumC5114a, this.f19960l);
            }
            if (i != 2) {
                if (i == 3) {
                    enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                } else if (i == 4) {
                    enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
                } else if (i == 5) {
                    enumC5114a3 = AbstractC5113b.EnumC5114a.VERTICAL;
                }
                m8155n(0, enumC5114a3, 0.6666667f);
                return;
            }
            enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
            m8155n(0, enumC5114a2, 0.33333334f);
            return;
        }
        enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
        m8155n(0, enumC5114a, this.f19960l);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 6;
    }
}
