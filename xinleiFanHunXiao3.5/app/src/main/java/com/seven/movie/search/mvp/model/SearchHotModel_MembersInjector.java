package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchHotModel_MembersInjector implements MembersInjector<SearchHotModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchHotModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchHotModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchHotModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchHotModel searchHotModel) {
        HBaseModel_MembersInjector.injectMGson(searchHotModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchHotModel, this.mApplicationProvider.get());
    }
}
