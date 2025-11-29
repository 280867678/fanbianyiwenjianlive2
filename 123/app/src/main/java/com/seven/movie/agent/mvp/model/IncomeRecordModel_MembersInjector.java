package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class IncomeRecordModel_MembersInjector implements MembersInjector<IncomeRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public IncomeRecordModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<IncomeRecordModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new IncomeRecordModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(IncomeRecordModel incomeRecordModel) {
        injectMGson(incomeRecordModel, this.mGsonProvider.get());
        injectMApplication(incomeRecordModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(IncomeRecordModel incomeRecordModel, Gson gson) {
        incomeRecordModel.mGson = gson;
    }

    public static void injectMApplication(IncomeRecordModel incomeRecordModel, Application application) {
        incomeRecordModel.mApplication = application;
    }
}
