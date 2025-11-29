package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class SvPlayerModel_Factory implements Factory<SvPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SvPlayerModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SvPlayerModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SvPlayerModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SvPlayerModel svPlayerModel = new SvPlayerModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(svPlayerModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(svPlayerModel, provider3.get());
        return svPlayerModel;
    }

    public static SvPlayerModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SvPlayerModel_Factory(provider, provider2, provider3);
    }

    public static SvPlayerModel newSvPlayerModel(IRepositoryManager iRepositoryManager) {
        return new SvPlayerModel(iRepositoryManager);
    }
}
