package com.seven.movie.uploadfilm.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class UploadTipsModel_MembersInjector implements MembersInjector<UploadTipsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadTipsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadTipsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadTipsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadTipsModel uploadTipsModel) {
        injectMGson(uploadTipsModel, this.mGsonProvider.get());
        injectMApplication(uploadTipsModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UploadTipsModel uploadTipsModel, Gson gson) {
        uploadTipsModel.mGson = gson;
    }

    public static void injectMApplication(UploadTipsModel uploadTipsModel, Application application) {
        uploadTipsModel.mApplication = application;
    }
}
