package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVHotModel_MembersInjector implements MembersInjector<LVHotModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVHotModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVHotModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVHotModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVHotModel lVHotModel) {
        HBaseModel_MembersInjector.injectMGson(lVHotModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVHotModel, this.mApplicationProvider.get());
    }
}
