package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVideoDetaiModel_Factory implements Factory<LVideoDetaiModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVideoDetaiModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVideoDetaiModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVideoDetaiModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVideoDetaiModel = new LVideoDetaiModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVideoDetaiModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoDetaiModel, (Application) provider3.get());
        return lVideoDetaiModel;
    }

    public static LVideoDetaiModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVideoDetaiModel_Factory(provider, provider2, provider3);
    }

    public static LVideoDetaiModel newLVideoDetaiModel(IRepositoryManager iRepositoryManager) {
        return new LVideoDetaiModel(iRepositoryManager);
    }
}
