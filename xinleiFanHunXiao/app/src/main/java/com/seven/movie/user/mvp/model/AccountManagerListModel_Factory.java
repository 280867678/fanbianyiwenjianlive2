package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class AccountManagerListModel_Factory implements Factory<AccountManagerListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AccountManagerListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AccountManagerListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AccountManagerListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        AccountManagerListModel accountManagerListModel = new AccountManagerListModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(accountManagerListModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(accountManagerListModel, provider3.get());
        AccountManagerListModel_MembersInjector.injectMGson(accountManagerListModel, provider2.get());
        AccountManagerListModel_MembersInjector.injectMApplication(accountManagerListModel, provider3.get());
        return accountManagerListModel;
    }

    public static AccountManagerListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AccountManagerListModel_Factory(provider, provider2, provider3);
    }

    public static AccountManagerListModel newAccountManagerListModel(IRepositoryManager iRepositoryManager) {
        return new AccountManagerListModel(iRepositoryManager);
    }
}
