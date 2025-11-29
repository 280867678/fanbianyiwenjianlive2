package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class PrivilegeIntroModel_Factory implements Factory<PrivilegeIntroModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PrivilegeIntroModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PrivilegeIntroModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PrivilegeIntroModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PrivilegeIntroModel privilegeIntroModel = new PrivilegeIntroModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(privilegeIntroModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(privilegeIntroModel, provider3.get());
        return privilegeIntroModel;
    }

    public static PrivilegeIntroModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PrivilegeIntroModel_Factory(provider, provider2, provider3);
    }

    public static PrivilegeIntroModel newPrivilegeIntroModel(IRepositoryManager iRepositoryManager) {
        return new PrivilegeIntroModel(iRepositoryManager);
    }
}
