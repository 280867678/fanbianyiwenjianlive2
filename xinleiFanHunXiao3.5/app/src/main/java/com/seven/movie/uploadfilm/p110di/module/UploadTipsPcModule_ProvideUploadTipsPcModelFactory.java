package com.seven.movie.uploadfilm.p110di.module;

import com.seven.movie.uploadfilm.mvp.contract.UploadTipsPcContract;
import com.seven.movie.uploadfilm.mvp.model.UploadTipsPcModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.uploadfilm.di.module.UploadTipsPcModule_ProvideUploadTipsPcModelFactory */
/* loaded from: classes5.dex */
public final class UploadTipsPcModule_ProvideUploadTipsPcModelFactory implements Factory<UploadTipsPcContract.Model> {
    private final Provider<UploadTipsPcModel> modelProvider;
    private final UploadTipsPcModule module;

    public UploadTipsPcModule_ProvideUploadTipsPcModelFactory(UploadTipsPcModule uploadTipsPcModule, Provider<UploadTipsPcModel> provider) {
        this.module = uploadTipsPcModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UploadTipsPcContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UploadTipsPcContract.Model provideInstance(UploadTipsPcModule uploadTipsPcModule, Provider<UploadTipsPcModel> provider) {
        return proxyProvideUploadTipsPcModel(uploadTipsPcModule, provider.get());
    }

    public static UploadTipsPcModule_ProvideUploadTipsPcModelFactory create(UploadTipsPcModule uploadTipsPcModule, Provider<UploadTipsPcModel> provider) {
        return new UploadTipsPcModule_ProvideUploadTipsPcModelFactory(uploadTipsPcModule, provider);
    }

    public static UploadTipsPcContract.Model proxyProvideUploadTipsPcModel(UploadTipsPcModule uploadTipsPcModule, UploadTipsPcModel uploadTipsPcModel) {
        return (UploadTipsPcContract.Model) Preconditions.checkNotNull(uploadTipsPcModule.provideUploadTipsPcModel(uploadTipsPcModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
