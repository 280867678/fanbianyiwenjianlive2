package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SystemMessageContract;
import com.seven.movie.user.mvp.model.SystemMessageModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.SystemMessageModule_ProvideSystemMessageModelFactory */
/* loaded from: classes6.dex */
public final class SystemMessageModule_ProvideSystemMessageModelFactory implements Factory<SystemMessageContract.Model> {
    private final Provider<SystemMessageModel> modelProvider;
    private final SystemMessageModule module;

    public SystemMessageModule_ProvideSystemMessageModelFactory(SystemMessageModule systemMessageModule, Provider<SystemMessageModel> provider) {
        this.module = systemMessageModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SystemMessageContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SystemMessageContract.Model provideInstance(SystemMessageModule systemMessageModule, Provider<SystemMessageModel> provider) {
        return proxyProvideSystemMessageModel(systemMessageModule, provider.get());
    }

    public static SystemMessageModule_ProvideSystemMessageModelFactory create(SystemMessageModule systemMessageModule, Provider<SystemMessageModel> provider) {
        return new SystemMessageModule_ProvideSystemMessageModelFactory(systemMessageModule, provider);
    }

    public static SystemMessageContract.Model proxyProvideSystemMessageModel(SystemMessageModule systemMessageModule, SystemMessageModel systemMessageModel) {
        return (SystemMessageContract.Model) Preconditions.checkNotNull(systemMessageModule.provideSystemMessageModel(systemMessageModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
