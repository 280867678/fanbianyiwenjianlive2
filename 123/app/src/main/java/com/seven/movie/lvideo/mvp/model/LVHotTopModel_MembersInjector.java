package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVHotTopModel_MembersInjector implements MembersInjector<LVHotTopModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVHotTopModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVHotTopModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVHotTopModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVHotTopModel lVHotTopModel) {
        HBaseModel_MembersInjector.injectMGson(lVHotTopModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVHotTopModel, this.mApplicationProvider.get());
    }
}
