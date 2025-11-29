package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.VideoCutContract$Model;
import com.seven.movie.lvideo.mvp.model.VideoCutModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class VideoCutModule_ProvideVideoCutModelFactory implements Factory<VideoCutContract$Model> {
    private final Provider<VideoCutModel> modelProvider;
    private final VideoCutModule module;

    public VideoCutModule_ProvideVideoCutModelFactory(VideoCutModule videoCutModule, Provider<VideoCutModel> provider) {
        this.module = videoCutModule;
        this.modelProvider = provider;
    }

    public VideoCutContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static VideoCutContract$Model provideInstance(VideoCutModule videoCutModule, Provider<VideoCutModel> provider) {
        return proxyProvideVideoCutModel(videoCutModule, (VideoCutModel) provider.get());
    }

    public static VideoCutModule_ProvideVideoCutModelFactory create(VideoCutModule videoCutModule, Provider<VideoCutModel> provider) {
        return new VideoCutModule_ProvideVideoCutModelFactory(videoCutModule, provider);
    }

    public static VideoCutContract$Model proxyProvideVideoCutModel(VideoCutModule videoCutModule, VideoCutModel videoCutModel) {
        return (VideoCutContract$Model) Preconditions.checkNotNull(videoCutModule.provideVideoCutModel(videoCutModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
