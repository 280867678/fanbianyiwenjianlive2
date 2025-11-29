package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.ActressCollectContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.actress.di.module.ActressCollectModule_ProvideActressCollectViewFactory */
/* loaded from: classes8.dex */
public final class ActressCollectModule_ProvideActressCollectViewFactory implements Factory<ActressCollectContract.View> {
    private final ActressCollectModule module;

    public ActressCollectModule_ProvideActressCollectViewFactory(ActressCollectModule actressCollectModule) {
        this.module = actressCollectModule;
    }

    @Override // javax.inject.Provider
    public ActressCollectContract.View get() {
        return provideInstance(this.module);
    }

    public static ActressCollectContract.View provideInstance(ActressCollectModule actressCollectModule) {
        return proxyProvideActressCollectView(actressCollectModule);
    }

    public static ActressCollectModule_ProvideActressCollectViewFactory create(ActressCollectModule actressCollectModule) {
        return new ActressCollectModule_ProvideActressCollectViewFactory(actressCollectModule);
    }

    public static ActressCollectContract.View proxyProvideActressCollectView(ActressCollectModule actressCollectModule) {
        return (ActressCollectContract.View) Preconditions.checkNotNull(actressCollectModule.provideActressCollectView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
