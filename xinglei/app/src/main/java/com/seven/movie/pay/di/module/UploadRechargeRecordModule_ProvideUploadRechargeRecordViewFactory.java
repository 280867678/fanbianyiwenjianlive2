package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes2.dex */
public final class UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory implements Factory<UploadRechargeRecordContract.View> {
    private final UploadRechargeRecordModule module;

    public UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory(UploadRechargeRecordModule uploadRechargeRecordModule) {
        this.module = uploadRechargeRecordModule;
    }

    @Override // javax.inject.Provider
    public UploadRechargeRecordContract.View get() {
        return provideInstance(this.module);
    }

    public static UploadRechargeRecordContract.View provideInstance(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return proxyProvideUploadRechargeRecordView(uploadRechargeRecordModule);
    }

    public static UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory create(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return new UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory(uploadRechargeRecordModule);
    }

    public static UploadRechargeRecordContract.View proxyProvideUploadRechargeRecordView(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return (UploadRechargeRecordContract.View) Preconditions.checkNotNull(uploadRechargeRecordModule.provideUploadRechargeRecordView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
