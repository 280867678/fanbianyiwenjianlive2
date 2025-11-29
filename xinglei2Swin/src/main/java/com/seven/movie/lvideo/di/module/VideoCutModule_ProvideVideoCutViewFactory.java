package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.VideoCutContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class VideoCutModule_ProvideVideoCutViewFactory implements Factory<VideoCutContract$View> {
    private final VideoCutModule module;

    public VideoCutModule_ProvideVideoCutViewFactory(VideoCutModule videoCutModule) {
        this.module = videoCutModule;
    }

    public VideoCutContract$View get() {
        return provideInstance(this.module);
    }

    public static VideoCutContract$View provideInstance(VideoCutModule videoCutModule) {
        return proxyProvideVideoCutView(videoCutModule);
    }

    public static VideoCutModule_ProvideVideoCutViewFactory create(VideoCutModule videoCutModule) {
        return new VideoCutModule_ProvideVideoCutViewFactory(videoCutModule);
    }

    public static VideoCutContract$View proxyProvideVideoCutView(VideoCutModule videoCutModule) {
        return (VideoCutContract$View) Preconditions.checkNotNull(videoCutModule.provideVideoCutView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
