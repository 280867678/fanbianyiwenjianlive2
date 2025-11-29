package com.seven.movie.p076di.module;

import com.seven.movie.mvp.contract.MainContract;
import com.seven.movie.mvp.model.MainModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.di.module.MainModule_ProvideMainModelFactory */
/* loaded from: classes11.dex */
public final class MainModule_ProvideMainModelFactory implements Factory<MainContract.Model> {
    private final Provider<MainModel> modelProvider;
    private final MainModule module;

    public MainModule_ProvideMainModelFactory(MainModule mainModule, Provider<MainModel> provider) {
        this.module = mainModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MainContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MainContract.Model provideInstance(MainModule mainModule, Provider<MainModel> provider) {
        return proxyProvideMainModel(mainModule, provider.get());
    }

    public static MainModule_ProvideMainModelFactory create(MainModule mainModule, Provider<MainModel> provider) {
        return new MainModule_ProvideMainModelFactory(mainModule, provider);
    }

    public static MainContract.Model proxyProvideMainModel(MainModule mainModule, MainModel mainModel) {
        return (MainContract.Model) Preconditions.checkNotNull(mainModule.provideMainModel(mainModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
