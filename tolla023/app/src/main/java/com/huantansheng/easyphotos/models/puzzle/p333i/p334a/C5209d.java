package com.huantansheng.easyphotos.models.puzzle.p333i.p334a;

import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;

/* renamed from: com.huantansheng.easyphotos.models.puzzle.i.a.d */
/* loaded from: classes.dex */
public class C5209d extends AbstractC5206a {
    public C5209d(int i) {
        super(i);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.AbstractC5189d
    /* renamed from: f */
    public void mo9045f() {
        AbstractC5186b.EnumC5187a enumC5187a;
        AbstractC5186b.EnumC5187a enumC5187a2;
        int i = this.f20131k;
        if (i != 0) {
            if (i == 1) {
                m9142l(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.5f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.VERTICAL;
            } else if (i == 2) {
                m9142l(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                enumC5187a = AbstractC5186b.EnumC5187a.HORIZONTAL;
                m9141m(0, enumC5187a, 0.56f, 0.44f);
            } else if (i == 3) {
                m9142l(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.5f);
                enumC5187a2 = AbstractC5186b.EnumC5187a.HORIZONTAL;
            } else if (i != 4) {
                if (i != 5) {
                    return;
                }
                m9141m(0, AbstractC5186b.EnumC5187a.VERTICAL, 0.56f, 0.44f);
                m9141m(1, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.44f, 0.56f);
                return;
            } else {
                m9141m(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.44f, 0.56f);
            }
            m9141m(1, enumC5187a2, 0.56f, 0.44f);
            return;
        }
        m9142l(0, AbstractC5186b.EnumC5187a.HORIZONTAL, 0.5f);
        enumC5187a = AbstractC5186b.EnumC5187a.VERTICAL;
        m9141m(0, enumC5187a, 0.56f, 0.44f);
    }

    @Override // com.huantansheng.easyphotos.models.puzzle.p333i.p334a.AbstractC5206a
    /* renamed from: w */
    public int mo9048w() {
        return 6;
    }
}
