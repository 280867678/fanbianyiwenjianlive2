package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.SelectPicContract;
import com.seven.movie.lvideo.mvp.model.SelectPicModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.SelectPicModule_ProvideSelectPicModelFactory */
/* loaded from: classes14.dex */
public final class SelectPicModule_ProvideSelectPicModelFactory implements Factory<SelectPicContract.Model> {
    private final Provider<SelectPicModel> modelProvider;
    private final SelectPicModule module;

    public SelectPicModule_ProvideSelectPicModelFactory(SelectPicModule selectPicModule, Provider<SelectPicModel> provider) {
        this.module = selectPicModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SelectPicContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SelectPicContract.Model provideInstance(SelectPicModule selectPicModule, Provider<SelectPicModel> provider) {
        return proxyProvideSelectPicModel(selectPicModule, provider.get());
    }

    public static SelectPicModule_ProvideSelectPicModelFactory create(SelectPicModule selectPicModule, Provider<SelectPicModel> provider) {
        return new SelectPicModule_ProvideSelectPicModelFactory(selectPicModule, provider);
    }

    public static SelectPicContract.Model proxyProvideSelectPicModel(SelectPicModule selectPicModule, SelectPicModel selectPicModel) {
        return (SelectPicContract.Model) Preconditions.checkNotNull(selectPicModule.provideSelectPicModel(selectPicModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
