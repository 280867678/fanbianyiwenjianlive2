package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.UploadVideoContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class UploadVideoModule_ProvideUploadVideoViewFactory implements Factory<UploadVideoContract$View> {
    private final UploadVideoModule module;

    public UploadVideoModule_ProvideUploadVideoViewFactory(UploadVideoModule uploadVideoModule) {
        this.module = uploadVideoModule;
    }

    public UploadVideoContract$View get() {
        return provideInstance(this.module);
    }

    public static UploadVideoContract$View provideInstance(UploadVideoModule uploadVideoModule) {
        return proxyProvideUploadVideoView(uploadVideoModule);
    }

    public static UploadVideoModule_ProvideUploadVideoViewFactory create(UploadVideoModule uploadVideoModule) {
        return new UploadVideoModule_ProvideUploadVideoViewFactory(uploadVideoModule);
    }

    public static UploadVideoContract$View proxyProvideUploadVideoView(UploadVideoModule uploadVideoModule) {
        return (UploadVideoContract$View) Preconditions.checkNotNull(uploadVideoModule.provideUploadVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
