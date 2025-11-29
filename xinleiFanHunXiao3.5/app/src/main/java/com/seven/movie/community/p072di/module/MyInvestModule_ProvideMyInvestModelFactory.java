package com.seven.movie.community.p072di.module;

import com.seven.movie.community.mvp.contract.MyInvestContract;
import com.seven.movie.community.mvp.model.MyInvestModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.di.module.MyInvestModule_ProvideMyInvestModelFactory */
/* loaded from: classes11.dex */
public final class MyInvestModule_ProvideMyInvestModelFactory implements Factory<MyInvestContract.Model> {
    private final Provider<MyInvestModel> modelProvider;
    private final MyInvestModule module;

    public MyInvestModule_ProvideMyInvestModelFactory(MyInvestModule myInvestModule, Provider<MyInvestModel> provider) {
        this.module = myInvestModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public MyInvestContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static MyInvestContract.Model provideInstance(MyInvestModule myInvestModule, Provider<MyInvestModel> provider) {
        return proxyProvideMyInvestModel(myInvestModule, provider.get());
    }

    public static MyInvestModule_ProvideMyInvestModelFactory create(MyInvestModule myInvestModule, Provider<MyInvestModel> provider) {
        return new MyInvestModule_ProvideMyInvestModelFactory(myInvestModule, provider);
    }

    public static MyInvestContract.Model proxyProvideMyInvestModel(MyInvestModule myInvestModule, MyInvestModel myInvestModel) {
        return (MyInvestContract.Model) Preconditions.checkNotNull(myInvestModule.provideMyInvestModel(myInvestModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
