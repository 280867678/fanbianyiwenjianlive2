package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MyCustomerServiceModel_MembersInjector implements MembersInjector<MyCustomerServiceModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyCustomerServiceModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyCustomerServiceModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyCustomerServiceModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyCustomerServiceModel myCustomerServiceModel) {
        injectMGson(myCustomerServiceModel, this.mGsonProvider.get());
        injectMApplication(myCustomerServiceModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MyCustomerServiceModel myCustomerServiceModel, Gson gson) {
        myCustomerServiceModel.mGson = gson;
    }

    public static void injectMApplication(MyCustomerServiceModel myCustomerServiceModel, Application application) {
        myCustomerServiceModel.mApplication = application;
    }
}
