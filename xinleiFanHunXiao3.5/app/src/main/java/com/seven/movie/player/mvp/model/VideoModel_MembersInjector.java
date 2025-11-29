package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class VideoModel_MembersInjector implements MembersInjector<VideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VideoModel videoModel) {
        HBaseModel_MembersInjector.injectMGson(videoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(videoModel, this.mApplicationProvider.get());
    }
}
