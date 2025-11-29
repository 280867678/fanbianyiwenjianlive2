package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class SVideoSingleClassifyListModel_Factory implements Factory<SVideoSingleClassifyListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SVideoSingleClassifyListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SVideoSingleClassifyListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SVideoSingleClassifyListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SVideoSingleClassifyListModel sVideoSingleClassifyListModel = new SVideoSingleClassifyListModel(provider.get());
        SVideoSingleClassifyListModel_MembersInjector.injectMGson(sVideoSingleClassifyListModel, provider2.get());
        SVideoSingleClassifyListModel_MembersInjector.injectMApplication(sVideoSingleClassifyListModel, provider3.get());
        return sVideoSingleClassifyListModel;
    }

    public static SVideoSingleClassifyListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SVideoSingleClassifyListModel_Factory(provider, provider2, provider3);
    }

    public static SVideoSingleClassifyListModel newSVideoSingleClassifyListModel(IRepositoryManager iRepositoryManager) {
        return new SVideoSingleClassifyListModel(iRepositoryManager);
    }
}
