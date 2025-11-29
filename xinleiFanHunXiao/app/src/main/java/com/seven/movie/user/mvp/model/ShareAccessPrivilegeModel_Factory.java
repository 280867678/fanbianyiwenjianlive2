package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ShareAccessPrivilegeModel_Factory implements Factory<ShareAccessPrivilegeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ShareAccessPrivilegeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ShareAccessPrivilegeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ShareAccessPrivilegeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ShareAccessPrivilegeModel shareAccessPrivilegeModel = new ShareAccessPrivilegeModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(shareAccessPrivilegeModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(shareAccessPrivilegeModel, provider3.get());
        return shareAccessPrivilegeModel;
    }

    public static ShareAccessPrivilegeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ShareAccessPrivilegeModel_Factory(provider, provider2, provider3);
    }

    public static ShareAccessPrivilegeModel newShareAccessPrivilegeModel(IRepositoryManager iRepositoryManager) {
        return new ShareAccessPrivilegeModel(iRepositoryManager);
    }
}
