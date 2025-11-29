package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class AttentionAndFanModel_MembersInjector implements MembersInjector<AttentionAndFanModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public AttentionAndFanModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<AttentionAndFanModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new AttentionAndFanModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(AttentionAndFanModel attentionAndFanModel) {
        HBaseModel_MembersInjector.injectMGson(attentionAndFanModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(attentionAndFanModel, this.mApplicationProvider.get());
    }
}
