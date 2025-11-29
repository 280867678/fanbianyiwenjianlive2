package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.UploadLVideoModule_ProvideUploadLVideoViewFactory */
/* loaded from: classes14.dex */
public final class UploadLVideoModule_ProvideUploadLVideoViewFactory implements Factory<UploadLVideoContract.View> {
    private final UploadLVideoModule module;

    public UploadLVideoModule_ProvideUploadLVideoViewFactory(UploadLVideoModule uploadLVideoModule) {
        this.module = uploadLVideoModule;
    }

    @Override // javax.inject.Provider
    public UploadLVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static UploadLVideoContract.View provideInstance(UploadLVideoModule uploadLVideoModule) {
        return proxyProvideUploadLVideoView(uploadLVideoModule);
    }

    public static UploadLVideoModule_ProvideUploadLVideoViewFactory create(UploadLVideoModule uploadLVideoModule) {
        return new UploadLVideoModule_ProvideUploadLVideoViewFactory(uploadLVideoModule);
    }

    public static UploadLVideoContract.View proxyProvideUploadLVideoView(UploadLVideoModule uploadLVideoModule) {
        return (UploadLVideoContract.View) Preconditions.checkNotNull(uploadLVideoModule.provideUploadLVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
