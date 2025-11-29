package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class LoufengPayModel_Factory implements Factory<LoufengPayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LoufengPayModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LoufengPayModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LoufengPayModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LoufengPayModel loufengPayModel = new LoufengPayModel(provider.get());
        LoufengPayModel_MembersInjector.injectMGson(loufengPayModel, provider2.get());
        LoufengPayModel_MembersInjector.injectMApplication(loufengPayModel, provider3.get());
        return loufengPayModel;
    }

    public static LoufengPayModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LoufengPayModel_Factory(provider, provider2, provider3);
    }

    public static LoufengPayModel newLoufengPayModel(IRepositoryManager iRepositoryManager) {
        return new LoufengPayModel(iRepositoryManager);
    }
}
