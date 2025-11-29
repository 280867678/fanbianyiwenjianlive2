package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class UpInfoFragmentModel_Factory implements Factory<UpInfoFragmentModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UpInfoFragmentModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public UpInfoFragmentModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UpInfoFragmentModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel upInfoFragmentModel = new UpInfoFragmentModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(upInfoFragmentModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(upInfoFragmentModel, (Application) provider3.get());
        return upInfoFragmentModel;
    }

    public static UpInfoFragmentModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UpInfoFragmentModel_Factory(provider, provider2, provider3);
    }

    public static UpInfoFragmentModel newUpInfoFragmentModel(IRepositoryManager iRepositoryManager) {
        return new UpInfoFragmentModel(iRepositoryManager);
    }
}
