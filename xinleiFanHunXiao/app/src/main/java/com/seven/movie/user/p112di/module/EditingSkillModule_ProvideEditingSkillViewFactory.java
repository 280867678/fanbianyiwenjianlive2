package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.EditingSkillContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.EditingSkillModule_ProvideEditingSkillViewFactory */
/* loaded from: classes6.dex */
public final class EditingSkillModule_ProvideEditingSkillViewFactory implements Factory<EditingSkillContract.View> {
    private final EditingSkillModule module;

    public EditingSkillModule_ProvideEditingSkillViewFactory(EditingSkillModule editingSkillModule) {
        this.module = editingSkillModule;
    }

    @Override // javax.inject.Provider
    public EditingSkillContract.View get() {
        return provideInstance(this.module);
    }

    public static EditingSkillContract.View provideInstance(EditingSkillModule editingSkillModule) {
        return proxyProvideEditingSkillView(editingSkillModule);
    }

    public static EditingSkillModule_ProvideEditingSkillViewFactory create(EditingSkillModule editingSkillModule) {
        return new EditingSkillModule_ProvideEditingSkillViewFactory(editingSkillModule);
    }

    public static EditingSkillContract.View proxyProvideEditingSkillView(EditingSkillModule editingSkillModule) {
        return (EditingSkillContract.View) Preconditions.checkNotNull(editingSkillModule.provideEditingSkillView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
