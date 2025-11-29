package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class HotTopListModel_MembersInjector implements MembersInjector<HotTopListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HotTopListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HotTopListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HotTopListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HotTopListModel hotTopListModel) {
        HBaseModel_MembersInjector.injectMGson(hotTopListModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(hotTopListModel, this.mApplicationProvider.get());
    }
}
