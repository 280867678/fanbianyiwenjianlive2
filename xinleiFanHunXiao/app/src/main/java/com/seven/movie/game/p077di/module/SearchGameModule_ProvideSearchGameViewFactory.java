package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.SearchGameContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.game.di.module.SearchGameModule_ProvideSearchGameViewFactory */
/* loaded from: classes12.dex */
public final class SearchGameModule_ProvideSearchGameViewFactory implements Factory<SearchGameContract.View> {
    private final SearchGameModule module;

    public SearchGameModule_ProvideSearchGameViewFactory(SearchGameModule searchGameModule) {
        this.module = searchGameModule;
    }

    @Override // javax.inject.Provider
    public SearchGameContract.View get() {
        return provideInstance(this.module);
    }

    public static SearchGameContract.View provideInstance(SearchGameModule searchGameModule) {
        return proxyProvideSearchGameView(searchGameModule);
    }

    public static SearchGameModule_ProvideSearchGameViewFactory create(SearchGameModule searchGameModule) {
        return new SearchGameModule_ProvideSearchGameViewFactory(searchGameModule);
    }

    public static SearchGameContract.View proxyProvideSearchGameView(SearchGameModule searchGameModule) {
        return (SearchGameContract.View) Preconditions.checkNotNull(searchGameModule.provideSearchGameView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
