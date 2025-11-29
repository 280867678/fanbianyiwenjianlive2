package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class MyApplyMovieMainModel_Factory implements Factory<MyApplyMovieMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyApplyMovieMainModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MyApplyMovieMainModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyApplyMovieMainModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MyApplyMovieMainModel myApplyMovieMainModel = new MyApplyMovieMainModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(myApplyMovieMainModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(myApplyMovieMainModel, provider3.get());
        MyApplyMovieMainModel_MembersInjector.injectMGson(myApplyMovieMainModel, provider2.get());
        MyApplyMovieMainModel_MembersInjector.injectMApplication(myApplyMovieMainModel, provider3.get());
        return myApplyMovieMainModel;
    }

    public static MyApplyMovieMainModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyApplyMovieMainModel_Factory(provider, provider2, provider3);
    }

    public static MyApplyMovieMainModel newMyApplyMovieMainModel(IRepositoryManager iRepositoryManager) {
        return new MyApplyMovieMainModel(iRepositoryManager);
    }
}
