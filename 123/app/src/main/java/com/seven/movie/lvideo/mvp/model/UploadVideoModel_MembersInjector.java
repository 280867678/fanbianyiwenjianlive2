package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UploadVideoModel_MembersInjector implements MembersInjector<UploadVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadVideoModel uploadVideoModel) {
        injectMGson(uploadVideoModel, this.mGsonProvider.get());
        injectMApplication(uploadVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UploadVideoModel uploadVideoModel, Gson gson) {
        uploadVideoModel.mGson = gson;
    }

    public static void injectMApplication(UploadVideoModel uploadVideoModel, Application application) {
        uploadVideoModel.mApplication = application;
    }
}
