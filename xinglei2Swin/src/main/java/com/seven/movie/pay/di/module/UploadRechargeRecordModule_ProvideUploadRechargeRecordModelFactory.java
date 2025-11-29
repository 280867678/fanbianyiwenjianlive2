package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.Model;
import com.seven.movie.pay.mvp.model.UploadRechargeRecordModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory implements Factory<Model> {
    private final Provider<UploadRechargeRecordModel> modelProvider;
    private final UploadRechargeRecordModule module;

    public UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        this.module = uploadRechargeRecordModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        return proxyProvideUploadRechargeRecordModel(uploadRechargeRecordModule, (UploadRechargeRecordModel) provider.get());
    }

    public static UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory create(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        return new UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory(uploadRechargeRecordModule, provider);
    }

    public static Model proxyProvideUploadRechargeRecordModel(UploadRechargeRecordModule uploadRechargeRecordModule, UploadRechargeRecordModel uploadRechargeRecordModel) {
        return (Model) Preconditions.checkNotNull(uploadRechargeRecordModule.provideUploadRechargeRecordModel(uploadRechargeRecordModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
