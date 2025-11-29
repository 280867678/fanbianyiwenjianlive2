package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVAttentionModel_MembersInjector implements MembersInjector<LVAttentionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVAttentionModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVAttentionModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVAttentionModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVAttentionModel lVAttentionModel) {
        HBaseModel_MembersInjector.injectMGson(lVAttentionModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVAttentionModel, this.mApplicationProvider.get());
    }
}
