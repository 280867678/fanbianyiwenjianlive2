package com.seven.movie.imgsearch.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes13.dex */
public final class ImgSearchResultModel_Factory implements Factory<ImgSearchResultModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ImgSearchResultModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ImgSearchResultModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ImgSearchResultModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ImgSearchResultModel imgSearchResultModel = new ImgSearchResultModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(imgSearchResultModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(imgSearchResultModel, provider3.get());
        ImgSearchResultModel_MembersInjector.injectMGson(imgSearchResultModel, provider2.get());
        ImgSearchResultModel_MembersInjector.injectMApplication(imgSearchResultModel, provider3.get());
        return imgSearchResultModel;
    }

    public static ImgSearchResultModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ImgSearchResultModel_Factory(provider, provider2, provider3);
    }

    public static ImgSearchResultModel newImgSearchResultModel(IRepositoryManager iRepositoryManager) {
        return new ImgSearchResultModel(iRepositoryManager);
    }
}
