package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.ForgetPasswordModule_ProvideForgetPasswordViewFactory */
/* loaded from: classes6.dex */
public final class ForgetPasswordModule_ProvideForgetPasswordViewFactory implements Factory<ForgetPasswordContract.View> {
    private final ForgetPasswordModule module;

    public ForgetPasswordModule_ProvideForgetPasswordViewFactory(ForgetPasswordModule forgetPasswordModule) {
        this.module = forgetPasswordModule;
    }

    @Override // javax.inject.Provider
    public ForgetPasswordContract.View get() {
        return provideInstance(this.module);
    }

    public static ForgetPasswordContract.View provideInstance(ForgetPasswordModule forgetPasswordModule) {
        return proxyProvideForgetPasswordView(forgetPasswordModule);
    }

    public static ForgetPasswordModule_ProvideForgetPasswordViewFactory create(ForgetPasswordModule forgetPasswordModule) {
        return new ForgetPasswordModule_ProvideForgetPasswordViewFactory(forgetPasswordModule);
    }

    public static ForgetPasswordContract.View proxyProvideForgetPasswordView(ForgetPasswordModule forgetPasswordModule) {
        return (ForgetPasswordContract.View) Preconditions.checkNotNull(forgetPasswordModule.provideForgetPasswordView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
