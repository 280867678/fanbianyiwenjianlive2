package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.InvestRecordContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.community.di.module.InvestRecordModule_ProvideInvestRecordViewFactory */
/* loaded from: classes11.dex */
public final class InvestRecordModule_ProvideInvestRecordViewFactory implements Factory<InvestRecordContract.View> {
    private final InvestRecordModule module;

    public InvestRecordModule_ProvideInvestRecordViewFactory(InvestRecordModule investRecordModule) {
        this.module = investRecordModule;
    }

    @Override // javax.inject.Provider
    public InvestRecordContract.View get() {
        return provideInstance(this.module);
    }

    public static InvestRecordContract.View provideInstance(InvestRecordModule investRecordModule) {
        return proxyProvideInvestRecordView(investRecordModule);
    }

    public static InvestRecordModule_ProvideInvestRecordViewFactory create(InvestRecordModule investRecordModule) {
        return new InvestRecordModule_ProvideInvestRecordViewFactory(investRecordModule);
    }

    public static InvestRecordContract.View proxyProvideInvestRecordView(InvestRecordModule investRecordModule) {
        return (InvestRecordContract.View) Preconditions.checkNotNull(investRecordModule.provideInvestRecordView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
