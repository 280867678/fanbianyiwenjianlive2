package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class EditingToolsModel_MembersInjector implements MembersInjector<EditingToolsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public EditingToolsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<EditingToolsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new EditingToolsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(EditingToolsModel editingToolsModel) {
        injectMGson(editingToolsModel, this.mGsonProvider.get());
        injectMApplication(editingToolsModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(EditingToolsModel editingToolsModel, Gson gson) {
        editingToolsModel.mGson = gson;
    }

    public static void injectMApplication(EditingToolsModel editingToolsModel, Application application) {
        editingToolsModel.mApplication = application;
    }
}
