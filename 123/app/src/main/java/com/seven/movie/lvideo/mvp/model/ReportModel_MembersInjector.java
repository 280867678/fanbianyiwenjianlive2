package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class ReportModel_MembersInjector implements MembersInjector<ReportModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ReportModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ReportModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ReportModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ReportModel reportModel) {
        HBaseModel_MembersInjector.injectMGson(reportModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(reportModel, this.mApplicationProvider.get());
    }
}
