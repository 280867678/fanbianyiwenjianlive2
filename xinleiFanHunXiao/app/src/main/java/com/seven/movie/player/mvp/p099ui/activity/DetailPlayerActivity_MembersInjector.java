package com.seven.movie.player.mvp.p099ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.player.mvp.presenter.DetailPlayerPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.player.mvp.ui.activity.DetailPlayerActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class DetailPlayerActivity_MembersInjector implements MembersInjector<DetailPlayerActivity> {
    private final Provider<DetailPlayerPresenter> mPresenterProvider;

    public DetailPlayerActivity_MembersInjector(Provider<DetailPlayerPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<DetailPlayerActivity> create(Provider<DetailPlayerPresenter> provider) {
        return new DetailPlayerActivity_MembersInjector(provider);
    }

    public void injectMembers(DetailPlayerActivity detailPlayerActivity) {
        BaseActivity_MembersInjector.injectMPresenter(detailPlayerActivity, this.mPresenterProvider.get());
    }
}
