package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ModifyNickNameModel_Factory implements Factory<ModifyNickNameModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ModifyNickNameModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ModifyNickNameModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ModifyNickNameModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ModifyNickNameModel modifyNickNameModel = new ModifyNickNameModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(modifyNickNameModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(modifyNickNameModel, provider3.get());
        return modifyNickNameModel;
    }

    public static ModifyNickNameModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ModifyNickNameModel_Factory(provider, provider2, provider3);
    }

    public static ModifyNickNameModel newModifyNickNameModel(IRepositoryManager iRepositoryManager) {
        return new ModifyNickNameModel(iRepositoryManager);
    }
}
