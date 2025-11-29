package com.seven.movie.actress.p058di.module;

import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.di.module.ActressCollectModule_ProvideVideoModelFactory */
/* loaded from: classes8.dex */
public final class ActressCollectModule_ProvideVideoModelFactory implements Factory<IVideoModel> {
    private final Provider<VideoModel> modelProvider;
    private final ActressCollectModule module;

    public ActressCollectModule_ProvideVideoModelFactory(ActressCollectModule actressCollectModule, Provider<VideoModel> provider) {
        this.module = actressCollectModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public IVideoModel get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static IVideoModel provideInstance(ActressCollectModule actressCollectModule, Provider<VideoModel> provider) {
        return proxyProvideVideoModel(actressCollectModule, provider.get());
    }

    public static ActressCollectModule_ProvideVideoModelFactory create(ActressCollectModule actressCollectModule, Provider<VideoModel> provider) {
        return new ActressCollectModule_ProvideVideoModelFactory(actressCollectModule, provider);
    }

    public static IVideoModel proxyProvideVideoModel(ActressCollectModule actressCollectModule, VideoModel videoModel) {
        return (IVideoModel) Preconditions.checkNotNull(actressCollectModule.provideVideoModel(videoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
