package com.seven.movie.imgsearch.di.module;

import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes13.dex */
public final class ImgSearchResultModule_ProvideImgSearchResultViewFactory implements Factory<ImgSearchResultContract.View> {
    private final ImgSearchResultModule module;

    public ImgSearchResultModule_ProvideImgSearchResultViewFactory(ImgSearchResultModule imgSearchResultModule) {
        this.module = imgSearchResultModule;
    }

    @Override // javax.inject.Provider
    public ImgSearchResultContract.View get() {
        return provideInstance(this.module);
    }

    public static ImgSearchResultContract.View provideInstance(ImgSearchResultModule imgSearchResultModule) {
        return proxyProvideImgSearchResultView(imgSearchResultModule);
    }

    public static ImgSearchResultModule_ProvideImgSearchResultViewFactory create(ImgSearchResultModule imgSearchResultModule) {
        return new ImgSearchResultModule_ProvideImgSearchResultViewFactory(imgSearchResultModule);
    }

    public static ImgSearchResultContract.View proxyProvideImgSearchResultView(ImgSearchResultModule imgSearchResultModule) {
        return (ImgSearchResultContract.View) Preconditions.checkNotNull(imgSearchResultModule.provideImgSearchResultView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
