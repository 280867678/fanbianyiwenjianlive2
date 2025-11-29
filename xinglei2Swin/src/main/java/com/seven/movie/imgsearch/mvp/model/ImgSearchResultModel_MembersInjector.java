package com.seven.movie.imgsearch.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ImgSearchResultModel_MembersInjector implements MembersInjector<ImgSearchResultModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ImgSearchResultModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ImgSearchResultModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ImgSearchResultModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ImgSearchResultModel imgSearchResultModel) {
        HBaseModel_MembersInjector.injectMGson(imgSearchResultModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(imgSearchResultModel, (Application) this.mApplicationProvider.get());
        injectMGson(imgSearchResultModel, (Gson) this.mGsonProvider.get());
        injectMApplication(imgSearchResultModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(ImgSearchResultModel imgSearchResultModel, Gson gson) {
        imgSearchResultModel.mGson = gson;
    }

    public static void injectMApplication(ImgSearchResultModel imgSearchResultModel, Application application) {
        imgSearchResultModel.mApplication = application;
    }
}
