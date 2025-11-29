package com.seven.movie.cachemovie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class DownloadedModel_MembersInjector implements MembersInjector<DownloadedModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public DownloadedModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<DownloadedModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new DownloadedModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(DownloadedModel downloadedModel) {
        HBaseModel_MembersInjector.injectMGson(downloadedModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(downloadedModel, this.mApplicationProvider.get());
    }
}
