package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UploadRechargeRecordModel_MembersInjector implements MembersInjector<UploadRechargeRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UploadRechargeRecordModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UploadRechargeRecordModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UploadRechargeRecordModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UploadRechargeRecordModel uploadRechargeRecordModel) {
        HBaseModel_MembersInjector.injectMGson(uploadRechargeRecordModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(uploadRechargeRecordModel, (Application) this.mApplicationProvider.get());
        injectMGson(uploadRechargeRecordModel, (Gson) this.mGsonProvider.get());
        injectMApplication(uploadRechargeRecordModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(UploadRechargeRecordModel uploadRechargeRecordModel, Gson gson) {
        uploadRechargeRecordModel.mGson = gson;
    }

    public static void injectMApplication(UploadRechargeRecordModel uploadRechargeRecordModel, Application application) {
        uploadRechargeRecordModel.mApplication = application;
    }
}
