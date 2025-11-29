package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVHotRankModel_MembersInjector implements MembersInjector<LVHotRankModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVHotRankModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVHotRankModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVHotRankModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVHotRankModel lVHotRankModel) {
        HBaseModel_MembersInjector.injectMGson(lVHotRankModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVHotRankModel, this.mApplicationProvider.get());
    }
}
