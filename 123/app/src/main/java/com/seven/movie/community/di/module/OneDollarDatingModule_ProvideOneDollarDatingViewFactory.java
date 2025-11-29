package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.OneDollarDatingContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes11.dex */
public final class OneDollarDatingModule_ProvideOneDollarDatingViewFactory implements Factory<OneDollarDatingContract.View> {
    private final OneDollarDatingModule module;

    public OneDollarDatingModule_ProvideOneDollarDatingViewFactory(OneDollarDatingModule oneDollarDatingModule) {
        this.module = oneDollarDatingModule;
    }

    @Override // javax.inject.Provider
    public OneDollarDatingContract.View get() {
        return provideInstance(this.module);
    }

    public static OneDollarDatingContract.View provideInstance(OneDollarDatingModule oneDollarDatingModule) {
        return proxyProvideOneDollarDatingView(oneDollarDatingModule);
    }

    public static OneDollarDatingModule_ProvideOneDollarDatingViewFactory create(OneDollarDatingModule oneDollarDatingModule) {
        return new OneDollarDatingModule_ProvideOneDollarDatingViewFactory(oneDollarDatingModule);
    }

    public static OneDollarDatingContract.View proxyProvideOneDollarDatingView(OneDollarDatingModule oneDollarDatingModule) {
        return (OneDollarDatingContract.View) Preconditions.checkNotNull(oneDollarDatingModule.provideOneDollarDatingView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
