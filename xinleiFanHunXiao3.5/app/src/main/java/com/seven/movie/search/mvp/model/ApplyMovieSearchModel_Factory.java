package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class ApplyMovieSearchModel_Factory implements Factory<ApplyMovieSearchModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ApplyMovieSearchModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ApplyMovieSearchModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ApplyMovieSearchModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ApplyMovieSearchModel applyMovieSearchModel = new ApplyMovieSearchModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(applyMovieSearchModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(applyMovieSearchModel, provider3.get());
        ApplyMovieSearchModel_MembersInjector.injectMGson(applyMovieSearchModel, provider2.get());
        ApplyMovieSearchModel_MembersInjector.injectMApplication(applyMovieSearchModel, provider3.get());
        return applyMovieSearchModel;
    }

    public static ApplyMovieSearchModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ApplyMovieSearchModel_Factory(provider, provider2, provider3);
    }

    public static ApplyMovieSearchModel newApplyMovieSearchModel(IRepositoryManager iRepositoryManager) {
        return new ApplyMovieSearchModel(iRepositoryManager);
    }
}
