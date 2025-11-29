package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class VideoCutModel_MembersInjector implements MembersInjector<VideoCutModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public VideoCutModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<VideoCutModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new VideoCutModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(VideoCutModel videoCutModel) {
        injectMGson(videoCutModel, this.mGsonProvider.get());
        injectMApplication(videoCutModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(VideoCutModel videoCutModel, Gson gson) {
        videoCutModel.mGson = gson;
    }

    public static void injectMApplication(VideoCutModel videoCutModel, Application application) {
        videoCutModel.mApplication = application;
    }
}
