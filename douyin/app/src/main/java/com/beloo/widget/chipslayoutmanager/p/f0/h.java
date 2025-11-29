package com.beloo.widget.chipslayoutmanager.p.f0;

import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.j;
import com.beloo.widget.chipslayoutmanager.p.o;

/* compiled from: CriteriaPolitePositionReached.java */
/* loaded from: classes.dex */
public class h extends n implements p, j {

    /* renamed from: b  reason: collision with root package name */
    private boolean f3308b;

    /* renamed from: c  reason: collision with root package name */
    private int f3309c;

    h(a aVar, p pVar, int i) {
        super(pVar);
        this.f3309c = i;
        aVar.b(this);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.f0.n, com.beloo.widget.chipslayoutmanager.p.f0.p
    public boolean a(a aVar) {
        return super.a(aVar) || this.f3308b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.j
    public void a(com.beloo.widget.chipslayoutmanager.p.h hVar) {
        if (!this.f3308b && hVar.s() != 0) {
            for (o oVar : hVar.u()) {
                if (oVar.a() == this.f3309c) {
                    this.f3308b = true;
                    return;
                }
            }
        }
    }
}
