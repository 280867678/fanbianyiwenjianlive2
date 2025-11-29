package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SetIconModel_Factory implements Factory<SetIconModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SetIconModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SetIconModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SetIconModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SetIconModel setIconModel = new SetIconModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(setIconModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(setIconModel, provider3.get());
        return setIconModel;
    }

    public static SetIconModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SetIconModel_Factory(provider, provider2, provider3);
    }

    public static SetIconModel newSetIconModel(IRepositoryManager iRepositoryManager) {
        return new SetIconModel(iRepositoryManager);
    }
}
