package com.seven.movie.commonpage.di.module;

import com.seven.movie.commonpage.mvp.contract.SuggestBackContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SuggestBackModule_ProvideSuggestBackViewFactory implements Factory<SuggestBackContract$View> {
    private final SuggestBackModule module;

    public SuggestBackModule_ProvideSuggestBackViewFactory(SuggestBackModule suggestBackModule) {
        this.module = suggestBackModule;
    }

    public SuggestBackContract$View get() {
        return provideInstance(this.module);
    }

    public static SuggestBackContract$View provideInstance(SuggestBackModule suggestBackModule) {
        return proxyProvideSuggestBackView(suggestBackModule);
    }

    public static SuggestBackModule_ProvideSuggestBackViewFactory create(SuggestBackModule suggestBackModule) {
        return new SuggestBackModule_ProvideSuggestBackViewFactory(suggestBackModule);
    }

    public static SuggestBackContract$View proxyProvideSuggestBackView(SuggestBackModule suggestBackModule) {
        return (SuggestBackContract$View) Preconditions.checkNotNull(suggestBackModule.provideSuggestBackView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
