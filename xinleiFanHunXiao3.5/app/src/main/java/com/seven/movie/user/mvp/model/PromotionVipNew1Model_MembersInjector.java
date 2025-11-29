package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class PromotionVipNew1Model_MembersInjector implements MembersInjector<PromotionVipNew1Model> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PromotionVipNew1Model_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PromotionVipNew1Model> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PromotionVipNew1Model_MembersInjector(provider, provider2);
    }

    public void injectMembers(PromotionVipNew1Model promotionVipNew1Model) {
        injectMGson(promotionVipNew1Model, this.mGsonProvider.get());
        injectMApplication(promotionVipNew1Model, this.mApplicationProvider.get());
    }

    public static void injectMGson(PromotionVipNew1Model promotionVipNew1Model, Gson gson) {
        promotionVipNew1Model.mGson = gson;
    }

    public static void injectMApplication(PromotionVipNew1Model promotionVipNew1Model, Application application) {
        promotionVipNew1Model.mApplication = application;
    }
}
