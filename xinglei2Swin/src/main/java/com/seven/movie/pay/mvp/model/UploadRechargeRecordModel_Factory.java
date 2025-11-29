package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class UploadRechargeRecordModel_Factory implements Factory<UploadRechargeRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadRechargeRecordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public UploadRechargeRecordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadRechargeRecordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel uploadRechargeRecordModel = new UploadRechargeRecordModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(uploadRechargeRecordModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(uploadRechargeRecordModel, (Application) provider3.get());
        UploadRechargeRecordModel_MembersInjector.injectMGson(uploadRechargeRecordModel, (Gson) provider2.get());
        UploadRechargeRecordModel_MembersInjector.injectMApplication(uploadRechargeRecordModel, (Application) provider3.get());
        return uploadRechargeRecordModel;
    }

    public static UploadRechargeRecordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadRechargeRecordModel_Factory(provider, provider2, provider3);
    }

    public static UploadRechargeRecordModel newUploadRechargeRecordModel(IRepositoryManager iRepositoryManager) {
        return new UploadRechargeRecordModel(iRepositoryManager);
    }
}
