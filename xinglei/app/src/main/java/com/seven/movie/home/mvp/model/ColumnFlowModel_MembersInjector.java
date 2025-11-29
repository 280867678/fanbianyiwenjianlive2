package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class ColumnFlowModel_MembersInjector implements MembersInjector<ColumnFlowModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ColumnFlowModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ColumnFlowModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ColumnFlowModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ColumnFlowModel columnFlowModel) {
        HBaseModel_MembersInjector.injectMGson(columnFlowModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(columnFlowModel, this.mApplicationProvider.get());
    }
}
