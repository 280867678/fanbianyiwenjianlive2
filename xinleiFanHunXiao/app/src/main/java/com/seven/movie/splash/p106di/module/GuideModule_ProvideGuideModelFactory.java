package com.seven.movie.splash.p106di.module;

import com.seven.movie.splash.mvp.contract.GuideContract;
import com.seven.movie.splash.mvp.model.GuideModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.splash.di.module.GuideModule_ProvideGuideModelFactory */
/* loaded from: classes5.dex */
public final class GuideModule_ProvideGuideModelFactory implements Factory<GuideContract.Model> {
    private final Provider<GuideModel> modelProvider;
    private final GuideModule module;

    public GuideModule_ProvideGuideModelFactory(GuideModule guideModule, Provider<GuideModel> provider) {
        this.module = guideModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public GuideContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GuideContract.Model provideInstance(GuideModule guideModule, Provider<GuideModel> provider) {
        return proxyProvideGuideModel(guideModule, provider.get());
    }

    public static GuideModule_ProvideGuideModelFactory create(GuideModule guideModule, Provider<GuideModel> provider) {
        return new GuideModule_ProvideGuideModelFactory(guideModule, provider);
    }

    public static GuideContract.Model proxyProvideGuideModel(GuideModule guideModule, GuideModel guideModel) {
        return (GuideContract.Model) Preconditions.checkNotNull(guideModule.provideGuideModel(guideModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
