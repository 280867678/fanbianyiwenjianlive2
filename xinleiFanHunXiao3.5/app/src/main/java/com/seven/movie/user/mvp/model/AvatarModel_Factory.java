package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class AvatarModel_Factory implements Factory<AvatarModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AvatarModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AvatarModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AvatarModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        AvatarModel avatarModel = new AvatarModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(avatarModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(avatarModel, provider3.get());
        return avatarModel;
    }

    public static AvatarModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AvatarModel_Factory(provider, provider2, provider3);
    }

    public static AvatarModel newAvatarModel(IRepositoryManager iRepositoryManager) {
        return new AvatarModel(iRepositoryManager);
    }
}
