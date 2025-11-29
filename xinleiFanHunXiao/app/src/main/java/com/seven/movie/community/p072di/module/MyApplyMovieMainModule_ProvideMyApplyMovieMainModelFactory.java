package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract;
import com.seven.movie.community.mvp.model.MyApplyMovieMainModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory */
/* loaded from: classes11.dex */
public final class MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory implements Factory<MyApplyMovieMainContract.Model> {
    private final Provider<MyApplyMovieMainModel> modelProvider;
    private final MyApplyMovieMainModule module;

    public MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory(MyApplyMovieMainModule myApplyMovieMainModule, Provider<MyApplyMovieMainModel> provider) {
        this.module = myApplyMovieMainModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MyApplyMovieMainContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MyApplyMovieMainContract.Model provideInstance(MyApplyMovieMainModule myApplyMovieMainModule, Provider<MyApplyMovieMainModel> provider) {
        return proxyProvideMyApplyMovieMainModel(myApplyMovieMainModule, provider.get());
    }

    public static MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory create(MyApplyMovieMainModule myApplyMovieMainModule, Provider<MyApplyMovieMainModel> provider) {
        return new MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory(myApplyMovieMainModule, provider);
    }

    public static MyApplyMovieMainContract.Model proxyProvideMyApplyMovieMainModel(MyApplyMovieMainModule myApplyMovieMainModule, MyApplyMovieMainModel myApplyMovieMainModel) {
        return (MyApplyMovieMainContract.Model) Preconditions.checkNotNull(myApplyMovieMainModule.provideMyApplyMovieMainModel(myApplyMovieMainModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
