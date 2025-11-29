package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.UploadRechargeRecordContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory implements Factory<View> {
    private final UploadRechargeRecordModule module;

    public UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory(UploadRechargeRecordModule uploadRechargeRecordModule) {
        this.module = uploadRechargeRecordModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return proxyProvideUploadRechargeRecordView(uploadRechargeRecordModule);
    }

    public static UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory create(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return new UploadRechargeRecordModule_ProvideUploadRechargeRecordViewFactory(uploadRechargeRecordModule);
    }

    public static View proxyProvideUploadRechargeRecordView(UploadRechargeRecordModule uploadRechargeRecordModule) {
        return (View) Preconditions.checkNotNull(uploadRechargeRecordModule.provideUploadRechargeRecordView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
