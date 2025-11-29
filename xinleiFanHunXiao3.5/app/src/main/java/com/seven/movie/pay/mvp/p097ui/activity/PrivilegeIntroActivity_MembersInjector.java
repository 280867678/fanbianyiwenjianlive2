package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.PrivilegeIntroPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.PrivilegeIntroActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class PrivilegeIntroActivity_MembersInjector implements MembersInjector<PrivilegeIntroActivity> {
    private final Provider<PrivilegeIntroPresenter> mPresenterProvider;

    public PrivilegeIntroActivity_MembersInjector(Provider<PrivilegeIntroPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PrivilegeIntroActivity> create(Provider<PrivilegeIntroPresenter> provider) {
        return new PrivilegeIntroActivity_MembersInjector(provider);
    }

    public void injectMembers(PrivilegeIntroActivity privilegeIntroActivity) {
        BaseActivity_MembersInjector.injectMPresenter(privilegeIntroActivity, this.mPresenterProvider.get());
    }
}
