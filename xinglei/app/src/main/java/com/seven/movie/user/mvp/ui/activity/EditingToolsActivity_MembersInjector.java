package com.seven.movie.user.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.EditingToolsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class EditingToolsActivity_MembersInjector implements MembersInjector<EditingToolsActivity> {
    private final Provider<EditingToolsPresenter> mPresenterProvider;

    public EditingToolsActivity_MembersInjector(Provider<EditingToolsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<EditingToolsActivity> create(Provider<EditingToolsPresenter> provider) {
        return new EditingToolsActivity_MembersInjector(provider);
    }

    public void injectMembers(EditingToolsActivity editingToolsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(editingToolsActivity, this.mPresenterProvider.get());
    }
}
