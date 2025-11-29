package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class EditingToolsModel_Factory implements Factory<EditingToolsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public EditingToolsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public EditingToolsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static EditingToolsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        EditingToolsModel editingToolsModel = new EditingToolsModel(provider.get());
        EditingToolsModel_MembersInjector.injectMGson(editingToolsModel, provider2.get());
        EditingToolsModel_MembersInjector.injectMApplication(editingToolsModel, provider3.get());
        return editingToolsModel;
    }

    public static EditingToolsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new EditingToolsModel_Factory(provider, provider2, provider3);
    }

    public static EditingToolsModel newEditingToolsModel(IRepositoryManager iRepositoryManager) {
        return new EditingToolsModel(iRepositoryManager);
    }
}
