package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.ModifyPasswordActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class ModifyPasswordActivity_MembersInjector implements MembersInjector<ModifyPasswordActivity> {
    private final Provider<ModifyPasswordPresenter> mPresenterProvider;

    public ModifyPasswordActivity_MembersInjector(Provider<ModifyPasswordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ModifyPasswordActivity> create(Provider<ModifyPasswordPresenter> provider) {
        return new ModifyPasswordActivity_MembersInjector(provider);
    }

    public void injectMembers(ModifyPasswordActivity modifyPasswordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(modifyPasswordActivity, this.mPresenterProvider.get());
    }
}
