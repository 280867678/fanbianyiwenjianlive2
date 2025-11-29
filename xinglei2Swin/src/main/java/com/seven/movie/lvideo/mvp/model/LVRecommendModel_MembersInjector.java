package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVRecommendModel_MembersInjector implements MembersInjector<LVRecommendModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LVRecommendModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LVRecommendModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LVRecommendModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LVRecommendModel lVRecommendModel) {
        HBaseModel_MembersInjector.injectMGson(lVRecommendModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(lVRecommendModel, (Application) this.mApplicationProvider.get());
    }
}
