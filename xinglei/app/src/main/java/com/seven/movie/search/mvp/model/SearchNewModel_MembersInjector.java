package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchNewModel_MembersInjector implements MembersInjector<SearchNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchNewModel searchNewModel) {
        HBaseModel_MembersInjector.injectMGson(searchNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchNewModel, this.mApplicationProvider.get());
    }
}
