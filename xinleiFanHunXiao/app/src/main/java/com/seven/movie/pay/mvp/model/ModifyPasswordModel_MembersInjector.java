package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class ModifyPasswordModel_MembersInjector implements MembersInjector<ModifyPasswordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ModifyPasswordModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ModifyPasswordModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ModifyPasswordModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ModifyPasswordModel modifyPasswordModel) {
        injectMGson(modifyPasswordModel, this.mGsonProvider.get());
        injectMApplication(modifyPasswordModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ModifyPasswordModel modifyPasswordModel, Gson gson) {
        modifyPasswordModel.mGson = gson;
    }

    public static void injectMApplication(ModifyPasswordModel modifyPasswordModel, Application application) {
        modifyPasswordModel.mApplication = application;
    }
}
