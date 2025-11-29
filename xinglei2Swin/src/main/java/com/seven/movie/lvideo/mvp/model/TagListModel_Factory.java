package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class TagListModel_Factory implements Factory<TagListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public TagListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public TagListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static TagListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel tagListModel = new TagListModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(tagListModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(tagListModel, (Application) provider3.get());
        return tagListModel;
    }

    public static TagListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new TagListModel_Factory(provider, provider2, provider3);
    }

    public static TagListModel newTagListModel(IRepositoryManager iRepositoryManager) {
        return new TagListModel(iRepositoryManager);
    }
}
