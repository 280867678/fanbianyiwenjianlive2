package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class PromotionIncomeModel_MembersInjector implements MembersInjector<PromotionIncomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PromotionIncomeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PromotionIncomeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PromotionIncomeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PromotionIncomeModel promotionIncomeModel) {
        injectMGson(promotionIncomeModel, this.mGsonProvider.get());
        injectMApplication(promotionIncomeModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PromotionIncomeModel promotionIncomeModel, Gson gson) {
        promotionIncomeModel.mGson = gson;
    }

    public static void injectMApplication(PromotionIncomeModel promotionIncomeModel, Application application) {
        promotionIncomeModel.mApplication = application;
    }
}
