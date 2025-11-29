package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.ShareAccessPrivilegePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class ShareAccessPrivilegeActivity_MembersInjector implements MembersInjector<ShareAccessPrivilegeActivity> {
    private final Provider<ShareAccessPrivilegePresenter> mPresenterProvider;

    public ShareAccessPrivilegeActivity_MembersInjector(Provider<ShareAccessPrivilegePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ShareAccessPrivilegeActivity> create(Provider<ShareAccessPrivilegePresenter> provider) {
        return new ShareAccessPrivilegeActivity_MembersInjector(provider);
    }

    public void injectMembers(ShareAccessPrivilegeActivity shareAccessPrivilegeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(shareAccessPrivilegeActivity, this.mPresenterProvider.get());
    }
}
