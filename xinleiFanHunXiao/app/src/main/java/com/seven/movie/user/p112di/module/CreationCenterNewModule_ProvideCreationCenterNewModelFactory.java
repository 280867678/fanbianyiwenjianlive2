package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.CreationCenterNewContract;
import com.seven.movie.user.mvp.model.CreationCenterNewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.CreationCenterNewModule_ProvideCreationCenterNewModelFactory */
/* loaded from: classes6.dex */
public final class CreationCenterNewModule_ProvideCreationCenterNewModelFactory implements Factory<CreationCenterNewContract.Model> {
    private final Provider<CreationCenterNewModel> modelProvider;
    private final CreationCenterNewModule module;

    public CreationCenterNewModule_ProvideCreationCenterNewModelFactory(CreationCenterNewModule creationCenterNewModule, Provider<CreationCenterNewModel> provider) {
        this.module = creationCenterNewModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public CreationCenterNewContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static CreationCenterNewContract.Model provideInstance(CreationCenterNewModule creationCenterNewModule, Provider<CreationCenterNewModel> provider) {
        return proxyProvideCreationCenterNewModel(creationCenterNewModule, provider.get());
    }

    public static CreationCenterNewModule_ProvideCreationCenterNewModelFactory create(CreationCenterNewModule creationCenterNewModule, Provider<CreationCenterNewModel> provider) {
        return new CreationCenterNewModule_ProvideCreationCenterNewModelFactory(creationCenterNewModule, provider);
    }

    public static CreationCenterNewContract.Model proxyProvideCreationCenterNewModel(CreationCenterNewModule creationCenterNewModule, CreationCenterNewModel creationCenterNewModel) {
        return (CreationCenterNewContract.Model) Preconditions.checkNotNull(creationCenterNewModule.provideCreationCenterNewModel(creationCenterNewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
