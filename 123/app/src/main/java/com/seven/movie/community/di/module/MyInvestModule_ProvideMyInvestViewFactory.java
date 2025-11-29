package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.MyInvestContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes11.dex */
public final class MyInvestModule_ProvideMyInvestViewFactory implements Factory<MyInvestContract.View> {
    private final MyInvestModule module;

    public MyInvestModule_ProvideMyInvestViewFactory(MyInvestModule myInvestModule) {
        this.module = myInvestModule;
    }

    @Override // javax.inject.Provider
    public MyInvestContract.View get() {
        return provideInstance(this.module);
    }

    public static MyInvestContract.View provideInstance(MyInvestModule myInvestModule) {
        return proxyProvideMyInvestView(myInvestModule);
    }

    public static MyInvestModule_ProvideMyInvestViewFactory create(MyInvestModule myInvestModule) {
        return new MyInvestModule_ProvideMyInvestViewFactory(myInvestModule);
    }

    public static MyInvestContract.View proxyProvideMyInvestView(MyInvestModule myInvestModule) {
        return (MyInvestContract.View) Preconditions.checkNotNull(myInvestModule.provideMyInvestView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
