package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MySearchPromotionModel_MembersInjector implements MembersInjector<MySearchPromotionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MySearchPromotionModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MySearchPromotionModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MySearchPromotionModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MySearchPromotionModel mySearchPromotionModel) {
        HBaseModel_MembersInjector.injectMGson(mySearchPromotionModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(mySearchPromotionModel, this.mApplicationProvider.get());
        injectMGson(mySearchPromotionModel, this.mGsonProvider.get());
        injectMApplication(mySearchPromotionModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MySearchPromotionModel mySearchPromotionModel, Gson gson) {
        mySearchPromotionModel.mGson = gson;
    }

    public static void injectMApplication(MySearchPromotionModel mySearchPromotionModel, Application application) {
        mySearchPromotionModel.mApplication = application;
    }
}
