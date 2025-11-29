package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.search.di.module.ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory */
/* loaded from: classes3.dex */
public final class ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory implements Factory<ApplyMovieSearchContract.View> {
    private final ApplyMovieSearchModule module;

    public ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory(ApplyMovieSearchModule applyMovieSearchModule) {
        this.module = applyMovieSearchModule;
    }

    @Override // javax.inject.Provider
    public ApplyMovieSearchContract.View get() {
        return provideInstance(this.module);
    }

    public static ApplyMovieSearchContract.View provideInstance(ApplyMovieSearchModule applyMovieSearchModule) {
        return proxyProvideApplyMovieSearchView(applyMovieSearchModule);
    }

    public static ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory create(ApplyMovieSearchModule applyMovieSearchModule) {
        return new ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory(applyMovieSearchModule);
    }

    public static ApplyMovieSearchContract.View proxyProvideApplyMovieSearchView(ApplyMovieSearchModule applyMovieSearchModule) {
        return (ApplyMovieSearchContract.View) Preconditions.checkNotNull(applyMovieSearchModule.provideApplyMovieSearchView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
