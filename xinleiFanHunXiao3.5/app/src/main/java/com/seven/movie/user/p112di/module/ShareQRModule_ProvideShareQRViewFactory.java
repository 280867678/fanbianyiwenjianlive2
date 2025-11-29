package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ShareQRContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.ShareQRModule_ProvideShareQRViewFactory */
/* loaded from: classes6.dex */
public final class ShareQRModule_ProvideShareQRViewFactory implements Factory<ShareQRContract.View> {
    private final ShareQRModule module;

    public ShareQRModule_ProvideShareQRViewFactory(ShareQRModule shareQRModule) {
        this.module = shareQRModule;
    }

    @Override // javax.inject.Provider
    public ShareQRContract.View get() {
        return provideInstance(this.module);
    }

    public static ShareQRContract.View provideInstance(ShareQRModule shareQRModule) {
        return proxyProvideShareQRView(shareQRModule);
    }

    public static ShareQRModule_ProvideShareQRViewFactory create(ShareQRModule shareQRModule) {
        return new ShareQRModule_ProvideShareQRViewFactory(shareQRModule);
    }

    public static ShareQRContract.View proxyProvideShareQRView(ShareQRModule shareQRModule) {
        return (ShareQRContract.View) Preconditions.checkNotNull(shareQRModule.provideShareQRView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
