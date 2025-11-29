package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class RedemptionRecordModel_Factory implements Factory<RedemptionRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public RedemptionRecordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public RedemptionRecordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static RedemptionRecordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        RedemptionRecordModel redemptionRecordModel = new RedemptionRecordModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(redemptionRecordModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(redemptionRecordModel, provider3.get());
        return redemptionRecordModel;
    }

    public static RedemptionRecordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new RedemptionRecordModel_Factory(provider, provider2, provider3);
    }

    public static RedemptionRecordModel newRedemptionRecordModel(IRepositoryManager iRepositoryManager) {
        return new RedemptionRecordModel(iRepositoryManager);
    }
}
