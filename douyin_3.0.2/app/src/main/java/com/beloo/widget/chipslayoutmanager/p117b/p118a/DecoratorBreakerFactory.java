package com.beloo.widget.chipslayoutmanager.p117b.p118a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.d */
/* loaded from: classes.dex */
public class DecoratorBreakerFactory implements IBreakerFactory {

    /* renamed from: a */
    private IBreakerFactory f10276a;

    /* renamed from: b */
    private IViewCacheStorage f10277b;

    /* renamed from: c */
    private IRowBreaker f10278c;
    @Nullable

    /* renamed from: d */
    private Integer f10279d;

    public DecoratorBreakerFactory(@NonNull IViewCacheStorage aVar, @NonNull IRowBreaker iVar, @Nullable Integer num, @NonNull IBreakerFactory gVar) {
        this.f10277b = aVar;
        this.f10278c = iVar;
        this.f10279d = num;
        this.f10276a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.IBreakerFactory
    /* renamed from: a */
    public ILayoutRowBreaker mo28333a() {
        BackwardBreakerContract aVar = new BackwardBreakerContract(this.f10278c, new CacheRowBreaker(this.f10277b, this.f10276a.mo28333a()));
        Integer num = this.f10279d;
        return num != null ? new MaxViewsBreaker(num.intValue(), aVar) : aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.p118a.IBreakerFactory
    /* renamed from: b */
    public ILayoutRowBreaker mo28332b() {
        ForwardBreakerContract fVar = new ForwardBreakerContract(this.f10278c, this.f10276a.mo28332b());
        Integer num = this.f10279d;
        return num != null ? new MaxViewsBreaker(num.intValue(), fVar) : fVar;
    }
}
