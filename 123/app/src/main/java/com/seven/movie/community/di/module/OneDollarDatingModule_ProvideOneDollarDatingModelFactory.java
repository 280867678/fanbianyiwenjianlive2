package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.OneDollarDatingContract;
import com.seven.movie.community.mvp.model.OneDollarDatingModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class OneDollarDatingModule_ProvideOneDollarDatingModelFactory implements Factory<OneDollarDatingContract.Model> {
    private final Provider<OneDollarDatingModel> modelProvider;
    private final OneDollarDatingModule module;

    public OneDollarDatingModule_ProvideOneDollarDatingModelFactory(OneDollarDatingModule oneDollarDatingModule, Provider<OneDollarDatingModel> provider) {
        this.module = oneDollarDatingModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public OneDollarDatingContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static OneDollarDatingContract.Model provideInstance(OneDollarDatingModule oneDollarDatingModule, Provider<OneDollarDatingModel> provider) {
        return proxyProvideOneDollarDatingModel(oneDollarDatingModule, provider.get());
    }

    public static OneDollarDatingModule_ProvideOneDollarDatingModelFactory create(OneDollarDatingModule oneDollarDatingModule, Provider<OneDollarDatingModel> provider) {
        return new OneDollarDatingModule_ProvideOneDollarDatingModelFactory(oneDollarDatingModule, provider);
    }

    public static OneDollarDatingContract.Model proxyProvideOneDollarDatingModel(OneDollarDatingModule oneDollarDatingModule, OneDollarDatingModel oneDollarDatingModel) {
        return (OneDollarDatingContract.Model) Preconditions.checkNotNull(oneDollarDatingModule.provideOneDollarDatingModel(oneDollarDatingModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
