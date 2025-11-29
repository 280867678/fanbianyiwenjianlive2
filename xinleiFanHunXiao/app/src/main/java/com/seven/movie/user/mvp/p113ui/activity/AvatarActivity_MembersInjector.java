package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.AvatarPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AvatarActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class AvatarActivity_MembersInjector implements MembersInjector<AvatarActivity> {
    private final Provider<AvatarPresenter> mPresenterProvider;

    public AvatarActivity_MembersInjector(Provider<AvatarPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<AvatarActivity> create(Provider<AvatarPresenter> provider) {
        return new AvatarActivity_MembersInjector(provider);
    }

    public void injectMembers(AvatarActivity avatarActivity) {
        BaseActivity_MembersInjector.injectMPresenter(avatarActivity, this.mPresenterProvider.get());
    }
}
