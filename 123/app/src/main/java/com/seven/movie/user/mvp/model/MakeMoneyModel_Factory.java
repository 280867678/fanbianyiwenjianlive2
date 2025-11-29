package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MakeMoneyModel_Factory implements Factory<MakeMoneyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MakeMoneyModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MakeMoneyModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MakeMoneyModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MakeMoneyModel makeMoneyModel = new MakeMoneyModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(makeMoneyModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(makeMoneyModel, provider3.get());
        MakeMoneyModel_MembersInjector.injectMGson(makeMoneyModel, provider2.get());
        MakeMoneyModel_MembersInjector.injectMApplication(makeMoneyModel, provider3.get());
        return makeMoneyModel;
    }

    public static MakeMoneyModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MakeMoneyModel_Factory(provider, provider2, provider3);
    }

    public static MakeMoneyModel newMakeMoneyModel(IRepositoryManager iRepositoryManager) {
        return new MakeMoneyModel(iRepositoryManager);
    }
}
