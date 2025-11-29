package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreationCenterContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.CreationCenterModule_ProvideCreationCenterViewFactory */
/* loaded from: classes6.dex */
public final class CreationCenterModule_ProvideCreationCenterViewFactory implements Factory<CreationCenterContract.View> {
    private final CreationCenterModule module;

    public CreationCenterModule_ProvideCreationCenterViewFactory(CreationCenterModule creationCenterModule) {
        this.module = creationCenterModule;
    }

    @Override // javax.inject.Provider
    public CreationCenterContract.View get() {
        return provideInstance(this.module);
    }

    public static CreationCenterContract.View provideInstance(CreationCenterModule creationCenterModule) {
        return proxyProvideCreationCenterView(creationCenterModule);
    }

    public static CreationCenterModule_ProvideCreationCenterViewFactory create(CreationCenterModule creationCenterModule) {
        return new CreationCenterModule_ProvideCreationCenterViewFactory(creationCenterModule);
    }

    public static CreationCenterContract.View proxyProvideCreationCenterView(CreationCenterModule creationCenterModule) {
        return (CreationCenterContract.View) Preconditions.checkNotNull(creationCenterModule.provideCreationCenterView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
