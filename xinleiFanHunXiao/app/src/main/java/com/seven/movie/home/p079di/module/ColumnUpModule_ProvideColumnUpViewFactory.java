package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.ColumnUpContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.home.di.module.ColumnUpModule_ProvideColumnUpViewFactory */
/* loaded from: classes12.dex */
public final class ColumnUpModule_ProvideColumnUpViewFactory implements Factory<ColumnUpContract.View> {
    private final ColumnUpModule module;

    public ColumnUpModule_ProvideColumnUpViewFactory(ColumnUpModule columnUpModule) {
        this.module = columnUpModule;
    }

    @Override // javax.inject.Provider
    public ColumnUpContract.View get() {
        return provideInstance(this.module);
    }

    public static ColumnUpContract.View provideInstance(ColumnUpModule columnUpModule) {
        return proxyProvideColumnUpView(columnUpModule);
    }

    public static ColumnUpModule_ProvideColumnUpViewFactory create(ColumnUpModule columnUpModule) {
        return new ColumnUpModule_ProvideColumnUpViewFactory(columnUpModule);
    }

    public static ColumnUpContract.View proxyProvideColumnUpView(ColumnUpModule columnUpModule) {
        return (ColumnUpContract.View) Preconditions.checkNotNull(columnUpModule.provideColumnUpView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
