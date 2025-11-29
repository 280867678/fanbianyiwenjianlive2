package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UploadExplanationModel_MembersInjector implements MembersInjector<UploadExplanationModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadExplanationModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadExplanationModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadExplanationModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadExplanationModel uploadExplanationModel) {
        injectMGson(uploadExplanationModel, this.mGsonProvider.get());
        injectMApplication(uploadExplanationModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UploadExplanationModel uploadExplanationModel, Gson gson) {
        uploadExplanationModel.mGson = gson;
    }

    public static void injectMApplication(UploadExplanationModel uploadExplanationModel, Application application) {
        uploadExplanationModel.mApplication = application;
    }
}
