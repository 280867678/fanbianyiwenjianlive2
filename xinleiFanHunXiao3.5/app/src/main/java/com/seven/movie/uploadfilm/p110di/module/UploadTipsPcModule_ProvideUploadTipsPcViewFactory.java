package com.seven.movie.uploadfilm.p110di.module;

import com.seven.movie.uploadfilm.mvp.contract.UploadTipsPcContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.uploadfilm.di.module.UploadTipsPcModule_ProvideUploadTipsPcViewFactory */
/* loaded from: classes5.dex */
public final class UploadTipsPcModule_ProvideUploadTipsPcViewFactory implements Factory<UploadTipsPcContract.View> {
    private final UploadTipsPcModule module;

    public UploadTipsPcModule_ProvideUploadTipsPcViewFactory(UploadTipsPcModule uploadTipsPcModule) {
        this.module = uploadTipsPcModule;
    }

    @Override // javax.inject.Provider
    public UploadTipsPcContract.View get() {
        return provideInstance(this.module);
    }

    public static UploadTipsPcContract.View provideInstance(UploadTipsPcModule uploadTipsPcModule) {
        return proxyProvideUploadTipsPcView(uploadTipsPcModule);
    }

    public static UploadTipsPcModule_ProvideUploadTipsPcViewFactory create(UploadTipsPcModule uploadTipsPcModule) {
        return new UploadTipsPcModule_ProvideUploadTipsPcViewFactory(uploadTipsPcModule);
    }

    public static UploadTipsPcContract.View proxyProvideUploadTipsPcView(UploadTipsPcModule uploadTipsPcModule) {
        return (UploadTipsPcContract.View) Preconditions.checkNotNull(uploadTipsPcModule.provideUploadTipsPcView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
