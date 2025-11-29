package com.seven.movie.splash.p106di.module;

import com.seven.movie.splash.mvp.contract.GuideContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.splash.di.module.GuideModule_ProvideGuideViewFactory */
/* loaded from: classes4.dex */
public final class GuideModule_ProvideGuideViewFactory implements Factory<GuideContract.View> {
    private final GuideModule module;

    public GuideModule_ProvideGuideViewFactory(GuideModule guideModule) {
        this.module = guideModule;
    }

    @Override // javax.inject.Provider
    public GuideContract.View get() {
        return provideInstance(this.module);
    }

    public static GuideContract.View provideInstance(GuideModule guideModule) {
        return proxyProvideGuideView(guideModule);
    }

    public static GuideModule_ProvideGuideViewFactory create(GuideModule guideModule) {
        return new GuideModule_ProvideGuideViewFactory(guideModule);
    }

    public static GuideContract.View proxyProvideGuideView(GuideModule guideModule) {
        return (GuideContract.View) Preconditions.checkNotNull(guideModule.provideGuideView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
