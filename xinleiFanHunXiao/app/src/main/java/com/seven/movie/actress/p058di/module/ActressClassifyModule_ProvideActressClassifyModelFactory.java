package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.ActressClassifyContract;
import com.seven.movie.actress.mvp.model.ActressClassifyModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.di.module.ActressClassifyModule_ProvideActressClassifyModelFactory */
/* loaded from: classes8.dex */
public final class ActressClassifyModule_ProvideActressClassifyModelFactory implements Factory<ActressClassifyContract.Model> {
    private final Provider<ActressClassifyModel> modelProvider;
    private final ActressClassifyModule module;

    public ActressClassifyModule_ProvideActressClassifyModelFactory(ActressClassifyModule actressClassifyModule, Provider<ActressClassifyModel> provider) {
        this.module = actressClassifyModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ActressClassifyContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ActressClassifyContract.Model provideInstance(ActressClassifyModule actressClassifyModule, Provider<ActressClassifyModel> provider) {
        return proxyProvideActressClassifyModel(actressClassifyModule, provider.get());
    }

    public static ActressClassifyModule_ProvideActressClassifyModelFactory create(ActressClassifyModule actressClassifyModule, Provider<ActressClassifyModel> provider) {
        return new ActressClassifyModule_ProvideActressClassifyModelFactory(actressClassifyModule, provider);
    }

    public static ActressClassifyContract.Model proxyProvideActressClassifyModel(ActressClassifyModule actressClassifyModule, ActressClassifyModel actressClassifyModel) {
        return (ActressClassifyContract.Model) Preconditions.checkNotNull(actressClassifyModule.provideActressClassifyModel(actressClassifyModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
