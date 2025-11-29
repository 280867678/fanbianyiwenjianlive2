package com.seven.movie.uploadfilm.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class UploadTipsPcModel_MembersInjector implements MembersInjector<UploadTipsPcModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadTipsPcModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadTipsPcModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadTipsPcModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadTipsPcModel uploadTipsPcModel) {
        injectMGson(uploadTipsPcModel, this.mGsonProvider.get());
        injectMApplication(uploadTipsPcModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UploadTipsPcModel uploadTipsPcModel, Gson gson) {
        uploadTipsPcModel.mGson = gson;
    }

    public static void injectMApplication(UploadTipsPcModel uploadTipsPcModel, Application application) {
        uploadTipsPcModel.mApplication = application;
    }
}
