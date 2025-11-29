package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MakeMoneyContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.MakeMoneyModule_ProvideMakeMoneyViewFactory */
/* loaded from: classes6.dex */
public final class MakeMoneyModule_ProvideMakeMoneyViewFactory implements Factory<MakeMoneyContract.View> {
    private final MakeMoneyModule module;

    public MakeMoneyModule_ProvideMakeMoneyViewFactory(MakeMoneyModule makeMoneyModule) {
        this.module = makeMoneyModule;
    }

    @Override // javax.inject.Provider
    public MakeMoneyContract.View get() {
        return provideInstance(this.module);
    }

    public static MakeMoneyContract.View provideInstance(MakeMoneyModule makeMoneyModule) {
        return proxyProvideMakeMoneyView(makeMoneyModule);
    }

    public static MakeMoneyModule_ProvideMakeMoneyViewFactory create(MakeMoneyModule makeMoneyModule) {
        return new MakeMoneyModule_ProvideMakeMoneyViewFactory(makeMoneyModule);
    }

    public static MakeMoneyContract.View proxyProvideMakeMoneyView(MakeMoneyModule makeMoneyModule) {
        return (MakeMoneyContract.View) Preconditions.checkNotNull(makeMoneyModule.provideMakeMoneyView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
