package com.seven.movie.p076di.module;

import com.seven.movie.mvp.contract.MainContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.di.module.MainModule_ProvideMainViewFactory */
/* loaded from: classes11.dex */
public final class MainModule_ProvideMainViewFactory implements Factory<MainContract.View> {
    private final MainModule module;

    public MainModule_ProvideMainViewFactory(MainModule mainModule) {
        this.module = mainModule;
    }

    @Override // javax.inject.Provider
    public MainContract.View get() {
        return provideInstance(this.module);
    }

    public static MainContract.View provideInstance(MainModule mainModule) {
        return proxyProvideMainView(mainModule);
    }

    public static MainModule_ProvideMainViewFactory create(MainModule mainModule) {
        return new MainModule_ProvideMainViewFactory(mainModule);
    }

    public static MainContract.View proxyProvideMainView(MainModule mainModule) {
        return (MainContract.View) Preconditions.checkNotNull(mainModule.provideMainView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
