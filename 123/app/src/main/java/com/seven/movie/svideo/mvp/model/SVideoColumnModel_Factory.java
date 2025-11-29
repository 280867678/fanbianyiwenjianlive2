package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoColumnModel_Factory implements Factory<SVideoColumnModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SVideoColumnModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SVideoColumnModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SVideoColumnModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SVideoColumnModel sVideoColumnModel = new SVideoColumnModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(sVideoColumnModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(sVideoColumnModel, provider3.get());
        return sVideoColumnModel;
    }

    public static SVideoColumnModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SVideoColumnModel_Factory(provider, provider2, provider3);
    }

    public static SVideoColumnModel newSVideoColumnModel(IRepositoryManager iRepositoryManager) {
        return new SVideoColumnModel(iRepositoryManager);
    }
}
