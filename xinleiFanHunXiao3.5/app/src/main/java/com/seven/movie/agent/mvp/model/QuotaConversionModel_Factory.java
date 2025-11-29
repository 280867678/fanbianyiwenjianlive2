package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class QuotaConversionModel_Factory implements Factory<QuotaConversionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public QuotaConversionModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public QuotaConversionModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static QuotaConversionModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        QuotaConversionModel quotaConversionModel = new QuotaConversionModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(quotaConversionModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(quotaConversionModel, provider3.get());
        return quotaConversionModel;
    }

    public static QuotaConversionModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new QuotaConversionModel_Factory(provider, provider2, provider3);
    }

    public static QuotaConversionModel newQuotaConversionModel(IRepositoryManager iRepositoryManager) {
        return new QuotaConversionModel(iRepositoryManager);
    }
}
