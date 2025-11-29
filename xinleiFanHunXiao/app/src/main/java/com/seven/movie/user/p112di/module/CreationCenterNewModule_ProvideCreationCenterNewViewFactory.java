package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreationCenterNewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.CreationCenterNewModule_ProvideCreationCenterNewViewFactory */
/* loaded from: classes6.dex */
public final class CreationCenterNewModule_ProvideCreationCenterNewViewFactory implements Factory<CreationCenterNewContract.View> {
    private final CreationCenterNewModule module;

    public CreationCenterNewModule_ProvideCreationCenterNewViewFactory(CreationCenterNewModule creationCenterNewModule) {
        this.module = creationCenterNewModule;
    }

    @Override // javax.inject.Provider
    public CreationCenterNewContract.View get() {
        return provideInstance(this.module);
    }

    public static CreationCenterNewContract.View provideInstance(CreationCenterNewModule creationCenterNewModule) {
        return proxyProvideCreationCenterNewView(creationCenterNewModule);
    }

    public static CreationCenterNewModule_ProvideCreationCenterNewViewFactory create(CreationCenterNewModule creationCenterNewModule) {
        return new CreationCenterNewModule_ProvideCreationCenterNewViewFactory(creationCenterNewModule);
    }

    public static CreationCenterNewContract.View proxyProvideCreationCenterNewView(CreationCenterNewModule creationCenterNewModule) {
        return (CreationCenterNewContract.View) Preconditions.checkNotNull(creationCenterNewModule.provideCreationCenterNewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
