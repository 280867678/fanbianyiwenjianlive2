package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SVipBuyModel_Factory implements Factory<SVipBuyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SVipBuyModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SVipBuyModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SVipBuyModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SVipBuyModel sVipBuyModel = new SVipBuyModel((IRepositoryManager) provider.get());
        SVipBuyModel_MembersInjector.injectMGson(sVipBuyModel, (Gson) provider2.get());
        SVipBuyModel_MembersInjector.injectMApplication(sVipBuyModel, (Application) provider3.get());
        return sVipBuyModel;
    }

    public static SVipBuyModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SVipBuyModel_Factory(provider, provider2, provider3);
    }

    public static SVipBuyModel newSVipBuyModel(IRepositoryManager iRepositoryManager) {
        return new SVipBuyModel(iRepositoryManager);
    }
}
