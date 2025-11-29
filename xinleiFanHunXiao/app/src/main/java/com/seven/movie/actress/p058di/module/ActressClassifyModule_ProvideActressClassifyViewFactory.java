package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.ActressClassifyContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.actress.di.module.ActressClassifyModule_ProvideActressClassifyViewFactory */
/* loaded from: classes8.dex */
public final class ActressClassifyModule_ProvideActressClassifyViewFactory implements Factory<ActressClassifyContract.View> {
    private final ActressClassifyModule module;

    public ActressClassifyModule_ProvideActressClassifyViewFactory(ActressClassifyModule actressClassifyModule) {
        this.module = actressClassifyModule;
    }

    @Override // javax.inject.Provider
    public ActressClassifyContract.View get() {
        return provideInstance(this.module);
    }

    public static ActressClassifyContract.View provideInstance(ActressClassifyModule actressClassifyModule) {
        return proxyProvideActressClassifyView(actressClassifyModule);
    }

    public static ActressClassifyModule_ProvideActressClassifyViewFactory create(ActressClassifyModule actressClassifyModule) {
        return new ActressClassifyModule_ProvideActressClassifyViewFactory(actressClassifyModule);
    }

    public static ActressClassifyContract.View proxyProvideActressClassifyView(ActressClassifyModule actressClassifyModule) {
        return (ActressClassifyContract.View) Preconditions.checkNotNull(actressClassifyModule.provideActressClassifyView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
