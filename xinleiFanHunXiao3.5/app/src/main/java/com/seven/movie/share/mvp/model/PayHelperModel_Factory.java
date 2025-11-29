package com.seven.movie.share.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class PayHelperModel_Factory implements Factory<PayHelperModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PayHelperModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PayHelperModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PayHelperModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PayHelperModel payHelperModel = new PayHelperModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(payHelperModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(payHelperModel, provider3.get());
        PayHelperModel_MembersInjector.injectMGson(payHelperModel, provider2.get());
        PayHelperModel_MembersInjector.injectMApplication(payHelperModel, provider3.get());
        return payHelperModel;
    }

    public static PayHelperModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PayHelperModel_Factory(provider, provider2, provider3);
    }

    public static PayHelperModel newPayHelperModel(IRepositoryManager iRepositoryManager) {
        return new PayHelperModel(iRepositoryManager);
    }
}
