package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class MyPurchaseModel_MembersInjector implements MembersInjector<MyPurchaseModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyPurchaseModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyPurchaseModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyPurchaseModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyPurchaseModel myPurchaseModel) {
        HBaseModel_MembersInjector.injectMGson(myPurchaseModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(myPurchaseModel, this.mApplicationProvider.get());
    }
}
