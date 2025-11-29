package com.beloo.widget.chipslayoutmanager.p124b.p125a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.a.d */
/* loaded from: classes.dex */
public class DecoratorBreakerFactory implements IBreakerFactory {

    /* renamed from: a */
    private IBreakerFactory f11806a;

    /* renamed from: b */
    private IViewCacheStorage f11807b;

    /* renamed from: c */
    private IRowBreaker f11808c;
    @Nullable

    /* renamed from: d */
    private Integer f11809d;

    public DecoratorBreakerFactory(@NonNull IViewCacheStorage aVar, @NonNull IRowBreaker iVar, @Nullable Integer num, @NonNull IBreakerFactory gVar) {
        this.f11807b = aVar;
        this.f11808c = iVar;
        this.f11809d = num;
        this.f11806a = gVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: a */
    public ILayoutRowBreaker mo32181a() {
        BackwardBreakerContract aVar = new BackwardBreakerContract(this.f11808c, new CacheRowBreaker(this.f11807b, this.f11806a.mo32181a()));
        Integer num = this.f11809d;
        return num != null ? new MaxViewsBreaker(num.intValue(), aVar) : aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory
    /* renamed from: b */
    public ILayoutRowBreaker mo32180b() {
        ForwardBreakerContract fVar = new ForwardBreakerContract(this.f11808c, this.f11806a.mo32180b());
        Integer num = this.f11809d;
        return num != null ? new MaxViewsBreaker(num.intValue(), fVar) : fVar;
    }
}
