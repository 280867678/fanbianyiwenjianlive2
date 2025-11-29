package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class BindFlashUsdtModel_Factory implements Factory<BindFlashUsdtModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public BindFlashUsdtModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public BindFlashUsdtModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static BindFlashUsdtModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        BindFlashUsdtModel bindFlashUsdtModel = new BindFlashUsdtModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(bindFlashUsdtModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(bindFlashUsdtModel, provider3.get());
        BindFlashUsdtModel_MembersInjector.injectMGson(bindFlashUsdtModel, provider2.get());
        BindFlashUsdtModel_MembersInjector.injectMApplication(bindFlashUsdtModel, provider3.get());
        return bindFlashUsdtModel;
    }

    public static BindFlashUsdtModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new BindFlashUsdtModel_Factory(provider, provider2, provider3);
    }

    public static BindFlashUsdtModel newBindFlashUsdtModel(IRepositoryManager iRepositoryManager) {
        return new BindFlashUsdtModel(iRepositoryManager);
    }
}
