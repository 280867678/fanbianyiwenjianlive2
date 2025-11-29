package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class EditingSkillModel_Factory implements Factory<EditingSkillModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public EditingSkillModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public EditingSkillModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static EditingSkillModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        EditingSkillModel editingSkillModel = new EditingSkillModel(provider.get());
        EditingSkillModel_MembersInjector.injectMGson(editingSkillModel, provider2.get());
        EditingSkillModel_MembersInjector.injectMApplication(editingSkillModel, provider3.get());
        return editingSkillModel;
    }

    public static EditingSkillModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new EditingSkillModel_Factory(provider, provider2, provider3);
    }

    public static EditingSkillModel newEditingSkillModel(IRepositoryManager iRepositoryManager) {
        return new EditingSkillModel(iRepositoryManager);
    }
}
