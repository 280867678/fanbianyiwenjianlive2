package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class RedemptionMyCodeModel_Factory implements Factory<RedemptionMyCodeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public RedemptionMyCodeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public RedemptionMyCodeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static RedemptionMyCodeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        RedemptionMyCodeModel redemptionMyCodeModel = new RedemptionMyCodeModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(redemptionMyCodeModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(redemptionMyCodeModel, provider3.get());
        return redemptionMyCodeModel;
    }

    public static RedemptionMyCodeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new RedemptionMyCodeModel_Factory(provider, provider2, provider3);
    }

    public static RedemptionMyCodeModel newRedemptionMyCodeModel(IRepositoryManager iRepositoryManager) {
        return new RedemptionMyCodeModel(iRepositoryManager);
    }
}
