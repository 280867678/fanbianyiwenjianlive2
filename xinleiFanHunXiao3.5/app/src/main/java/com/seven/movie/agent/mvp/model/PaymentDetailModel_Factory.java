package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PaymentDetailModel_Factory implements Factory<PaymentDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PaymentDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PaymentDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PaymentDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PaymentDetailModel paymentDetailModel = new PaymentDetailModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(paymentDetailModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(paymentDetailModel, provider3.get());
        return paymentDetailModel;
    }

    public static PaymentDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PaymentDetailModel_Factory(provider, provider2, provider3);
    }

    public static PaymentDetailModel newPaymentDetailModel(IRepositoryManager iRepositoryManager) {
        return new PaymentDetailModel(iRepositoryManager);
    }
}
