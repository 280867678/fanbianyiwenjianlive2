package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MyInvestModel_MembersInjector implements MembersInjector<MyInvestModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyInvestModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyInvestModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyInvestModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyInvestModel myInvestModel) {
        HBaseModel_MembersInjector.injectMGson(myInvestModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(myInvestModel, (Application) this.mApplicationProvider.get());
        injectMGson(myInvestModel, (Gson) this.mGsonProvider.get());
        injectMApplication(myInvestModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(MyInvestModel myInvestModel, Gson gson) {
        myInvestModel.mGson = gson;
    }

    public static void injectMApplication(MyInvestModel myInvestModel, Application application) {
        myInvestModel.mApplication = application;
    }
}
