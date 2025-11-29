package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory */
/* loaded from: classes11.dex */
public final class MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory implements Factory<MyApplyMovieMainContract.View> {
    private final MyApplyMovieMainModule module;

    public MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory(MyApplyMovieMainModule myApplyMovieMainModule) {
        this.module = myApplyMovieMainModule;
    }

    @Override // javax.inject.Provider
    public MyApplyMovieMainContract.View get() {
        return provideInstance(this.module);
    }

    public static MyApplyMovieMainContract.View provideInstance(MyApplyMovieMainModule myApplyMovieMainModule) {
        return proxyProvideMyApplyMovieMainView(myApplyMovieMainModule);
    }

    public static MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory create(MyApplyMovieMainModule myApplyMovieMainModule) {
        return new MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory(myApplyMovieMainModule);
    }

    public static MyApplyMovieMainContract.View proxyProvideMyApplyMovieMainView(MyApplyMovieMainModule myApplyMovieMainModule) {
        return (MyApplyMovieMainContract.View) Preconditions.checkNotNull(myApplyMovieMainModule.provideMyApplyMovieMainView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
