package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PromoteFriendNewModel_Factory implements Factory<PromoteFriendNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromoteFriendNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromoteFriendNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromoteFriendNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromoteFriendNewModel promoteFriendNewModel = new PromoteFriendNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(promoteFriendNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(promoteFriendNewModel, provider3.get());
        return promoteFriendNewModel;
    }

    public static PromoteFriendNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromoteFriendNewModel_Factory(provider, provider2, provider3);
    }

    public static PromoteFriendNewModel newPromoteFriendNewModel(IRepositoryManager iRepositoryManager) {
        return new PromoteFriendNewModel(iRepositoryManager);
    }
}
