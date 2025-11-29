package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchMcnResultModel_MembersInjector implements MembersInjector<SearchMcnResultModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchMcnResultModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchMcnResultModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchMcnResultModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchMcnResultModel searchMcnResultModel) {
        HBaseModel_MembersInjector.injectMGson(searchMcnResultModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchMcnResultModel, (Application) this.mApplicationProvider.get());
        injectMGson(searchMcnResultModel, (Gson) this.mGsonProvider.get());
        injectMApplication(searchMcnResultModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchMcnResultModel searchMcnResultModel, Gson gson) {
        searchMcnResultModel.mGson = gson;
    }

    public static void injectMApplication(SearchMcnResultModel searchMcnResultModel, Application application) {
        searchMcnResultModel.mApplication = application;
    }
}
