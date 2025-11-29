package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoInfoModel_MembersInjector implements MembersInjector<LVideoInfoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVideoInfoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVideoInfoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVideoInfoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVideoInfoModel lVideoInfoModel) {
        HBaseModel_MembersInjector.injectMGson(lVideoInfoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoInfoModel, this.mApplicationProvider.get());
    }
}
