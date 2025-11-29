package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class StoryMenuModel_Factory implements Factory<StoryMenuModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public StoryMenuModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public StoryMenuModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static StoryMenuModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        StoryMenuModel storyMenuModel = new StoryMenuModel(provider.get());
        StoryMenuModel_MembersInjector.injectMGson(storyMenuModel, provider2.get());
        StoryMenuModel_MembersInjector.injectMApplication(storyMenuModel, provider3.get());
        return storyMenuModel;
    }

    public static StoryMenuModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new StoryMenuModel_Factory(provider, provider2, provider3);
    }

    public static StoryMenuModel newStoryMenuModel(IRepositoryManager iRepositoryManager) {
        return new StoryMenuModel(iRepositoryManager);
    }
}
