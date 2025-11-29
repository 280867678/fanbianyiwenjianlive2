package com.seven.movie.splash.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class GuideModel_Factory implements Factory<GuideModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public GuideModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GuideModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static GuideModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        GuideModel guideModel = new GuideModel(provider.get());
        GuideModel_MembersInjector.injectMGson(guideModel, provider2.get());
        GuideModel_MembersInjector.injectMApplication(guideModel, provider3.get());
        return guideModel;
    }

    public static GuideModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new GuideModel_Factory(provider, provider2, provider3);
    }

    public static GuideModel newGuideModel(IRepositoryManager iRepositoryManager) {
        return new GuideModel(iRepositoryManager);
    }
}
