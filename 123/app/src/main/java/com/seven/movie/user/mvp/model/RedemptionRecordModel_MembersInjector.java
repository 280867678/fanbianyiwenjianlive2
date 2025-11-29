package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class RedemptionRecordModel_MembersInjector implements MembersInjector<RedemptionRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public RedemptionRecordModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<RedemptionRecordModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new RedemptionRecordModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(RedemptionRecordModel redemptionRecordModel) {
        HBaseModel_MembersInjector.injectMGson(redemptionRecordModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(redemptionRecordModel, this.mApplicationProvider.get());
    }
}
