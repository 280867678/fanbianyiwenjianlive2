package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.SearchGameContract;
import com.seven.movie.game.mvp.model.SearchGameModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.di.module.SearchGameModule_ProvideSearchGameModelFactory */
/* loaded from: classes12.dex */
public final class SearchGameModule_ProvideSearchGameModelFactory implements Factory<SearchGameContract.Model> {
    private final Provider<SearchGameModel> modelProvider;
    private final SearchGameModule module;

    public SearchGameModule_ProvideSearchGameModelFactory(SearchGameModule searchGameModule, Provider<SearchGameModel> provider) {
        this.module = searchGameModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchGameContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SearchGameContract.Model provideInstance(SearchGameModule searchGameModule, Provider<SearchGameModel> provider) {
        return proxyProvideSearchGameModel(searchGameModule, provider.get());
    }

    public static SearchGameModule_ProvideSearchGameModelFactory create(SearchGameModule searchGameModule, Provider<SearchGameModel> provider) {
        return new SearchGameModule_ProvideSearchGameModelFactory(searchGameModule, provider);
    }

    public static SearchGameContract.Model proxyProvideSearchGameModel(SearchGameModule searchGameModule, SearchGameModel searchGameModel) {
        return (SearchGameContract.Model) Preconditions.checkNotNull(searchGameModule.provideSearchGameModel(searchGameModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
