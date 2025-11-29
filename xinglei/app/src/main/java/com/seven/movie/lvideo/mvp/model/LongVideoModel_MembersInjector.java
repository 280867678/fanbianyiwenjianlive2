package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LongVideoModel_MembersInjector implements MembersInjector<LongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LongVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LongVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LongVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LongVideoModel longVideoModel) {
        HBaseModel_MembersInjector.injectMGson(longVideoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(longVideoModel, this.mApplicationProvider.get());
    }
}
