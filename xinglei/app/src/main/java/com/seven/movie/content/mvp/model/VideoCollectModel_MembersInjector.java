package com.seven.movie.content.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class VideoCollectModel_MembersInjector implements MembersInjector<VideoCollectModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VideoCollectModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VideoCollectModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VideoCollectModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VideoCollectModel videoCollectModel) {
        HBaseModel_MembersInjector.injectMGson(videoCollectModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(videoCollectModel, this.mApplicationProvider.get());
    }
}
