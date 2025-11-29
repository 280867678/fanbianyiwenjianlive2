package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoInfoListModel_MembersInjector implements MembersInjector<LVideoInfoListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVideoInfoListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVideoInfoListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVideoInfoListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVideoInfoListModel lVideoInfoListModel) {
        HBaseModel_MembersInjector.injectMGson(lVideoInfoListModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoInfoListModel, this.mApplicationProvider.get());
    }
}
