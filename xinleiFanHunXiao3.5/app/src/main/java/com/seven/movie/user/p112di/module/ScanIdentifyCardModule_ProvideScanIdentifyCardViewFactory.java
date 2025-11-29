package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ScanIdentifyCardContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory */
/* loaded from: classes6.dex */
public final class ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory implements Factory<ScanIdentifyCardContract.View> {
    private final ScanIdentifyCardModule module;

    public ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory(ScanIdentifyCardModule scanIdentifyCardModule) {
        this.module = scanIdentifyCardModule;
    }

    @Override // javax.inject.Provider
    public ScanIdentifyCardContract.View get() {
        return provideInstance(this.module);
    }

    public static ScanIdentifyCardContract.View provideInstance(ScanIdentifyCardModule scanIdentifyCardModule) {
        return proxyProvideScanIdentifyCardView(scanIdentifyCardModule);
    }

    public static ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory create(ScanIdentifyCardModule scanIdentifyCardModule) {
        return new ScanIdentifyCardModule_ProvideScanIdentifyCardViewFactory(scanIdentifyCardModule);
    }

    public static ScanIdentifyCardContract.View proxyProvideScanIdentifyCardView(ScanIdentifyCardModule scanIdentifyCardModule) {
        return (ScanIdentifyCardContract.View) Preconditions.checkNotNull(scanIdentifyCardModule.provideScanIdentifyCardView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
