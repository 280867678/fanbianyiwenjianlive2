package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: CriteriaDownLayouterFinished.java */
/* loaded from: classes.dex */
class e implements p {

    /* renamed from: a  reason: collision with root package name */
    private boolean f3306a;

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        this.f3306a = this.f3306a || aVar.t() >= aVar.e();
        return this.f3306a;
    }
}
