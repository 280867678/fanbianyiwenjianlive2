package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import com.seven.movie.pay.mvp.model.UploadRechargeRecordModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.UploadRechargeRecordModule_ProvideUploadRechargeRecordModelFactory */
/* loaded from: classes2.dex */
public final class C5142x5fac8901 implements Factory<UploadRechargeRecordContract.Model> {
    private final Provider<UploadRechargeRecordModel> modelProvider;
    private final UploadRechargeRecordModule module;

    public C5142x5fac8901(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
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

    public static C5142x5fac8901 create(UploadRechargeRecordModule uploadRechargeRecordModule, Provider<UploadRechargeRecordModel> provider) {
        return new C5142x5fac8901(uploadRechargeRecordModule, provider);
    }

    public static UploadRechargeRecordContract.Model proxyProvideUploadRechargeRecordModel(UploadRechargeRecordModule uploadRechargeRecordModule, UploadRechargeRecordModel uploadRechargeRecordModel) {
        return (UploadRechargeRecordContract.Model) Preconditions.checkNotNull(uploadRechargeRecordModule.provideUploadRechargeRecordModel(uploadRechargeRecordModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
