package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.b */
/* loaded from: classes.dex */
class CacheRowBreaker extends RowBreakerDecorator {

    /* renamed from: a */
    private IViewCacheStorage f11805a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CacheRowBreaker(IViewCacheStorage aVar, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f11805a = aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p124b.p125a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo32179a(AbstractLayouter aVar) {
        return super.mo32179a(aVar) || this.f11805a.mo32012a(aVar.m32216h());
    }
}
