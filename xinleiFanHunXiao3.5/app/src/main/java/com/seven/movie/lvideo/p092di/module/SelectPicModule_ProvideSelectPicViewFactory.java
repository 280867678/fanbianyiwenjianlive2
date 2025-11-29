package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.SelectPicContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.SelectPicModule_ProvideSelectPicViewFactory */
/* loaded from: classes14.dex */
public final class SelectPicModule_ProvideSelectPicViewFactory implements Factory<SelectPicContract.View> {
    private final SelectPicModule module;

    public SelectPicModule_ProvideSelectPicViewFactory(SelectPicModule selectPicModule) {
        this.module = selectPicModule;
    }

    @Override // javax.inject.Provider
    public SelectPicContract.View get() {
        return provideInstance(this.module);
    }

    public static SelectPicContract.View provideInstance(SelectPicModule selectPicModule) {
        return proxyProvideSelectPicView(selectPicModule);
    }

    public static SelectPicModule_ProvideSelectPicViewFactory create(SelectPicModule selectPicModule) {
        return new SelectPicModule_ProvideSelectPicViewFactory(selectPicModule);
    }

    public static SelectPicContract.View proxyProvideSelectPicView(SelectPicModule selectPicModule) {
        return (SelectPicContract.View) Preconditions.checkNotNull(selectPicModule.provideSelectPicView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
