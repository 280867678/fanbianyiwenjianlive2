package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MyHistoryModel_Factory implements Factory<MyHistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyHistoryModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MyHistoryModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyHistoryModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MyHistoryModel myHistoryModel = new MyHistoryModel(provider.get());
        MyHistoryModel_MembersInjector.injectMGson(myHistoryModel, provider2.get());
        MyHistoryModel_MembersInjector.injectMApplication(myHistoryModel, provider3.get());
        return myHistoryModel;
    }

    public static MyHistoryModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyHistoryModel_Factory(provider, provider2, provider3);
    }

    public static MyHistoryModel newMyHistoryModel(IRepositoryManager iRepositoryManager) {
        return new MyHistoryModel(iRepositoryManager);
    }
}
