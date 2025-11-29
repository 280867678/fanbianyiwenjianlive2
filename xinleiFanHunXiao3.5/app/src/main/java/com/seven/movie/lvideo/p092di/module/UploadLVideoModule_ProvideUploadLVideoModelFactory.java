package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract;
import com.seven.movie.lvideo.mvp.model.UploadLVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.UploadLVideoModule_ProvideUploadLVideoModelFactory */
/* loaded from: classes14.dex */
public final class UploadLVideoModule_ProvideUploadLVideoModelFactory implements Factory<UploadLVideoContract.Model> {
    private final Provider<UploadLVideoModel> modelProvider;
    private final UploadLVideoModule module;

    public UploadLVideoModule_ProvideUploadLVideoModelFactory(UploadLVideoModule uploadLVideoModule, Provider<UploadLVideoModel> provider) {
        this.module = uploadLVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UploadLVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UploadLVideoContract.Model provideInstance(UploadLVideoModule uploadLVideoModule, Provider<UploadLVideoModel> provider) {
        return proxyProvideUploadLVideoModel(uploadLVideoModule, provider.get());
    }

    public static UploadLVideoModule_ProvideUploadLVideoModelFactory create(UploadLVideoModule uploadLVideoModule, Provider<UploadLVideoModel> provider) {
        return new UploadLVideoModule_ProvideUploadLVideoModelFactory(uploadLVideoModule, provider);
    }

    public static UploadLVideoContract.Model proxyProvideUploadLVideoModel(UploadLVideoModule uploadLVideoModule, UploadLVideoModel uploadLVideoModel) {
        return (UploadLVideoContract.Model) Preconditions.checkNotNull(uploadLVideoModule.provideUploadLVideoModel(uploadLVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
