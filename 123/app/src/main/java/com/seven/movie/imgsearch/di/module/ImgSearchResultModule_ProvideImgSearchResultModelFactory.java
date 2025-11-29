package com.seven.movie.imgsearch.di.module;

import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract;
import com.seven.movie.imgsearch.mvp.model.ImgSearchResultModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes13.dex */
public final class ImgSearchResultModule_ProvideImgSearchResultModelFactory implements Factory<ImgSearchResultContract.Model> {
    private final Provider<ImgSearchResultModel> modelProvider;
    private final ImgSearchResultModule module;

    public ImgSearchResultModule_ProvideImgSearchResultModelFactory(ImgSearchResultModule imgSearchResultModule, Provider<ImgSearchResultModel> provider) {
        this.module = imgSearchResultModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ImgSearchResultContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ImgSearchResultContract.Model provideInstance(ImgSearchResultModule imgSearchResultModule, Provider<ImgSearchResultModel> provider) {
        return proxyProvideImgSearchResultModel(imgSearchResultModule, provider.get());
    }

    public static ImgSearchResultModule_ProvideImgSearchResultModelFactory create(ImgSearchResultModule imgSearchResultModule, Provider<ImgSearchResultModel> provider) {
        return new ImgSearchResultModule_ProvideImgSearchResultModelFactory(imgSearchResultModule, provider);
    }

    public static ImgSearchResultContract.Model proxyProvideImgSearchResultModel(ImgSearchResultModule imgSearchResultModule, ImgSearchResultModel imgSearchResultModel) {
        return (ImgSearchResultContract.Model) Preconditions.checkNotNull(imgSearchResultModule.provideImgSearchResultModel(imgSearchResultModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
