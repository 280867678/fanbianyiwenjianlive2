package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class LoginConfirmModel_Factory implements Factory<LoginConfirmModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LoginConfirmModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public LoginConfirmModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LoginConfirmModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        LoginConfirmModel loginConfirmModel = new LoginConfirmModel(provider.get());
        LoginConfirmModel_MembersInjector.injectMGson(loginConfirmModel, provider2.get());
        LoginConfirmModel_MembersInjector.injectMApplication(loginConfirmModel, provider3.get());
        return loginConfirmModel;
    }

    public static LoginConfirmModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LoginConfirmModel_Factory(provider, provider2, provider3);
    }

    public static LoginConfirmModel newLoginConfirmModel(IRepositoryManager iRepositoryManager) {
        return new LoginConfirmModel(iRepositoryManager);
    }
}
