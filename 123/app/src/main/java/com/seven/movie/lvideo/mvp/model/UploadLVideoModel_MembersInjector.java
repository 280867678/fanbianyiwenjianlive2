package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UploadLVideoModel_MembersInjector implements MembersInjector<UploadLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadLVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadLVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadLVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadLVideoModel uploadLVideoModel) {
        HBaseModel_MembersInjector.injectMGson(uploadLVideoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(uploadLVideoModel, this.mApplicationProvider.get());
        injectMGson(uploadLVideoModel, this.mGsonProvider.get());
        injectMApplication(uploadLVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UploadLVideoModel uploadLVideoModel, Gson gson) {
        uploadLVideoModel.mGson = gson;
    }

    public static void injectMApplication(UploadLVideoModel uploadLVideoModel, Application application) {
        uploadLVideoModel.mApplication = application;
    }
}
