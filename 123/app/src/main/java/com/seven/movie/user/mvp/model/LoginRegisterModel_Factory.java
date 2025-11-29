package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class LoginRegisterModel_Factory implements Factory<LoginRegisterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LoginRegisterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LoginRegisterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LoginRegisterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LoginRegisterModel loginRegisterModel = new LoginRegisterModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(loginRegisterModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(loginRegisterModel, provider3.get());
        return loginRegisterModel;
    }

    public static LoginRegisterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LoginRegisterModel_Factory(provider, provider2, provider3);
    }

    public static LoginRegisterModel newLoginRegisterModel(IRepositoryManager iRepositoryManager) {
        return new LoginRegisterModel(iRepositoryManager);
    }
}
