package com.seven.movie.svideo.p108di.module;

import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.di.module.SVideoCollectModule_ProvideVideoModelFactory */
/* loaded from: classes5.dex */
public final class SVideoCollectModule_ProvideVideoModelFactory implements Factory<IVideoModel> {
    private final Provider<VideoModel> modelProvider;
    private final SVideoCollectModule module;

    public SVideoCollectModule_ProvideVideoModelFactory(SVideoCollectModule sVideoCollectModule, Provider<VideoModel> provider) {
        this.module = sVideoCollectModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public IVideoModel get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static IVideoModel provideInstance(SVideoCollectModule sVideoCollectModule, Provider<VideoModel> provider) {
        return proxyProvideVideoModel(sVideoCollectModule, provider.get());
    }

    public static SVideoCollectModule_ProvideVideoModelFactory create(SVideoCollectModule sVideoCollectModule, Provider<VideoModel> provider) {
        return new SVideoCollectModule_ProvideVideoModelFactory(sVideoCollectModule, provider);
    }

    public static IVideoModel proxyProvideVideoModel(SVideoCollectModule sVideoCollectModule, VideoModel videoModel) {
        return (IVideoModel) Preconditions.checkNotNull(sVideoCollectModule.provideVideoModel(videoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
