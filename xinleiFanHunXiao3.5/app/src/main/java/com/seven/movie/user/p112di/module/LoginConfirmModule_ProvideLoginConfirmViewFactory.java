package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.LoginConfirmContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.LoginConfirmModule_ProvideLoginConfirmViewFactory */
/* loaded from: classes6.dex */
public final class LoginConfirmModule_ProvideLoginConfirmViewFactory implements Factory<LoginConfirmContract.View> {
    private final LoginConfirmModule module;

    public LoginConfirmModule_ProvideLoginConfirmViewFactory(LoginConfirmModule loginConfirmModule) {
        this.module = loginConfirmModule;
    }

    @Override // javax.inject.Provider
    public LoginConfirmContract.View get() {
        return provideInstance(this.module);
    }

    public static LoginConfirmContract.View provideInstance(LoginConfirmModule loginConfirmModule) {
        return proxyProvideLoginConfirmView(loginConfirmModule);
    }

    public static LoginConfirmModule_ProvideLoginConfirmViewFactory create(LoginConfirmModule loginConfirmModule) {
        return new LoginConfirmModule_ProvideLoginConfirmViewFactory(loginConfirmModule);
    }

    public static LoginConfirmContract.View proxyProvideLoginConfirmView(LoginConfirmModule loginConfirmModule) {
        return (LoginConfirmContract.View) Preconditions.checkNotNull(loginConfirmModule.provideLoginConfirmView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
