package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class HistoryModel_MembersInjector implements MembersInjector<HistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HistoryModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HistoryModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HistoryModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HistoryModel historyModel) {
        HBaseModel_MembersInjector.injectMGson(historyModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(historyModel, this.mApplicationProvider.get());
    }
}
