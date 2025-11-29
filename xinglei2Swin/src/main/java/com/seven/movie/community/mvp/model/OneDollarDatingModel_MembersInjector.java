package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class OneDollarDatingModel_MembersInjector implements MembersInjector<OneDollarDatingModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public OneDollarDatingModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<OneDollarDatingModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new OneDollarDatingModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(OneDollarDatingModel oneDollarDatingModel) {
        HBaseModel_MembersInjector.injectMGson(oneDollarDatingModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(oneDollarDatingModel, (Application) this.mApplicationProvider.get());
        injectMGson(oneDollarDatingModel, (Gson) this.mGsonProvider.get());
        injectMApplication(oneDollarDatingModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(OneDollarDatingModel oneDollarDatingModel, Gson gson) {
        oneDollarDatingModel.mGson = gson;
    }

    public static void injectMApplication(OneDollarDatingModel oneDollarDatingModel, Application application) {
        oneDollarDatingModel.mApplication = application;
    }
}
