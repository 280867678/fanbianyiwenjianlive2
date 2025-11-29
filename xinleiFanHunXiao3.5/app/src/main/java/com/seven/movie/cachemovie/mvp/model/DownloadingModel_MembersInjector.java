package com.seven.movie.cachemovie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class DownloadingModel_MembersInjector implements MembersInjector<DownloadingModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public DownloadingModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<DownloadingModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new DownloadingModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(DownloadingModel downloadingModel) {
        HBaseModel_MembersInjector.injectMGson(downloadingModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(downloadingModel, this.mApplicationProvider.get());
    }
}
