package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ModifyPayPasswordModel_Factory implements Factory<ModifyPayPasswordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ModifyPayPasswordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ModifyPayPasswordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ModifyPayPasswordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel modifyPayPasswordModel = new ModifyPayPasswordModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(modifyPayPasswordModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(modifyPayPasswordModel, (Application) provider3.get());
        return modifyPayPasswordModel;
    }

    public static ModifyPayPasswordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ModifyPayPasswordModel_Factory(provider, provider2, provider3);
    }

    public static ModifyPayPasswordModel newModifyPayPasswordModel(IRepositoryManager iRepositoryManager) {
        return new ModifyPayPasswordModel(iRepositoryManager);
    }
}
