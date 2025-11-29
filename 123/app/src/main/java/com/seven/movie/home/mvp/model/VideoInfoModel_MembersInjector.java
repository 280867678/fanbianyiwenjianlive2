package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class VideoInfoModel_MembersInjector implements MembersInjector<VideoInfoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VideoInfoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VideoInfoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VideoInfoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VideoInfoModel videoInfoModel) {
        HBaseModel_MembersInjector.injectMGson(videoInfoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(videoInfoModel, this.mApplicationProvider.get());
    }
}
