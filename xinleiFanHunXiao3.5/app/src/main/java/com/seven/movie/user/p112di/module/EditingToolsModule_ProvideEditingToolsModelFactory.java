package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.EditingToolsContract;
import com.seven.movie.user.mvp.model.EditingToolsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.EditingToolsModule_ProvideEditingToolsModelFactory */
/* loaded from: classes6.dex */
public final class EditingToolsModule_ProvideEditingToolsModelFactory implements Factory<EditingToolsContract.Model> {
    private final Provider<EditingToolsModel> modelProvider;
    private final EditingToolsModule module;

    public EditingToolsModule_ProvideEditingToolsModelFactory(EditingToolsModule editingToolsModule, Provider<EditingToolsModel> provider) {
        this.module = editingToolsModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public EditingToolsContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static EditingToolsContract.Model provideInstance(EditingToolsModule editingToolsModule, Provider<EditingToolsModel> provider) {
        return proxyProvideEditingToolsModel(editingToolsModule, provider.get());
    }

    public static EditingToolsModule_ProvideEditingToolsModelFactory create(EditingToolsModule editingToolsModule, Provider<EditingToolsModel> provider) {
        return new EditingToolsModule_ProvideEditingToolsModelFactory(editingToolsModule, provider);
    }

    public static EditingToolsContract.Model proxyProvideEditingToolsModel(EditingToolsModule editingToolsModule, EditingToolsModel editingToolsModel) {
        return (EditingToolsContract.Model) Preconditions.checkNotNull(editingToolsModule.provideEditingToolsModel(editingToolsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
