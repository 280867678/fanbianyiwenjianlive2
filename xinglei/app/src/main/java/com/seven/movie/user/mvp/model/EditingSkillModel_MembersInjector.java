package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class EditingSkillModel_MembersInjector implements MembersInjector<EditingSkillModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public EditingSkillModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<EditingSkillModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new EditingSkillModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(EditingSkillModel editingSkillModel) {
        injectMGson(editingSkillModel, this.mGsonProvider.get());
        injectMApplication(editingSkillModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(EditingSkillModel editingSkillModel, Gson gson) {
        editingSkillModel.mGson = gson;
    }

    public static void injectMApplication(EditingSkillModel editingSkillModel, Application application) {
        editingSkillModel.mApplication = application;
    }
}
