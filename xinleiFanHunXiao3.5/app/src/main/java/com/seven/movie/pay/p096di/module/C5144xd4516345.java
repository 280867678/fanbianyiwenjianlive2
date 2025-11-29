package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory */
/* loaded from: classes2.dex */
public final class C5144xd4516345 implements Factory<UploadRechargeRecordContract.View> {
    private final UploadRechargeRecordModule module;

    public C5144xd4516345(UploadRechargeRecordModule uploadRechargeRecordModule) {
        this.module = uploadRechargeRecordModule;
    }

    @Override // javax.inject.Provider
    public UploadRechargeRecordContract.View get() {
        return provideInstance(this.module);
    }

    public static UploadRechargeRecordContract.View provideInstance(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return proxyProvideUploadRechargeRecordView(uploadRechargeRecordModule);
    }

    public static C5144xd4516345 create(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return new C5144xd4516345(uploadRechargeRecordModule);
    }

    public static UploadRechargeRecordContract.View proxyProvideUploadRechargeRecordView(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return (UploadRechargeRecordContract.View) Preconditions.checkNotNull(uploadRechargeRecordModule.provideUploadRechargeRecordView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
