package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchHistoryModel_MembersInjector implements MembersInjector<SearchHistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchHistoryModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchHistoryModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchHistoryModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchHistoryModel searchHistoryModel) {
        HBaseModel_MembersInjector.injectMGson(searchHistoryModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchHistoryModel, this.mApplicationProvider.get());
    }
}
