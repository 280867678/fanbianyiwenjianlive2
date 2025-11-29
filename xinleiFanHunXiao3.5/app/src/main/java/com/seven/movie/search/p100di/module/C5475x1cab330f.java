package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.search.di.module.SearchApplyLongMoiveModule_ProvideSearchApplyLongMoiveViewFactory */
/* loaded from: classes3.dex */
public final class C5475x1cab330f implements Factory<SearchApplyLongMoiveContract.View> {
    private final SearchApplyLongMoiveModule module;

    public C5475x1cab330f(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        this.module = searchApplyLongMoiveModule;
    }

    @Override // javax.inject.Provider
    public SearchApplyLongMoiveContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchApplyLongMoiveContract.View provideInstance(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return proxyProvideSearchApplyLongMoiveView(searchApplyLongMoiveModule);
    }

    public static C5475x1cab330f create(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return new C5475x1cab330f(searchApplyLongMoiveModule);
    }

    public static SearchApplyLongMoiveContract.View proxyProvideSearchApplyLongMoiveView(SearchApplyLongMoiveModule searchApplyLongMoiveModule) {
        return (SearchApplyLongMoiveContract.View) Preconditions.checkNotNull(searchApplyLongMoiveModule.provideSearchApplyLongMoiveView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
