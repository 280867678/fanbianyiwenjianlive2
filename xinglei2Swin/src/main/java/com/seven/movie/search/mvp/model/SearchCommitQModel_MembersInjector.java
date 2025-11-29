package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchCommitQModel_MembersInjector implements MembersInjector<SearchCommitQModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchCommitQModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchCommitQModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchCommitQModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchCommitQModel searchCommitQModel) {
        HBaseModel_MembersInjector.injectMGson(searchCommitQModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchCommitQModel, (Application) this.mApplicationProvider.get());
        injectMGson(searchCommitQModel, (Gson) this.mGsonProvider.get());
        injectMApplication(searchCommitQModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchCommitQModel searchCommitQModel, Gson gson) {
        searchCommitQModel.mGson = gson;
    }

    public static void injectMApplication(SearchCommitQModel searchCommitQModel, Application application) {
        searchCommitQModel.mApplication = application;
    }
}
