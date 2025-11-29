package com.seven.movie.content.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class MyCollectModel_MembersInjector implements MembersInjector<MyCollectModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyCollectModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyCollectModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyCollectModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyCollectModel myCollectModel) {
        HBaseModel_MembersInjector.injectMGson(myCollectModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(myCollectModel, this.mApplicationProvider.get());
    }
}
