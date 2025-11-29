package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class RedemptionCodeModel_Factory implements Factory<RedemptionCodeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public RedemptionCodeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public RedemptionCodeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static RedemptionCodeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        RedemptionCodeModel redemptionCodeModel = new RedemptionCodeModel(provider.get());
        RedemptionCodeModel_MembersInjector.injectMGson(redemptionCodeModel, provider2.get());
        RedemptionCodeModel_MembersInjector.injectMApplication(redemptionCodeModel, provider3.get());
        return redemptionCodeModel;
    }

    public static RedemptionCodeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new RedemptionCodeModel_Factory(provider, provider2, provider3);
    }

    public static RedemptionCodeModel newRedemptionCodeModel(IRepositoryManager iRepositoryManager) {
        return new RedemptionCodeModel(iRepositoryManager);
    }
}
