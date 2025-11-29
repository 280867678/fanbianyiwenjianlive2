package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreatorMostContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.CreatorMostModule_ProvideCreatorMostViewFactory */
/* loaded from: classes6.dex */
public final class CreatorMostModule_ProvideCreatorMostViewFactory implements Factory<CreatorMostContract.View> {
    private final CreatorMostModule module;

    public CreatorMostModule_ProvideCreatorMostViewFactory(CreatorMostModule creatorMostModule) {
        this.module = creatorMostModule;
    }

    @Override // javax.inject.Provider
    public CreatorMostContract.View get() {
        return provideInstance(this.module);
    }

    public static CreatorMostContract.View provideInstance(CreatorMostModule creatorMostModule) {
        return proxyProvideCreatorMostView(creatorMostModule);
    }

    public static CreatorMostModule_ProvideCreatorMostViewFactory create(CreatorMostModule creatorMostModule) {
        return new CreatorMostModule_ProvideCreatorMostViewFactory(creatorMostModule);
    }

    public static CreatorMostContract.View proxyProvideCreatorMostView(CreatorMostModule creatorMostModule) {
        return (CreatorMostContract.View) Preconditions.checkNotNull(creatorMostModule.provideCreatorMostView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
