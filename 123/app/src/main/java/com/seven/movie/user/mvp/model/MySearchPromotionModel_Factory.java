package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MySearchPromotionModel_Factory implements Factory<MySearchPromotionModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MySearchPromotionModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MySearchPromotionModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MySearchPromotionModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MySearchPromotionModel mySearchPromotionModel = new MySearchPromotionModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(mySearchPromotionModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(mySearchPromotionModel, provider3.get());
        MySearchPromotionModel_MembersInjector.injectMGson(mySearchPromotionModel, provider2.get());
        MySearchPromotionModel_MembersInjector.injectMApplication(mySearchPromotionModel, provider3.get());
        return mySearchPromotionModel;
    }

    public static MySearchPromotionModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MySearchPromotionModel_Factory(provider, provider2, provider3);
    }

    public static MySearchPromotionModel newMySearchPromotionModel(IRepositoryManager iRepositoryManager) {
        return new MySearchPromotionModel(iRepositoryManager);
    }
}
