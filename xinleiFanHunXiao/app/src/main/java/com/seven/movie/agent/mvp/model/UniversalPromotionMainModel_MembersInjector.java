package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class UniversalPromotionMainModel_MembersInjector implements MembersInjector<UniversalPromotionMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UniversalPromotionMainModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UniversalPromotionMainModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UniversalPromotionMainModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UniversalPromotionMainModel universalPromotionMainModel) {
        HBaseModel_MembersInjector.injectMGson(universalPromotionMainModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(universalPromotionMainModel, this.mApplicationProvider.get());
    }
}
