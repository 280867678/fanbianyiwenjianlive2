package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract;
import com.seven.movie.lvideo.mvp.model.UpLongVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UpLongVideoModule_ProvideUpLongVideoModelFactory implements Factory<UpLongVideoContract.Model> {
    private final Provider<UpLongVideoModel> modelProvider;
    private final UpLongVideoModule module;

    public UpLongVideoModule_ProvideUpLongVideoModelFactory(UpLongVideoModule upLongVideoModule, Provider<UpLongVideoModel> provider) {
        this.module = upLongVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public UpLongVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static UpLongVideoContract.Model provideInstance(UpLongVideoModule upLongVideoModule, Provider<UpLongVideoModel> provider) {
        return proxyProvideUpLongVideoModel(upLongVideoModule, provider.get());
    }

    public static UpLongVideoModule_ProvideUpLongVideoModelFactory create(UpLongVideoModule upLongVideoModule, Provider<UpLongVideoModel> provider) {
        return new UpLongVideoModule_ProvideUpLongVideoModelFactory(upLongVideoModule, provider);
    }

    public static UpLongVideoContract.Model proxyProvideUpLongVideoModel(UpLongVideoModule upLongVideoModule, UpLongVideoModel upLongVideoModel) {
        return (UpLongVideoContract.Model) Preconditions.checkNotNull(upLongVideoModule.provideUpLongVideoModel(upLongVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
