package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UploadVideoContract;
import com.seven.movie.lvideo.mvp.model.UploadVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.UploadVideoModule_ProvideUploadVideoModelFactory */
/* loaded from: classes14.dex */
public final class UploadVideoModule_ProvideUploadVideoModelFactory implements Factory<UploadVideoContract.Model> {
    private final Provider<UploadVideoModel> modelProvider;
    private final UploadVideoModule module;

    public UploadVideoModule_ProvideUploadVideoModelFactory(UploadVideoModule uploadVideoModule, Provider<UploadVideoModel> provider) {
        this.module = uploadVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UploadVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UploadVideoContract.Model provideInstance(UploadVideoModule uploadVideoModule, Provider<UploadVideoModel> provider) {
        return proxyProvideUploadVideoModel(uploadVideoModule, provider.get());
    }

    public static UploadVideoModule_ProvideUploadVideoModelFactory create(UploadVideoModule uploadVideoModule, Provider<UploadVideoModel> provider) {
        return new UploadVideoModule_ProvideUploadVideoModelFactory(uploadVideoModule, provider);
    }

    public static UploadVideoContract.Model proxyProvideUploadVideoModel(UploadVideoModule uploadVideoModule, UploadVideoModel uploadVideoModel) {
        return (UploadVideoContract.Model) Preconditions.checkNotNull(uploadVideoModule.provideUploadVideoModel(uploadVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
