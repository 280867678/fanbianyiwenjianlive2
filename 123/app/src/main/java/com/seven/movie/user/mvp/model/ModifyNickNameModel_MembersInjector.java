package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ModifyNickNameModel_MembersInjector implements MembersInjector<ModifyNickNameModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ModifyNickNameModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ModifyNickNameModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ModifyNickNameModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ModifyNickNameModel modifyNickNameModel) {
        HBaseModel_MembersInjector.injectMGson(modifyNickNameModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(modifyNickNameModel, this.mApplicationProvider.get());
    }
}
