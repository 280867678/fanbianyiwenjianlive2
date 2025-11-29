package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.LoginConfirmContract;
import com.seven.movie.user.mvp.model.LoginConfirmModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.LoginConfirmModule_ProvideLoginConfirmModelFactory */
/* loaded from: classes6.dex */
public final class LoginConfirmModule_ProvideLoginConfirmModelFactory implements Factory<LoginConfirmContract.Model> {
    private final Provider<LoginConfirmModel> modelProvider;
    private final LoginConfirmModule module;

    public LoginConfirmModule_ProvideLoginConfirmModelFactory(LoginConfirmModule loginConfirmModule, Provider<LoginConfirmModel> provider) {
        this.module = loginConfirmModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public LoginConfirmContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static LoginConfirmContract.Model provideInstance(LoginConfirmModule loginConfirmModule, Provider<LoginConfirmModel> provider) {
        return proxyProvideLoginConfirmModel(loginConfirmModule, provider.get());
    }

    public static LoginConfirmModule_ProvideLoginConfirmModelFactory create(LoginConfirmModule loginConfirmModule, Provider<LoginConfirmModel> provider) {
        return new LoginConfirmModule_ProvideLoginConfirmModelFactory(loginConfirmModule, provider);
    }

    public static LoginConfirmContract.Model proxyProvideLoginConfirmModel(LoginConfirmModule loginConfirmModule, LoginConfirmModel loginConfirmModel) {
        return (LoginConfirmContract.Model) Preconditions.checkNotNull(loginConfirmModule.provideLoginConfirmModel(loginConfirmModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
