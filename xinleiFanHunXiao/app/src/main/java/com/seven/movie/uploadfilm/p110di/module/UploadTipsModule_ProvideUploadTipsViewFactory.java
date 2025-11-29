package com.seven.movie.uploadfilm.p110di.module;

import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.uploadfilm.di.module.UploadTipsModule_ProvideUploadTipsViewFactory */
/* loaded from: classes6.dex */
public final class UploadTipsModule_ProvideUploadTipsViewFactory implements Factory<UploadTipsContract.View> {
    private final UploadTipsModule module;

    public UploadTipsModule_ProvideUploadTipsViewFactory(UploadTipsModule uploadTipsModule) {
        this.module = uploadTipsModule;
    }

    @Override // javax.inject.Provider
    public UploadTipsContract.View get() {
        return provideInstance(this.module);
    }

    public static UploadTipsContract.View provideInstance(UploadTipsModule uploadTipsModule) {
        return proxyProvideUploadTipsView(uploadTipsModule);
    }

    public static UploadTipsModule_ProvideUploadTipsViewFactory create(UploadTipsModule uploadTipsModule) {
        return new UploadTipsModule_ProvideUploadTipsViewFactory(uploadTipsModule);
    }

    public static UploadTipsContract.View proxyProvideUploadTipsView(UploadTipsModule uploadTipsModule) {
        return (UploadTipsContract.View) Preconditions.checkNotNull(uploadTipsModule.provideUploadTipsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
