package com.seven.movie.community.di.module;

import com.seven.movie.community.mvp.contract.InvestRecordContract$Model;
import com.seven.movie.community.mvp.model.InvestRecordModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class InvestRecordModule_ProvideInvestRecordModelFactory implements Factory<InvestRecordContract$Model> {
    private final Provider<InvestRecordModel> modelProvider;
    private final InvestRecordModule module;

    public InvestRecordModule_ProvideInvestRecordModelFactory(InvestRecordModule investRecordModule, Provider<InvestRecordModel> provider) {
        this.module = investRecordModule;
        this.modelProvider = provider;
    }

    public InvestRecordContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static InvestRecordContract$Model provideInstance(InvestRecordModule investRecordModule, Provider<InvestRecordModel> provider) {
        return proxyProvideInvestRecordModel(investRecordModule, (InvestRecordModel) provider.get());
    }

    public static InvestRecordModule_ProvideInvestRecordModelFactory create(InvestRecordModule investRecordModule, Provider<InvestRecordModel> provider) {
        return new InvestRecordModule_ProvideInvestRecordModelFactory(investRecordModule, provider);
    }

    public static InvestRecordContract$Model proxyProvideInvestRecordModel(InvestRecordModule investRecordModule, InvestRecordModel investRecordModel) {
        return (InvestRecordContract$Model) Preconditions.checkNotNull(investRecordModule.provideInvestRecordModel(investRecordModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
