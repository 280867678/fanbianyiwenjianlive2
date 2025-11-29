package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ScanIdentifyCardContract;
import com.seven.movie.user.mvp.model.ScanIdentifyCardModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory */
/* loaded from: classes6.dex */
public final class ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory implements Factory<ScanIdentifyCardContract.Model> {
    private final Provider<ScanIdentifyCardModel> modelProvider;
    private final ScanIdentifyCardModule module;

    public ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory(ScanIdentifyCardModule scanIdentifyCardModule, Provider<ScanIdentifyCardModel> provider) {
        this.module = scanIdentifyCardModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ScanIdentifyCardContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ScanIdentifyCardContract.Model provideInstance(ScanIdentifyCardModule scanIdentifyCardModule, Provider<ScanIdentifyCardModel> provider) {
        return proxyProvideScanIdentifyCardModel(scanIdentifyCardModule, provider.get());
    }

    public static ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory create(ScanIdentifyCardModule scanIdentifyCardModule, Provider<ScanIdentifyCardModel> provider) {
        return new ScanIdentifyCardModule_ProvideScanIdentifyCardModelFactory(scanIdentifyCardModule, provider);
    }

    public static ScanIdentifyCardContract.Model proxyProvideScanIdentifyCardModel(ScanIdentifyCardModule scanIdentifyCardModule, ScanIdentifyCardModel scanIdentifyCardModel) {
        return (ScanIdentifyCardContract.Model) Preconditions.checkNotNull(scanIdentifyCardModule.provideScanIdentifyCardModel(scanIdentifyCardModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
