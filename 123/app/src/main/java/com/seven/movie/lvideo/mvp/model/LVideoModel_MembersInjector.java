package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoModel_MembersInjector implements MembersInjector<LVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVideoModel lVideoModel) {
        HBaseModel_MembersInjector.injectMGson(lVideoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoModel, this.mApplicationProvider.get());
    }
}
