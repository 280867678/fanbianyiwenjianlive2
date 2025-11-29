package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class LVideoDetaiModel_MembersInjector implements MembersInjector<LVideoDetaiModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVideoDetaiModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVideoDetaiModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVideoDetaiModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVideoDetaiModel lVideoDetaiModel) {
        HBaseModel_MembersInjector.injectMGson(lVideoDetaiModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoDetaiModel, this.mApplicationProvider.get());
    }
}
