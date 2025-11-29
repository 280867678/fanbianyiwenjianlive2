package com.beloo.widget.chipslayoutmanager.p.e0;

import com.beloo.widget.chipslayoutmanager.p.a;

/* compiled from: MaxViewsBreaker.java */
/* loaded from: classes.dex */
public class o extends s {

    /* renamed from: b  reason: collision with root package name */
    private int f3299b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(int i, h hVar) {
        super(hVar);
        this.f3299b = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.e0.s, com.beloo.widget.chipslayoutmanager.p.e0.h
    public boolean a(a aVar) {
        return super.a(aVar) || aVar.s() >= this.f3299b;
    }
}
