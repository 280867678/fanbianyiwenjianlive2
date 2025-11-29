package com.huantansheng.easyphotos.models.puzzle.p328i.p329a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.d */
/* loaded from: classes.dex */
public class C5136d extends AbstractC5133a {
    public C5136d(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5116d
    /* renamed from: f */
    public void mo8135f() {
        AbstractC5113b.EnumC5114a enumC5114a;
        AbstractC5113b.EnumC5114a enumC5114a2;
        int i = this.f19958k;
        if (i != 0) {
            if (i == 1) {
                m8232l(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.5f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.VERTICAL;
            } else if (i == 2) {
                m8232l(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                enumC5114a = AbstractC5113b.EnumC5114a.HORIZONTAL;
                m8231m(0, enumC5114a, 0.56f, 0.44f);
            } else if (i == 3) {
                m8232l(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.5f);
                enumC5114a2 = AbstractC5113b.EnumC5114a.HORIZONTAL;
            } else if (i != 4) {
                if (i != 5) {
                    return;
                }
                m8231m(0, AbstractC5113b.EnumC5114a.VERTICAL, 0.56f, 0.44f);
                m8231m(1, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.44f, 0.56f);
                return;
            } else {
                m8231m(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.44f, 0.56f);
            }
            m8231m(1, enumC5114a2, 0.56f, 0.44f);
            return;
        }
        m8232l(0, AbstractC5113b.EnumC5114a.HORIZONTAL, 0.5f);
        enumC5114a = AbstractC5113b.EnumC5114a.VERTICAL;
        m8231m(0, enumC5114a, 0.56f, 0.44f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p328i.p329a.AbstractC5133a
    /* renamed from: w */
    public int mo8138w() {
        return 6;
    }
}
