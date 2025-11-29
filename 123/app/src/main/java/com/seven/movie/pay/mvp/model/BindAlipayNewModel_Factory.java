package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class BindAlipayNewModel_Factory implements Factory<BindAlipayNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public BindAlipayNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public BindAlipayNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static BindAlipayNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        BindAlipayNewModel bindAlipayNewModel = new BindAlipayNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(bindAlipayNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(bindAlipayNewModel, provider3.get());
        return bindAlipayNewModel;
    }

    public static BindAlipayNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new BindAlipayNewModel_Factory(provider, provider2, provider3);
    }

    public static BindAlipayNewModel newBindAlipayNewModel(IRepositoryManager iRepositoryManager) {
        return new BindAlipayNewModel(iRepositoryManager);
    }
}
