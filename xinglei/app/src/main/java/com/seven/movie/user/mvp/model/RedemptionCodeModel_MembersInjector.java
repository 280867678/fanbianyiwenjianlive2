package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class RedemptionCodeModel_MembersInjector implements MembersInjector<RedemptionCodeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public RedemptionCodeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<RedemptionCodeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new RedemptionCodeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(RedemptionCodeModel redemptionCodeModel) {
        injectMGson(redemptionCodeModel, this.mGsonProvider.get());
        injectMApplication(redemptionCodeModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(RedemptionCodeModel redemptionCodeModel, Gson gson) {
        redemptionCodeModel.mGson = gson;
    }

    public static void injectMApplication(RedemptionCodeModel redemptionCodeModel, Application application) {
        redemptionCodeModel.mApplication = application;
    }
}
