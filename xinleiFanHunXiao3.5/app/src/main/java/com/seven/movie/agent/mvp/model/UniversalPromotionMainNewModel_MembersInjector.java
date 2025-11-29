package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class UniversalPromotionMainNewModel_MembersInjector implements MembersInjector<UniversalPromotionMainNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UniversalPromotionMainNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UniversalPromotionMainNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UniversalPromotionMainNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UniversalPromotionMainNewModel universalPromotionMainNewModel) {
        HBaseModel_MembersInjector.injectMGson(universalPromotionMainNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(universalPromotionMainNewModel, this.mApplicationProvider.get());
    }
}
