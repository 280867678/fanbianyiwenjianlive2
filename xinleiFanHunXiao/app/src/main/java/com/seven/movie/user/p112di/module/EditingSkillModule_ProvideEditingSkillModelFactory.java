package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.EditingSkillContract;
import com.seven.movie.user.mvp.model.EditingSkillModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.EditingSkillModule_ProvideEditingSkillModelFactory */
/* loaded from: classes6.dex */
public final class EditingSkillModule_ProvideEditingSkillModelFactory implements Factory<EditingSkillContract.Model> {
    private final Provider<EditingSkillModel> modelProvider;
    private final EditingSkillModule module;

    public EditingSkillModule_ProvideEditingSkillModelFactory(EditingSkillModule editingSkillModule, Provider<EditingSkillModel> provider) {
        this.module = editingSkillModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public EditingSkillContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static EditingSkillContract.Model provideInstance(EditingSkillModule editingSkillModule, Provider<EditingSkillModel> provider) {
        return proxyProvideEditingSkillModel(editingSkillModule, provider.get());
    }

    public static EditingSkillModule_ProvideEditingSkillModelFactory create(EditingSkillModule editingSkillModule, Provider<EditingSkillModel> provider) {
        return new EditingSkillModule_ProvideEditingSkillModelFactory(editingSkillModule, provider);
    }

    public static EditingSkillContract.Model proxyProvideEditingSkillModel(EditingSkillModule editingSkillModule, EditingSkillModel editingSkillModel) {
        return (EditingSkillContract.Model) Preconditions.checkNotNull(editingSkillModule.provideEditingSkillModel(editingSkillModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
