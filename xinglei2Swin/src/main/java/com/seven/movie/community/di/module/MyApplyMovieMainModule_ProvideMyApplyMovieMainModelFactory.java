package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$Model;
import com.seven.movie.community.mvp.model.MyApplyMovieMainModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory implements Factory<MyApplyMovieMainContract$Model> {
    private final Provider<MyApplyMovieMainModel> modelProvider;
    private final MyApplyMovieMainModule module;

    public MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory(MyApplyMovieMainModule myApplyMovieMainModule, Provider<MyApplyMovieMainModel> provider) {
        this.module = myApplyMovieMainModule;
        this.modelProvider = provider;
    }

    public MyApplyMovieMainContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MyApplyMovieMainContract$Model provideInstance(MyApplyMovieMainModule myApplyMovieMainModule, Provider<MyApplyMovieMainModel> provider) {
        return proxyProvideMyApplyMovieMainModel(myApplyMovieMainModule, (MyApplyMovieMainModel) provider.get());
    }

    public static MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory create(MyApplyMovieMainModule myApplyMovieMainModule, Provider<MyApplyMovieMainModel> provider) {
        return new MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory(myApplyMovieMainModule, provider);
    }

    public static MyApplyMovieMainContract$Model proxyProvideMyApplyMovieMainModel(MyApplyMovieMainModule myApplyMovieMainModule, MyApplyMovieMainModel myApplyMovieMainModel) {
        return (MyApplyMovieMainContract$Model) Preconditions.checkNotNull(myApplyMovieMainModule.provideMyApplyMovieMainModel(myApplyMovieMainModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
