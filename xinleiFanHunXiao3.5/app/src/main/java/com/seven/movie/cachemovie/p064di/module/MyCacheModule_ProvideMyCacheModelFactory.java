package com.seven.movie.cachemovie.p064di.module;

import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import com.seven.movie.cachemovie.mvp.model.MyCacheModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.cachemovie.di.module.MyCacheModule_ProvideMyCacheModelFactory */
/* loaded from: classes9.dex */
public final class MyCacheModule_ProvideMyCacheModelFactory implements Factory<MyCacheContract.Model> {
    private final Provider<MyCacheModel> modelProvider;
    private final MyCacheModule module;

    public MyCacheModule_ProvideMyCacheModelFactory(MyCacheModule myCacheModule, Provider<MyCacheModel> provider) {
        this.module = myCacheModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MyCacheContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MyCacheContract.Model provideInstance(MyCacheModule myCacheModule, Provider<MyCacheModel> provider) {
        return proxyProvideMyCacheModel(myCacheModule, provider.get());
    }

    public static MyCacheModule_ProvideMyCacheModelFactory create(MyCacheModule myCacheModule, Provider<MyCacheModel> provider) {
        return new MyCacheModule_ProvideMyCacheModelFactory(myCacheModule, provider);
    }

    public static MyCacheContract.Model proxyProvideMyCacheModel(MyCacheModule myCacheModule, MyCacheModel myCacheModel) {
        return (MyCacheContract.Model) Preconditions.checkNotNull(myCacheModule.provideMyCacheModel(myCacheModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
