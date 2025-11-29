package com.seven.movie.share.p102di.module;

import com.seven.movie.share.mvp.contract.PayHelperContract;
import com.seven.movie.share.mvp.model.PayHelperModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.share.di.module.PayHelperModule_ProvidePayHelperModelFactory */
/* loaded from: classes3.dex */
public final class PayHelperModule_ProvidePayHelperModelFactory implements Factory<PayHelperContract.Model> {
    private final Provider<PayHelperModel> modelProvider;
    private final PayHelperModule module;

    public PayHelperModule_ProvidePayHelperModelFactory(PayHelperModule payHelperModule, Provider<PayHelperModel> provider) {
        this.module = payHelperModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PayHelperContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PayHelperContract.Model provideInstance(PayHelperModule payHelperModule, Provider<PayHelperModel> provider) {
        return proxyProvidePayHelperModel(payHelperModule, provider.get());
    }

    public static PayHelperModule_ProvidePayHelperModelFactory create(PayHelperModule payHelperModule, Provider<PayHelperModel> provider) {
        return new PayHelperModule_ProvidePayHelperModelFactory(payHelperModule, provider);
    }

    public static PayHelperContract.Model proxyProvidePayHelperModel(PayHelperModule payHelperModule, PayHelperModel payHelperModel) {
        return (PayHelperContract.Model) Preconditions.checkNotNull(payHelperModule.providePayHelperModel(payHelperModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
