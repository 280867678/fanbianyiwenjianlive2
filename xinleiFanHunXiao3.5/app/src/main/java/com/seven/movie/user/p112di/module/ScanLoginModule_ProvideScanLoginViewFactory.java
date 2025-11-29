package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ScanLoginContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.ScanLoginModule_ProvideScanLoginViewFactory */
/* loaded from: classes6.dex */
public final class ScanLoginModule_ProvideScanLoginViewFactory implements Factory<ScanLoginContract.View> {
    private final ScanLoginModule module;

    public ScanLoginModule_ProvideScanLoginViewFactory(ScanLoginModule scanLoginModule) {
        this.module = scanLoginModule;
    }

    @Override // javax.inject.Provider
    public ScanLoginContract.View get() {
        return provideInstance(this.module);
    }

    public static ScanLoginContract.View provideInstance(ScanLoginModule scanLoginModule) {
        return proxyProvideScanLoginView(scanLoginModule);
    }

    public static ScanLoginModule_ProvideScanLoginViewFactory create(ScanLoginModule scanLoginModule) {
        return new ScanLoginModule_ProvideScanLoginViewFactory(scanLoginModule);
    }

    public static ScanLoginContract.View proxyProvideScanLoginView(ScanLoginModule scanLoginModule) {
        return (ScanLoginContract.View) Preconditions.checkNotNull(scanLoginModule.provideScanLoginView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
