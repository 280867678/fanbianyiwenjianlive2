package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoClassifyListModel_Factory implements Factory<SVideoClassifyListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SVideoClassifyListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SVideoClassifyListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SVideoClassifyListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SVideoClassifyListModel sVideoClassifyListModel = new SVideoClassifyListModel(provider.get());
        SVideoClassifyListModel_MembersInjector.injectMGson(sVideoClassifyListModel, provider2.get());
        SVideoClassifyListModel_MembersInjector.injectMApplication(sVideoClassifyListModel, provider3.get());
        return sVideoClassifyListModel;
    }

    public static SVideoClassifyListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SVideoClassifyListModel_Factory(provider, provider2, provider3);
    }

    public static SVideoClassifyListModel newSVideoClassifyListModel(IRepositoryManager iRepositoryManager) {
        return new SVideoClassifyListModel(iRepositoryManager);
    }
}
