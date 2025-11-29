package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class OneDollarDatingModel_Factory implements Factory<OneDollarDatingModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public OneDollarDatingModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public OneDollarDatingModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static OneDollarDatingModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        OneDollarDatingModel oneDollarDatingModel = new OneDollarDatingModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(oneDollarDatingModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(oneDollarDatingModel, provider3.get());
        OneDollarDatingModel_MembersInjector.injectMGson(oneDollarDatingModel, provider2.get());
        OneDollarDatingModel_MembersInjector.injectMApplication(oneDollarDatingModel, provider3.get());
        return oneDollarDatingModel;
    }

    public static OneDollarDatingModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new OneDollarDatingModel_Factory(provider, provider2, provider3);
    }

    public static OneDollarDatingModel newOneDollarDatingModel(IRepositoryManager iRepositoryManager) {
        return new OneDollarDatingModel(iRepositoryManager);
    }
}
