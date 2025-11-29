package com.jess.arms.p047di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideResponseErrorListenerFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideResponseErrorListenerFactory implements Factory<ResponseErrorListener> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideResponseErrorListenerFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    public ResponseErrorListener get() {
        return provideInstance(this.module);
    }

    public static ResponseErrorListener provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideResponseErrorListener(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideResponseErrorListenerFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideResponseErrorListenerFactory(globalConfigModule);
    }

    public static ResponseErrorListener proxyProvideResponseErrorListener(GlobalConfigModule globalConfigModule) {
        return (ResponseErrorListener) Preconditions.checkNotNull(globalConfigModule.provideResponseErrorListener(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
