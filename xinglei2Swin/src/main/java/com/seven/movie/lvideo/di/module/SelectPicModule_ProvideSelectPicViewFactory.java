package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.SelectPicContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SelectPicModule_ProvideSelectPicViewFactory implements Factory<SelectPicContract$View> {
    private final SelectPicModule module;

    public SelectPicModule_ProvideSelectPicViewFactory(SelectPicModule selectPicModule) {
        this.module = selectPicModule;
    }

    public SelectPicContract$View get() {
        return provideInstance(this.module);
    }

    public static SelectPicContract$View provideInstance(SelectPicModule selectPicModule) {
        return proxyProvideSelectPicView(selectPicModule);
    }

    public static SelectPicModule_ProvideSelectPicViewFactory create(SelectPicModule selectPicModule) {
        return new SelectPicModule_ProvideSelectPicViewFactory(selectPicModule);
    }

    public static SelectPicContract$View proxyProvideSelectPicView(SelectPicModule selectPicModule) {
        return (SelectPicContract$View) Preconditions.checkNotNull(selectPicModule.provideSelectPicView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
