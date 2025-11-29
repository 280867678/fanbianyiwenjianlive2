package com.seven.movie.player.mvp.p099ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.player.mvp.presenter.LocalPlayerPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.player.mvp.ui.activity.LocalPlayerActivity_MembersInjector */
/* loaded from: classes3.dex */
public final class LocalPlayerActivity_MembersInjector implements MembersInjector<LocalPlayerActivity> {
    private final Provider<LocalPlayerPresenter> mPresenterProvider;

    public LocalPlayerActivity_MembersInjector(Provider<LocalPlayerPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LocalPlayerActivity> create(Provider<LocalPlayerPresenter> provider) {
        return new LocalPlayerActivity_MembersInjector(provider);
    }

    public void injectMembers(LocalPlayerActivity localPlayerActivity) {
        BaseActivity_MembersInjector.injectMPresenter(localPlayerActivity, this.mPresenterProvider.get());
    }
}
