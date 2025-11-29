package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract;
import com.seven.movie.lvideo.mvp.model.UploadExplanationModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.UploadExplanationModule_ProvideUploadExplanationModelFactory */
/* loaded from: classes14.dex */
public final class UploadExplanationModule_ProvideUploadExplanationModelFactory implements Factory<UploadExplanationContract.Model> {
    private final Provider<UploadExplanationModel> modelProvider;
    private final UploadExplanationModule module;

    public UploadExplanationModule_ProvideUploadExplanationModelFactory(UploadExplanationModule uploadExplanationModule, Provider<UploadExplanationModel> provider) {
        this.module = uploadExplanationModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UploadExplanationContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UploadExplanationContract.Model provideInstance(UploadExplanationModule uploadExplanationModule, Provider<UploadExplanationModel> provider) {
        return proxyProvideUploadExplanationModel(uploadExplanationModule, provider.get());
    }

    public static UploadExplanationModule_ProvideUploadExplanationModelFactory create(UploadExplanationModule uploadExplanationModule, Provider<UploadExplanationModel> provider) {
        return new UploadExplanationModule_ProvideUploadExplanationModelFactory(uploadExplanationModule, provider);
    }

    public static UploadExplanationContract.Model proxyProvideUploadExplanationModel(UploadExplanationModule uploadExplanationModule, UploadExplanationModel uploadExplanationModel) {
        return (UploadExplanationContract.Model) Preconditions.checkNotNull(uploadExplanationModule.provideUploadExplanationModel(uploadExplanationModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
