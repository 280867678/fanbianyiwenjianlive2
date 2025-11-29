package com.seven.movie.commonpage.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class SuggestBackModel_MembersInjector implements MembersInjector<SuggestBackModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SuggestBackModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SuggestBackModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SuggestBackModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SuggestBackModel suggestBackModel) {
        injectMGson(suggestBackModel, this.mGsonProvider.get());
        injectMApplication(suggestBackModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SuggestBackModel suggestBackModel, Gson gson) {
        suggestBackModel.mGson = gson;
    }

    public static void injectMApplication(SuggestBackModel suggestBackModel, Application application) {
        suggestBackModel.mApplication = application;
    }
}
