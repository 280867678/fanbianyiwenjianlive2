package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ScanLoginContract;
import com.seven.movie.user.mvp.model.ScanLoginModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.ScanLoginModule_ProvideScanLoginModelFactory */
/* loaded from: classes6.dex */
public final class ScanLoginModule_ProvideScanLoginModelFactory implements Factory<ScanLoginContract.Model> {
    private final Provider<ScanLoginModel> modelProvider;
    private final ScanLoginModule module;

    public ScanLoginModule_ProvideScanLoginModelFactory(ScanLoginModule scanLoginModule, Provider<ScanLoginModel> provider) {
        this.module = scanLoginModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ScanLoginContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ScanLoginContract.Model provideInstance(ScanLoginModule scanLoginModule, Provider<ScanLoginModel> provider) {
        return proxyProvideScanLoginModel(scanLoginModule, provider.get());
    }

    public static ScanLoginModule_ProvideScanLoginModelFactory create(ScanLoginModule scanLoginModule, Provider<ScanLoginModel> provider) {
        return new ScanLoginModule_ProvideScanLoginModelFactory(scanLoginModule, provider);
    }

    public static ScanLoginContract.Model proxyProvideScanLoginModel(ScanLoginModule scanLoginModule, ScanLoginModel scanLoginModel) {
        return (ScanLoginContract.Model) Preconditions.checkNotNull(scanLoginModule.provideScanLoginModel(scanLoginModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
