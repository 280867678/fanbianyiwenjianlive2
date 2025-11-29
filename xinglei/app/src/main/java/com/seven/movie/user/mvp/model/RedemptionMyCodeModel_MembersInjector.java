package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class RedemptionMyCodeModel_MembersInjector implements MembersInjector<RedemptionMyCodeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public RedemptionMyCodeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<RedemptionMyCodeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new RedemptionMyCodeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(RedemptionMyCodeModel redemptionMyCodeModel) {
        HBaseModel_MembersInjector.injectMGson(redemptionMyCodeModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(redemptionMyCodeModel, this.mApplicationProvider.get());
    }
}
