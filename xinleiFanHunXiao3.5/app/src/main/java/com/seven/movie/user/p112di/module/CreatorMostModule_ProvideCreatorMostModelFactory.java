package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreatorMostContract;
import com.seven.movie.user.mvp.model.CreatorMostModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.CreatorMostModule_ProvideCreatorMostModelFactory */
/* loaded from: classes6.dex */
public final class CreatorMostModule_ProvideCreatorMostModelFactory implements Factory<CreatorMostContract.Model> {
    private final Provider<CreatorMostModel> modelProvider;
    private final CreatorMostModule module;

    public CreatorMostModule_ProvideCreatorMostModelFactory(CreatorMostModule creatorMostModule, Provider<CreatorMostModel> provider) {
        this.module = creatorMostModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CreatorMostContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CreatorMostContract.Model provideInstance(CreatorMostModule creatorMostModule, Provider<CreatorMostModel> provider) {
        return proxyProvideCreatorMostModel(creatorMostModule, provider.get());
    }

    public static CreatorMostModule_ProvideCreatorMostModelFactory create(CreatorMostModule creatorMostModule, Provider<CreatorMostModel> provider) {
        return new CreatorMostModule_ProvideCreatorMostModelFactory(creatorMostModule, provider);
    }

    public static CreatorMostContract.Model proxyProvideCreatorMostModel(CreatorMostModule creatorMostModule, CreatorMostModel creatorMostModel) {
        return (CreatorMostContract.Model) Preconditions.checkNotNull(creatorMostModule.provideCreatorMostModel(creatorMostModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
