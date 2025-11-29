package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class AccountManagerModel_Factory implements Factory<AccountManagerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AccountManagerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AccountManagerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AccountManagerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        AccountManagerModel accountManagerModel = new AccountManagerModel(provider.get());
        AccountManagerModel_MembersInjector.injectMGson(accountManagerModel, provider2.get());
        AccountManagerModel_MembersInjector.injectMApplication(accountManagerModel, provider3.get());
        return accountManagerModel;
    }

    public static AccountManagerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AccountManagerModel_Factory(provider, provider2, provider3);
    }

    public static AccountManagerModel newAccountManagerModel(IRepositoryManager iRepositoryManager) {
        return new AccountManagerModel(iRepositoryManager);
    }
}
