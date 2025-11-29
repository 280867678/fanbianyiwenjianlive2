package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HotTopListModel_Factory implements Factory<HotTopListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public HotTopListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public HotTopListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static HotTopListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel hotTopListModel = new HotTopListModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(hotTopListModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(hotTopListModel, (Application) provider3.get());
        return hotTopListModel;
    }

    public static HotTopListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new HotTopListModel_Factory(provider, provider2, provider3);
    }

    public static HotTopListModel newHotTopListModel(IRepositoryManager iRepositoryManager) {
        return new HotTopListModel(iRepositoryManager);
    }
}
