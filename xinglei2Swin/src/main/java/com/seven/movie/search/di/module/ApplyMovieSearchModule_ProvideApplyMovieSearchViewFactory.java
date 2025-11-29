package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory implements Factory<View> {
    private final ApplyMovieSearchModule module;

    public ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory(ApplyMovieSearchModule applyMovieSearchModule) {
        this.module = applyMovieSearchModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(ApplyMovieSearchModule applyMovieSearchModule) {
        return proxyProvideApplyMovieSearchView(applyMovieSearchModule);
    }

    public static ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory create(ApplyMovieSearchModule applyMovieSearchModule) {
        return new ApplyMovieSearchModule_ProvideApplyMovieSearchViewFactory(applyMovieSearchModule);
    }

    public static View proxyProvideApplyMovieSearchView(ApplyMovieSearchModule applyMovieSearchModule) {
        return (View) Preconditions.checkNotNull(applyMovieSearchModule.provideApplyMovieSearchView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
