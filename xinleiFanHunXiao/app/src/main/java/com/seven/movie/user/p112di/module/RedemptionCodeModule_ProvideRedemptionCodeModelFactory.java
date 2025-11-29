package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.RedemptionCodeContract;
import com.seven.movie.user.mvp.model.RedemptionCodeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.RedemptionCodeModule_ProvideRedemptionCodeModelFactory */
/* loaded from: classes6.dex */
public final class RedemptionCodeModule_ProvideRedemptionCodeModelFactory implements Factory<RedemptionCodeContract.Model> {
    private final Provider<RedemptionCodeModel> modelProvider;
    private final RedemptionCodeModule module;

    public RedemptionCodeModule_ProvideRedemptionCodeModelFactory(RedemptionCodeModule redemptionCodeModule, Provider<RedemptionCodeModel> provider) {
        this.module = redemptionCodeModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public RedemptionCodeContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static RedemptionCodeContract.Model provideInstance(RedemptionCodeModule redemptionCodeModule, Provider<RedemptionCodeModel> provider) {
        return proxyProvideRedemptionCodeModel(redemptionCodeModule, provider.get());
    }

    public static RedemptionCodeModule_ProvideRedemptionCodeModelFactory create(RedemptionCodeModule redemptionCodeModule, Provider<RedemptionCodeModel> provider) {
        return new RedemptionCodeModule_ProvideRedemptionCodeModelFactory(redemptionCodeModule, provider);
    }

    public static RedemptionCodeContract.Model proxyProvideRedemptionCodeModel(RedemptionCodeModule redemptionCodeModule, RedemptionCodeModel redemptionCodeModel) {
        return (RedemptionCodeContract.Model) Preconditions.checkNotNull(redemptionCodeModule.provideRedemptionCodeModel(redemptionCodeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
