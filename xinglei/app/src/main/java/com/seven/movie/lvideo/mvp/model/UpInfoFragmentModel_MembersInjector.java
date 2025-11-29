package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UpInfoFragmentModel_MembersInjector implements MembersInjector<UpInfoFragmentModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UpInfoFragmentModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UpInfoFragmentModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UpInfoFragmentModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UpInfoFragmentModel upInfoFragmentModel) {
        HBaseModel_MembersInjector.injectMGson(upInfoFragmentModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(upInfoFragmentModel, this.mApplicationProvider.get());
    }
}
