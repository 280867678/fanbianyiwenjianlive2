package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ScanLoginModel_Factory implements Factory<ScanLoginModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ScanLoginModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ScanLoginModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ScanLoginModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ScanLoginModel scanLoginModel = new ScanLoginModel(provider.get());
        ScanLoginModel_MembersInjector.injectMGson(scanLoginModel, provider2.get());
        ScanLoginModel_MembersInjector.injectMApplication(scanLoginModel, provider3.get());
        return scanLoginModel;
    }

    public static ScanLoginModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ScanLoginModel_Factory(provider, provider2, provider3);
    }

    public static ScanLoginModel newScanLoginModel(IRepositoryManager iRepositoryManager) {
        return new ScanLoginModel(iRepositoryManager);
    }
}
