package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchApplyLongMoiveModel_MembersInjector implements MembersInjector<SearchApplyLongMoiveModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchApplyLongMoiveModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchApplyLongMoiveModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchApplyLongMoiveModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchApplyLongMoiveModel searchApplyLongMoiveModel) {
        HBaseModel_MembersInjector.injectMGson(searchApplyLongMoiveModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchApplyLongMoiveModel, (Application) this.mApplicationProvider.get());
        injectMGson(searchApplyLongMoiveModel, (Gson) this.mGsonProvider.get());
        injectMApplication(searchApplyLongMoiveModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchApplyLongMoiveModel searchApplyLongMoiveModel, Gson gson) {
        searchApplyLongMoiveModel.mGson = gson;
    }

    public static void injectMApplication(SearchApplyLongMoiveModel searchApplyLongMoiveModel, Application application) {
        searchApplyLongMoiveModel.mApplication = application;
    }
}
