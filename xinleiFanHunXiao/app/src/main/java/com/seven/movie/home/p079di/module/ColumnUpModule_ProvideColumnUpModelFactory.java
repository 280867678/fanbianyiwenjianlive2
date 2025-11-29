package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.ColumnUpContract;
import com.seven.movie.home.mvp.model.ColumnUpModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.di.module.ColumnUpModule_ProvideColumnUpModelFactory */
/* loaded from: classes12.dex */
public final class ColumnUpModule_ProvideColumnUpModelFactory implements Factory<ColumnUpContract.Model> {
    private final Provider<ColumnUpModel> modelProvider;
    private final ColumnUpModule module;

    public ColumnUpModule_ProvideColumnUpModelFactory(ColumnUpModule columnUpModule, Provider<ColumnUpModel> provider) {
        this.module = columnUpModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ColumnUpContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ColumnUpContract.Model provideInstance(ColumnUpModule columnUpModule, Provider<ColumnUpModel> provider) {
        return proxyProvideColumnUpModel(columnUpModule, provider.get());
    }

    public static ColumnUpModule_ProvideColumnUpModelFactory create(ColumnUpModule columnUpModule, Provider<ColumnUpModel> provider) {
        return new ColumnUpModule_ProvideColumnUpModelFactory(columnUpModule, provider);
    }

    public static ColumnUpContract.Model proxyProvideColumnUpModel(ColumnUpModule columnUpModule, ColumnUpModel columnUpModel) {
        return (ColumnUpContract.Model) Preconditions.checkNotNull(columnUpModule.provideColumnUpModel(columnUpModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
