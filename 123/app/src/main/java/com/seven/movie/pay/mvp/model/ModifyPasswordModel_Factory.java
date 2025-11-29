package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class ModifyPasswordModel_Factory implements Factory<ModifyPasswordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ModifyPasswordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ModifyPasswordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ModifyPasswordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ModifyPasswordModel modifyPasswordModel = new ModifyPasswordModel(provider.get());
        ModifyPasswordModel_MembersInjector.injectMGson(modifyPasswordModel, provider2.get());
        ModifyPasswordModel_MembersInjector.injectMApplication(modifyPasswordModel, provider3.get());
        return modifyPasswordModel;
    }

    public static ModifyPasswordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ModifyPasswordModel_Factory(provider, provider2, provider3);
    }

    public static ModifyPasswordModel newModifyPasswordModel(IRepositoryManager iRepositoryManager) {
        return new ModifyPasswordModel(iRepositoryManager);
    }
}
