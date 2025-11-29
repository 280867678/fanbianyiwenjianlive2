package com.seven.movie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ComponentModel_Factory implements Factory<ComponentModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ComponentModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ComponentModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ComponentModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ComponentModel componentModel = new ComponentModel((IRepositoryManager) provider.get());
        ComponentModel_MembersInjector.injectMGson(componentModel, (Gson) provider2.get());
        ComponentModel_MembersInjector.injectMApplication(componentModel, (Application) provider3.get());
        return componentModel;
    }

    public static ComponentModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ComponentModel_Factory(provider, provider2, provider3);
    }

    public static ComponentModel newComponentModel(IRepositoryManager iRepositoryManager) {
        return new ComponentModel(iRepositoryManager);
    }
}
