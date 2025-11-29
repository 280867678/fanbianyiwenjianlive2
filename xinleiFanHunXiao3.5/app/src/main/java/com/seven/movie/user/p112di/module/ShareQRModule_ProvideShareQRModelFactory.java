package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ShareQRContract;
import com.seven.movie.user.mvp.model.ShareQRModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.ShareQRModule_ProvideShareQRModelFactory */
/* loaded from: classes6.dex */
public final class ShareQRModule_ProvideShareQRModelFactory implements Factory<ShareQRContract.Model> {
    private final Provider<ShareQRModel> modelProvider;
    private final ShareQRModule module;

    public ShareQRModule_ProvideShareQRModelFactory(ShareQRModule shareQRModule, Provider<ShareQRModel> provider) {
        this.module = shareQRModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ShareQRContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ShareQRContract.Model provideInstance(ShareQRModule shareQRModule, Provider<ShareQRModel> provider) {
        return proxyProvideShareQRModel(shareQRModule, provider.get());
    }

    public static ShareQRModule_ProvideShareQRModelFactory create(ShareQRModule shareQRModule, Provider<ShareQRModel> provider) {
        return new ShareQRModule_ProvideShareQRModelFactory(shareQRModule, provider);
    }

    public static ShareQRContract.Model proxyProvideShareQRModel(ShareQRModule shareQRModule, ShareQRModel shareQRModel) {
        return (ShareQRContract.Model) Preconditions.checkNotNull(shareQRModule.provideShareQRModel(shareQRModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
