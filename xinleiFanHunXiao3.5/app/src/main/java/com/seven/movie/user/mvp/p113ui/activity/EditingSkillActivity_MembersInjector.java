package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.EditingSkillPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.EditingSkillActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class EditingSkillActivity_MembersInjector implements MembersInjector<EditingSkillActivity> {
    private final Provider<EditingSkillPresenter> mPresenterProvider;

    public EditingSkillActivity_MembersInjector(Provider<EditingSkillPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<EditingSkillActivity> create(Provider<EditingSkillPresenter> provider) {
        return new EditingSkillActivity_MembersInjector(provider);
    }

    public void injectMembers(EditingSkillActivity editingSkillActivity) {
        BaseActivity_MembersInjector.injectMPresenter(editingSkillActivity, this.mPresenterProvider.get());
    }
}
