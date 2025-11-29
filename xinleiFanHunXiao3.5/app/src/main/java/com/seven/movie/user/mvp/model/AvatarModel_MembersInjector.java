package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class AvatarModel_MembersInjector implements MembersInjector<AvatarModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public AvatarModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<AvatarModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new AvatarModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(AvatarModel avatarModel) {
        HBaseModel_MembersInjector.injectMGson(avatarModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(avatarModel, this.mApplicationProvider.get());
    }
}
