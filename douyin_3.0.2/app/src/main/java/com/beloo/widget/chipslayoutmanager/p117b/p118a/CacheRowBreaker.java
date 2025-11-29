package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.b */
/* loaded from: classes.dex */
class CacheRowBreaker extends RowBreakerDecorator {

    /* renamed from: a */
    private IViewCacheStorage f10275a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CacheRowBreaker(IViewCacheStorage aVar, ILayoutRowBreaker hVar) {
        super(hVar);
        this.f10275a = aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.RowBreakerDecorator, com.beloo.widget.chipslayoutmanager.p117b.p118a.ILayoutRowBreaker
    /* renamed from: a */
    public boolean mo28331a(AbstractLayouter aVar) {
        return super.mo28331a(aVar) || this.f10275a.mo28163a(aVar.m28368h());
    }
}
