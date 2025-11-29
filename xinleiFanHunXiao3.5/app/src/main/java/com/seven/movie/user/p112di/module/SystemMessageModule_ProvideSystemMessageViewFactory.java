package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SystemMessageContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.SystemMessageModule_ProvideSystemMessageViewFactory */
/* loaded from: classes6.dex */
public final class SystemMessageModule_ProvideSystemMessageViewFactory implements Factory<SystemMessageContract.View> {
    private final SystemMessageModule module;

    public SystemMessageModule_ProvideSystemMessageViewFactory(SystemMessageModule systemMessageModule) {
        this.module = systemMessageModule;
    }

    @Override // javax.inject.Provider
    public SystemMessageContract.View get() {
        return provideInstance(this.module);
    }

    public static SystemMessageContract.View provideInstance(SystemMessageModule systemMessageModule) {
        return proxyProvideSystemMessageView(systemMessageModule);
    }

    public static SystemMessageModule_ProvideSystemMessageViewFactory create(SystemMessageModule systemMessageModule) {
        return new SystemMessageModule_ProvideSystemMessageViewFactory(systemMessageModule);
    }

    public static SystemMessageContract.View proxyProvideSystemMessageView(SystemMessageModule systemMessageModule) {
        return (SystemMessageContract.View) Preconditions.checkNotNull(systemMessageModule.provideSystemMessageView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
