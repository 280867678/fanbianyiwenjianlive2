package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class InvestRecordModel_MembersInjector implements MembersInjector<InvestRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public InvestRecordModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<InvestRecordModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new InvestRecordModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(InvestRecordModel investRecordModel) {
        HBaseModel_MembersInjector.injectMGson(investRecordModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(investRecordModel, (Application) this.mApplicationProvider.get());
        injectMGson(investRecordModel, (Gson) this.mGsonProvider.get());
        injectMApplication(investRecordModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(InvestRecordModel investRecordModel, Gson gson) {
        investRecordModel.mGson = gson;
    }

    public static void injectMApplication(InvestRecordModel investRecordModel, Application application) {
        investRecordModel.mApplication = application;
    }
}
