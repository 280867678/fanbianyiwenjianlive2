package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.UploadExplanationModule_ProvideUploadExplanationViewFactory */
/* loaded from: classes14.dex */
public final class UploadExplanationModule_ProvideUploadExplanationViewFactory implements Factory<UploadExplanationContract.View> {
    private final UploadExplanationModule module;

    public UploadExplanationModule_ProvideUploadExplanationViewFactory(UploadExplanationModule uploadExplanationModule) {
        this.module = uploadExplanationModule;
    }

    @Override // javax.inject.Provider
    public UploadExplanationContract.View get() {
        return provideInstance(this.module);
    }

    public static UploadExplanationContract.View provideInstance(UploadExplanationModule uploadExplanationModule) {
        return proxyProvideUploadExplanationView(uploadExplanationModule);
    }

    public static UploadExplanationModule_ProvideUploadExplanationViewFactory create(UploadExplanationModule uploadExplanationModule) {
        return new UploadExplanationModule_ProvideUploadExplanationViewFactory(uploadExplanationModule);
    }

    public static UploadExplanationContract.View proxyProvideUploadExplanationView(UploadExplanationModule uploadExplanationModule) {
        return (UploadExplanationContract.View) Preconditions.checkNotNull(uploadExplanationModule.provideUploadExplanationView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
