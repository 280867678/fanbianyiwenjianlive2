package com.seven.movie.commonpage.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class SuggestBackModel_Factory implements Factory<SuggestBackModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SuggestBackModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SuggestBackModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SuggestBackModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SuggestBackModel suggestBackModel = new SuggestBackModel(provider.get());
        SuggestBackModel_MembersInjector.injectMGson(suggestBackModel, provider2.get());
        SuggestBackModel_MembersInjector.injectMApplication(suggestBackModel, provider3.get());
        return suggestBackModel;
    }

    public static SuggestBackModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SuggestBackModel_Factory(provider, provider2, provider3);
    }

    public static SuggestBackModel newSuggestBackModel(IRepositoryManager iRepositoryManager) {
        return new SuggestBackModel(iRepositoryManager);
    }
}
