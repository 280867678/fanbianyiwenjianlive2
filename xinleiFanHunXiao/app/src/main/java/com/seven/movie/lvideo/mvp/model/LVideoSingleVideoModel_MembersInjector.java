package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoSingleVideoModel_MembersInjector implements MembersInjector<LVideoSingleVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVideoSingleVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVideoSingleVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVideoSingleVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVideoSingleVideoModel lVideoSingleVideoModel) {
        HBaseModel_MembersInjector.injectMGson(lVideoSingleVideoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoSingleVideoModel, this.mApplicationProvider.get());
    }
}
