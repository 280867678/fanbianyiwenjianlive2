package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PromotionsModel_MembersInjector implements MembersInjector<PromotionsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PromotionsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PromotionsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PromotionsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PromotionsModel promotionsModel) {
        HBaseModel_MembersInjector.injectMGson(promotionsModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(promotionsModel, this.mApplicationProvider.get());
        injectMGson(promotionsModel, this.mGsonProvider.get());
        injectMApplication(promotionsModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PromotionsModel promotionsModel, Gson gson) {
        promotionsModel.mGson = gson;
    }

    public static void injectMApplication(PromotionsModel promotionsModel, Application application) {
        promotionsModel.mApplication = application;
    }
}
