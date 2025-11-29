package com.huantansheng.easyphotos.models.puzzle.p328i.p330b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.c */
/* loaded from: classes.dex */
public class C5140c extends AbstractC5142e {
    public C5140c(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        AbstractC5113b.EnumC5114a enumC5114a2;
        int i = this.f19959k;
        if (i == 0) {
            m8158k(0, 0.5f);
            return;
        }
        if (i != 1) {
            if (i == 2) {
                m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.6666667f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
            } else if (i == 3) {
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.33333334f);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
            } else if (i != 4) {
                if (i != 5) {
                    m8153p(0, 4, AbstractC5113b.EnumC5114a.HORIZONTAL);
                    return;
                }
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                AbstractC5113b.EnumC5114a enumC5114a3 = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8155n(1, enumC5114a3, 0.6666667f);
                m8155n(1, enumC5114a3, 0.33333334f);
                return;
            } else {
                m8155n(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.6666667f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
            }
            m8153p(1, 3, enumC5114a2);
            return;
        }
        m8155n(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.33333334f);
        enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
        m8153p(0, 3, enumC5114a);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e
    /* renamed from: y */
    public int mo8134y() {
        return 6;
    }
}
