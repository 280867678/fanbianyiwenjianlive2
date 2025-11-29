package com.seven.movie.user.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.InvitationCodePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class InvitationCodeActivity_MembersInjector implements MembersInjector<InvitationCodeActivity> {
    private final Provider<InvitationCodePresenter> mPresenterProvider;

    public InvitationCodeActivity_MembersInjector(Provider<InvitationCodePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<InvitationCodeActivity> create(Provider<InvitationCodePresenter> provider) {
        return new InvitationCodeActivity_MembersInjector(provider);
    }

    public void injectMembers(InvitationCodeActivity invitationCodeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(invitationCodeActivity, this.mPresenterProvider.get());
    }
}
