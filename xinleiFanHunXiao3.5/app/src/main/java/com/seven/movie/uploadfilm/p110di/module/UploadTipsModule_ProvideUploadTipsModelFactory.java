package com.seven.movie.uploadfilm.p110di.module;

import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract;
import com.seven.movie.uploadfilm.mvp.model.UploadTipsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.uploadfilm.di.module.UploadTipsModule_ProvideUploadTipsModelFactory */
/* loaded from: classes5.dex */
public final class UploadTipsModule_ProvideUploadTipsModelFactory implements Factory<UploadTipsContract.Model> {
    private final Provider<UploadTipsModel> modelProvider;
    private final UploadTipsModule module;

    public UploadTipsModule_ProvideUploadTipsModelFactory(UploadTipsModule uploadTipsModule, Provider<UploadTipsModel> provider) {
        this.module = uploadTipsModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UploadTipsContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UploadTipsContract.Model provideInstance(UploadTipsModule uploadTipsModule, Provider<UploadTipsModel> provider) {
        return proxyProvideUploadTipsModel(uploadTipsModule, provider.get());
    }

    public static UploadTipsModule_ProvideUploadTipsModelFactory create(UploadTipsModule uploadTipsModule, Provider<UploadTipsModel> provider) {
        return new UploadTipsModule_ProvideUploadTipsModelFactory(uploadTipsModule, provider);
    }

    public static UploadTipsContract.Model proxyProvideUploadTipsModel(UploadTipsModule uploadTipsModule, UploadTipsModel uploadTipsModel) {
        return (UploadTipsContract.Model) Preconditions.checkNotNull(uploadTipsModule.provideUploadTipsModel(uploadTipsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
