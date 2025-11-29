package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class MyCashModel_Factory implements Factory<MyCashModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyCashModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MyCashModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyCashModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MyCashModel myCashModel = new MyCashModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(myCashModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(myCashModel, provider3.get());
        return myCashModel;
    }

    public static MyCashModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyCashModel_Factory(provider, provider2, provider3);
    }

    public static MyCashModel newMyCashModel(IRepositoryManager iRepositoryManager) {
        return new MyCashModel(iRepositoryManager);
    }
}
