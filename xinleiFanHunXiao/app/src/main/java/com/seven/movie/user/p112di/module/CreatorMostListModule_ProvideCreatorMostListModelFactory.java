package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreatorMostListContract;
import com.seven.movie.user.mvp.model.CreatorMostListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.CreatorMostListModule_ProvideCreatorMostListModelFactory */
/* loaded from: classes6.dex */
public final class CreatorMostListModule_ProvideCreatorMostListModelFactory implements Factory<CreatorMostListContract.Model> {
    private final Provider<CreatorMostListModel> modelProvider;
    private final CreatorMostListModule module;

    public CreatorMostListModule_ProvideCreatorMostListModelFactory(CreatorMostListModule creatorMostListModule, Provider<CreatorMostListModel> provider) {
        this.module = creatorMostListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CreatorMostListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CreatorMostListContract.Model provideInstance(CreatorMostListModule creatorMostListModule, Provider<CreatorMostListModel> provider) {
        return proxyProvideCreatorMostListModel(creatorMostListModule, provider.get());
    }

    public static CreatorMostListModule_ProvideCreatorMostListModelFactory create(CreatorMostListModule creatorMostListModule, Provider<CreatorMostListModel> provider) {
        return new CreatorMostListModule_ProvideCreatorMostListModelFactory(creatorMostListModule, provider);
    }

    public static CreatorMostListContract.Model proxyProvideCreatorMostListModel(CreatorMostListModule creatorMostListModule, CreatorMostListModel creatorMostListModel) {
        return (CreatorMostListContract.Model) Preconditions.checkNotNull(creatorMostListModule.provideCreatorMostListModel(creatorMostListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
