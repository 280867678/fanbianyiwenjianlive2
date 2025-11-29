package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ForgetPasswordModel_Factory implements Factory<ForgetPasswordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ForgetPasswordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ForgetPasswordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ForgetPasswordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ForgetPasswordModel forgetPasswordModel = new ForgetPasswordModel(provider.get());
        ForgetPasswordModel_MembersInjector.injectMGson(forgetPasswordModel, provider2.get());
        ForgetPasswordModel_MembersInjector.injectMApplication(forgetPasswordModel, provider3.get());
        return forgetPasswordModel;
    }

    public static ForgetPasswordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ForgetPasswordModel_Factory(provider, provider2, provider3);
    }

    public static ForgetPasswordModel newForgetPasswordModel(IRepositoryManager iRepositoryManager) {
        return new ForgetPasswordModel(iRepositoryManager);
    }
}
