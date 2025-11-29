package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class TitleLVideoModel_MembersInjector implements MembersInjector<TitleLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public TitleLVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<TitleLVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new TitleLVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(TitleLVideoModel titleLVideoModel) {
        HBaseModel_MembersInjector.injectMGson(titleLVideoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(titleLVideoModel, this.mApplicationProvider.get());
    }
}
