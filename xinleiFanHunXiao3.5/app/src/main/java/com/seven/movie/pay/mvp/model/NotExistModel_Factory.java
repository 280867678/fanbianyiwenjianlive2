package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class NotExistModel_Factory implements Factory<NotExistModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public NotExistModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public NotExistModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static NotExistModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        NotExistModel notExistModel = new NotExistModel(provider.get());
        NotExistModel_MembersInjector.injectMGson(notExistModel, provider2.get());
        NotExistModel_MembersInjector.injectMApplication(notExistModel, provider3.get());
        return notExistModel;
    }

    public static NotExistModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new NotExistModel_Factory(provider, provider2, provider3);
    }

    public static NotExistModel newNotExistModel(IRepositoryManager iRepositoryManager) {
        return new NotExistModel(iRepositoryManager);
    }
}
