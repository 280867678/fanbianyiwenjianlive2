package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class QuotaConversionModel_MembersInjector implements MembersInjector<QuotaConversionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public QuotaConversionModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<QuotaConversionModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new QuotaConversionModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(QuotaConversionModel quotaConversionModel) {
        HBaseModel_MembersInjector.injectMGson(quotaConversionModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(quotaConversionModel, this.mApplicationProvider.get());
    }
}
