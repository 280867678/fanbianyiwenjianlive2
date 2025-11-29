package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class BindBankNewModel_Factory implements Factory<BindBankNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public BindBankNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public BindBankNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static BindBankNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        BindBankNewModel bindBankNewModel = new BindBankNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(bindBankNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(bindBankNewModel, provider3.get());
        return bindBankNewModel;
    }

    public static BindBankNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new BindBankNewModel_Factory(provider, provider2, provider3);
    }

    public static BindBankNewModel newBindBankNewModel(IRepositoryManager iRepositoryManager) {
        return new BindBankNewModel(iRepositoryManager);
    }
}
