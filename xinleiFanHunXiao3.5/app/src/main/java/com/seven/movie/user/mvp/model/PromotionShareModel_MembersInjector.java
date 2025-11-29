package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class PromotionShareModel_MembersInjector implements MembersInjector<PromotionShareModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PromotionShareModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PromotionShareModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PromotionShareModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PromotionShareModel promotionShareModel) {
        HBaseModel_MembersInjector.injectMGson(promotionShareModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(promotionShareModel, this.mApplicationProvider.get());
        injectMGson(promotionShareModel, this.mGsonProvider.get());
        injectMApplication(promotionShareModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PromotionShareModel promotionShareModel, Gson gson) {
        promotionShareModel.mGson = gson;
    }

    public static void injectMApplication(PromotionShareModel promotionShareModel, Application application) {
        promotionShareModel.mApplication = application;
    }
}
