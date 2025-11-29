package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.EditingToolsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.EditingToolsModule_ProvideEditingToolsViewFactory */
/* loaded from: classes6.dex */
public final class EditingToolsModule_ProvideEditingToolsViewFactory implements Factory<EditingToolsContract.View> {
    private final EditingToolsModule module;

    public EditingToolsModule_ProvideEditingToolsViewFactory(EditingToolsModule editingToolsModule) {
        this.module = editingToolsModule;
    }

    @Override // javax.inject.Provider
    public EditingToolsContract.View get() {
        return provideInstance(this.module);
    }

    public static EditingToolsContract.View provideInstance(EditingToolsModule editingToolsModule) {
        return proxyProvideEditingToolsView(editingToolsModule);
    }

    public static EditingToolsModule_ProvideEditingToolsViewFactory create(EditingToolsModule editingToolsModule) {
        return new EditingToolsModule_ProvideEditingToolsViewFactory(editingToolsModule);
    }

    public static EditingToolsContract.View proxyProvideEditingToolsView(EditingToolsModule editingToolsModule) {
        return (EditingToolsContract.View) Preconditions.checkNotNull(editingToolsModule.provideEditingToolsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
