package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreatorMostListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.CreatorMostListModule_ProvideCreatorMostListViewFactory */
/* loaded from: classes6.dex */
public final class CreatorMostListModule_ProvideCreatorMostListViewFactory implements Factory<CreatorMostListContract.View> {
    private final CreatorMostListModule module;

    public CreatorMostListModule_ProvideCreatorMostListViewFactory(CreatorMostListModule creatorMostListModule) {
        this.module = creatorMostListModule;
    }

    @Override // javax.inject.Provider
    public CreatorMostListContract.View get() {
        return provideInstance(this.module);
    }

    public static CreatorMostListContract.View provideInstance(CreatorMostListModule creatorMostListModule) {
        return proxyProvideCreatorMostListView(creatorMostListModule);
    }

    public static CreatorMostListModule_ProvideCreatorMostListViewFactory create(CreatorMostListModule creatorMostListModule) {
        return new CreatorMostListModule_ProvideCreatorMostListViewFactory(creatorMostListModule);
    }

    public static CreatorMostListContract.View proxyProvideCreatorMostListView(CreatorMostListModule creatorMostListModule) {
        return (CreatorMostListContract.View) Preconditions.checkNotNull(creatorMostListModule.provideCreatorMostListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
