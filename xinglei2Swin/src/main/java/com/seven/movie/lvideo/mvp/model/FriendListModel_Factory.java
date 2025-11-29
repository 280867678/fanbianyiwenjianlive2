package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class FriendListModel_Factory implements Factory<FriendListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FriendListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public FriendListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FriendListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel friendListModel = new FriendListModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(friendListModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(friendListModel, (Application) provider3.get());
        return friendListModel;
    }

    public static FriendListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FriendListModel_Factory(provider, provider2, provider3);
    }

    public static FriendListModel newFriendListModel(IRepositoryManager iRepositoryManager) {
        return new FriendListModel(iRepositoryManager);
    }
}
