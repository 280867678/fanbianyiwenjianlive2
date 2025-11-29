package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import com.seven.movie.user.mvp.model.ForgetPasswordModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.ForgetPasswordModule_ProvideForgetPasswordModelFactory */
/* loaded from: classes6.dex */
public final class ForgetPasswordModule_ProvideForgetPasswordModelFactory implements Factory<ForgetPasswordContract.Model> {
    private final Provider<ForgetPasswordModel> modelProvider;
    private final ForgetPasswordModule module;

    public ForgetPasswordModule_ProvideForgetPasswordModelFactory(ForgetPasswordModule forgetPasswordModule, Provider<ForgetPasswordModel> provider) {
        this.module = forgetPasswordModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ForgetPasswordContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ForgetPasswordContract.Model provideInstance(ForgetPasswordModule forgetPasswordModule, Provider<ForgetPasswordModel> provider) {
        return proxyProvideForgetPasswordModel(forgetPasswordModule, provider.get());
    }

    public static ForgetPasswordModule_ProvideForgetPasswordModelFactory create(ForgetPasswordModule forgetPasswordModule, Provider<ForgetPasswordModel> provider) {
        return new ForgetPasswordModule_ProvideForgetPasswordModelFactory(forgetPasswordModule, provider);
    }

    public static ForgetPasswordContract.Model proxyProvideForgetPasswordModel(ForgetPasswordModule forgetPasswordModule, ForgetPasswordModel forgetPasswordModel) {
        return (ForgetPasswordContract.Model) Preconditions.checkNotNull(forgetPasswordModule.provideForgetPasswordModel(forgetPasswordModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
