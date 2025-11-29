package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UploadLAreaModel_MembersInjector implements MembersInjector<UploadLAreaModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadLAreaModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadLAreaModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadLAreaModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadLAreaModel uploadLAreaModel) {
        HBaseModel_MembersInjector.injectMGson(uploadLAreaModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(uploadLAreaModel, this.mApplicationProvider.get());
    }
}
