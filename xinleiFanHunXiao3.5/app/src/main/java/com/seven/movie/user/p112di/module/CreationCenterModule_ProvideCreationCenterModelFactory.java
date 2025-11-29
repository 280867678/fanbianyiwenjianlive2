package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreationCenterContract;
import com.seven.movie.user.mvp.model.CreationCenterModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.CreationCenterModule_ProvideCreationCenterModelFactory */
/* loaded from: classes6.dex */
public final class CreationCenterModule_ProvideCreationCenterModelFactory implements Factory<CreationCenterContract.Model> {
    private final Provider<CreationCenterModel> modelProvider;
    private final CreationCenterModule module;

    public CreationCenterModule_ProvideCreationCenterModelFactory(CreationCenterModule creationCenterModule, Provider<CreationCenterModel> provider) {
        this.module = creationCenterModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CreationCenterContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CreationCenterContract.Model provideInstance(CreationCenterModule creationCenterModule, Provider<CreationCenterModel> provider) {
        return proxyProvideCreationCenterModel(creationCenterModule, provider.get());
    }

    public static CreationCenterModule_ProvideCreationCenterModelFactory create(CreationCenterModule creationCenterModule, Provider<CreationCenterModel> provider) {
        return new CreationCenterModule_ProvideCreationCenterModelFactory(creationCenterModule, provider);
    }

    public static CreationCenterContract.Model proxyProvideCreationCenterModel(CreationCenterModule creationCenterModule, CreationCenterModel creationCenterModel) {
        return (CreationCenterContract.Model) Preconditions.checkNotNull(creationCenterModule.provideCreationCenterModel(creationCenterModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
