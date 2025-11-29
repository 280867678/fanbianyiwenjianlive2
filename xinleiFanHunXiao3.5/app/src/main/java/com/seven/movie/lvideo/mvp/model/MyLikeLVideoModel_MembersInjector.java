package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class MyLikeLVideoModel_MembersInjector implements MembersInjector<MyLikeLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyLikeLVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyLikeLVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyLikeLVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyLikeLVideoModel myLikeLVideoModel) {
        HBaseModel_MembersInjector.injectMGson(myLikeLVideoModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(myLikeLVideoModel, this.mApplicationProvider.get());
    }
}
