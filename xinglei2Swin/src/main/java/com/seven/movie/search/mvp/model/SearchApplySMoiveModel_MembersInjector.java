package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchApplySMoiveModel_MembersInjector implements MembersInjector<SearchApplySMoiveModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchApplySMoiveModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchApplySMoiveModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchApplySMoiveModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchApplySMoiveModel searchApplySMoiveModel) {
        HBaseModel_MembersInjector.injectMGson(searchApplySMoiveModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchApplySMoiveModel, (Application) this.mApplicationProvider.get());
        injectMGson(searchApplySMoiveModel, (Gson) this.mGsonProvider.get());
        injectMApplication(searchApplySMoiveModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchApplySMoiveModel searchApplySMoiveModel, Gson gson) {
        searchApplySMoiveModel.mGson = gson;
    }

    public static void injectMApplication(SearchApplySMoiveModel searchApplySMoiveModel, Application application) {
        searchApplySMoiveModel.mApplication = application;
    }
}
