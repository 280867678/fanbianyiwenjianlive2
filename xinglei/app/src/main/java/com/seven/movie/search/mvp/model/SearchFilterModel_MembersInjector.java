package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchFilterModel_MembersInjector implements MembersInjector<SearchFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchFilterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchFilterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchFilterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchFilterModel searchFilterModel) {
        HBaseModel_MembersInjector.injectMGson(searchFilterModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchFilterModel, this.mApplicationProvider.get());
    }
}
