package com.huantansheng.easyphotos.models.puzzle.p333i.p335b;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.b.f */
/* loaded from: classes.dex */
public class C5216f extends AbstractC5215e {
    public C5216f(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: f */
    public void mo9045f() {
        AbstractC5186b.EnumC5187a enumC5187a;
        int i = this.f20132k;
        if (i != 0) {
            if (i == 1) {
                enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
                m9065n(0, enumC5187a, 0.5f);
            } else if (i == 2) {
                m9068k(0, 0.5f);
                return;
            } else if (i == 3) {
                m9064o(0, 2, 1);
                return;
            } else if (i == 4) {
                m9064o(0, 1, 2);
                return;
            } else if (i == 5) {
                m9064o(0, 2, 2);
                return;
            }
        }
        enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
        m9065n(0, enumC5187a, 0.5f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p333i.p335b.AbstractC5215e
    /* renamed from: y */
    public int mo9044y() {
        return 6;
    }
}
