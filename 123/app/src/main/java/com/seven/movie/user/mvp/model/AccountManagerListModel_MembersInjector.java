package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class AccountManagerListModel_MembersInjector implements MembersInjector<AccountManagerListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public AccountManagerListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<AccountManagerListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new AccountManagerListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(AccountManagerListModel accountManagerListModel) {
        HBaseModel_MembersInjector.injectMGson(accountManagerListModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(accountManagerListModel, this.mApplicationProvider.get());
        injectMGson(accountManagerListModel, this.mGsonProvider.get());
        injectMApplication(accountManagerListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(AccountManagerListModel accountManagerListModel, Gson gson) {
        accountManagerListModel.mGson = gson;
    }

    public static void injectMApplication(AccountManagerListModel accountManagerListModel, Application application) {
        accountManagerListModel.mApplication = application;
    }
}
