package com.beloo.widget.chipslayoutmanager.p.e0;

import com.beloo.widget.chipslayoutmanager.cache.a;

/* compiled from: CacheRowBreaker.java */
/* loaded from: classes.dex */
class b extends s {

    /* renamed from: b  reason: collision with root package name */
    private a f3293b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, h hVar) {
        super(hVar);
        this.f3293b = aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p.e0.s, com.beloo.widget.chipslayoutmanager.p.e0.h
    public boolean a(com.beloo.widget.chipslayoutmanager.p.a aVar) {
        return super.a(aVar) || this.f3293b.a(aVar.y());
    }
}
