package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class SearchGameModel_Factory implements Factory<SearchGameModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchGameModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SearchGameModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchGameModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SearchGameModel searchGameModel = new SearchGameModel(provider.get());
        SearchGameModel_MembersInjector.injectMGson(searchGameModel, provider2.get());
        SearchGameModel_MembersInjector.injectMApplication(searchGameModel, provider3.get());
        return searchGameModel;
    }

    public static SearchGameModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchGameModel_Factory(provider, provider2, provider3);
    }

    public static SearchGameModel newSearchGameModel(IRepositoryManager iRepositoryManager) {
        return new SearchGameModel(iRepositoryManager);
    }
}
