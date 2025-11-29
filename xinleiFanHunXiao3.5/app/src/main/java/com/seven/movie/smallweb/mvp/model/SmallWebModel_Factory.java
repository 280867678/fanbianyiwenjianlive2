package com.seven.movie.smallweb.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class SmallWebModel_Factory implements Factory<SmallWebModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SmallWebModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SmallWebModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SmallWebModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SmallWebModel smallWebModel = new SmallWebModel(provider.get());
        SmallWebModel_MembersInjector.injectMGson(smallWebModel, provider2.get());
        SmallWebModel_MembersInjector.injectMApplication(smallWebModel, provider3.get());
        return smallWebModel;
    }

    public static SmallWebModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SmallWebModel_Factory(provider, provider2, provider3);
    }

    public static SmallWebModel newSmallWebModel(IRepositoryManager iRepositoryManager) {
        return new SmallWebModel(iRepositoryManager);
    }
}
