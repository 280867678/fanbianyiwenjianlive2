package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class UpLongVideoModule_ProvideUpLongVideoViewFactory implements Factory<UpLongVideoContract$View> {
    private final UpLongVideoModule module;

    public UpLongVideoModule_ProvideUpLongVideoViewFactory(UpLongVideoModule upLongVideoModule) {
        this.module = upLongVideoModule;
    }

    public UpLongVideoContract$View get() {
        return provideInstance(this.module);
    }

    public static UpLongVideoContract$View provideInstance(UpLongVideoModule upLongVideoModule) {
        return proxyProvideUpLongVideoView(upLongVideoModule);
    }

    public static UpLongVideoModule_ProvideUpLongVideoViewFactory create(UpLongVideoModule upLongVideoModule) {
        return new UpLongVideoModule_ProvideUpLongVideoViewFactory(upLongVideoModule);
    }

    public static UpLongVideoContract$View proxyProvideUpLongVideoView(UpLongVideoModule upLongVideoModule) {
        return (UpLongVideoContract$View) Preconditions.checkNotNull(upLongVideoModule.provideUpLongVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
