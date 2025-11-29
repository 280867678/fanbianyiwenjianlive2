package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class PromotionShareModel_Factory implements Factory<PromotionShareModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionShareModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromotionShareModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionShareModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionShareModel promotionShareModel = new PromotionShareModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(promotionShareModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(promotionShareModel, provider3.get());
        PromotionShareModel_MembersInjector.injectMGson(promotionShareModel, provider2.get());
        PromotionShareModel_MembersInjector.injectMApplication(promotionShareModel, provider3.get());
        return promotionShareModel;
    }

    public static PromotionShareModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionShareModel_Factory(provider, provider2, provider3);
    }

    public static PromotionShareModel newPromotionShareModel(IRepositoryManager iRepositoryManager) {
        return new PromotionShareModel(iRepositoryManager);
    }
}
