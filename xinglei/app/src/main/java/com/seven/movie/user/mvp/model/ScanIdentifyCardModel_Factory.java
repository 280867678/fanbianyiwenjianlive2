package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ScanIdentifyCardModel_Factory implements Factory<ScanIdentifyCardModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ScanIdentifyCardModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ScanIdentifyCardModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ScanIdentifyCardModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ScanIdentifyCardModel scanIdentifyCardModel = new ScanIdentifyCardModel(provider.get());
        ScanIdentifyCardModel_MembersInjector.injectMGson(scanIdentifyCardModel, provider2.get());
        ScanIdentifyCardModel_MembersInjector.injectMApplication(scanIdentifyCardModel, provider3.get());
        return scanIdentifyCardModel;
    }

    public static ScanIdentifyCardModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ScanIdentifyCardModel_Factory(provider, provider2, provider3);
    }

    public static ScanIdentifyCardModel newScanIdentifyCardModel(IRepositoryManager iRepositoryManager) {
        return new ScanIdentifyCardModel(iRepositoryManager);
    }
}
