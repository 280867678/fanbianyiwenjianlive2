package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class PromotionMakeMoneyModel_MembersInjector implements MembersInjector<PromotionMakeMoneyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PromotionMakeMoneyModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PromotionMakeMoneyModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PromotionMakeMoneyModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PromotionMakeMoneyModel promotionMakeMoneyModel) {
        injectMGson(promotionMakeMoneyModel, this.mGsonProvider.get());
        injectMApplication(promotionMakeMoneyModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PromotionMakeMoneyModel promotionMakeMoneyModel, Gson gson) {
        promotionMakeMoneyModel.mGson = gson;
    }

    public static void injectMApplication(PromotionMakeMoneyModel promotionMakeMoneyModel, Application application) {
        promotionMakeMoneyModel.mApplication = application;
    }
}
