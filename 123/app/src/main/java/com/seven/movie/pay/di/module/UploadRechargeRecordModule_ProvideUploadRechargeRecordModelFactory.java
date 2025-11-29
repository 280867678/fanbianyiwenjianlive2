package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import com.seven.movie.pay.mvp.model.UploadRechargeRecordModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory implements Factory<UploadRechargeRecordContract.Model> {
    private final Provider<UploadRechargeRecordModel> modelProvider;
    private final UploadRechargeRecordModule module;

    public UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        this.module = uploadRechargeRecordModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UploadRechargeRecordContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UploadRechargeRecordContract.Model provideInstance(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        return proxyProvideUploadRechargeRecordModel(uploadRechargeRecordModule, provider.get());
    }

    public static UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory create(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        return new UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory(uploadRechargeRecordModule, provider);
    }

    public static UploadRechargeRecordContract.Model proxyProvideUploadRechargeRecordModel(UploadRechargeRecordModule uploadRechargeRecordModule, UploadRechargeRecordModel uploadRechargeRecordModel) {
        return (UploadRechargeRecordContract.Model) Preconditions.checkNotNull(uploadRechargeRecordModule.provideUploadRechargeRecordModel(uploadRechargeRecordModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
