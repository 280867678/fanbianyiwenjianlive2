package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVideoInfoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVideoInfoActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class LVideoInfoActivity_MembersInjector implements MembersInjector<LVideoInfoActivity> {
    private final Provider<LVideoInfoPresenter> mPresenterProvider;

    public LVideoInfoActivity_MembersInjector(Provider<LVideoInfoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVideoInfoActivity> create(Provider<LVideoInfoPresenter> provider) {
        return new LVideoInfoActivity_MembersInjector(provider);
    }

    public void injectMembers(LVideoInfoActivity lVideoInfoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(lVideoInfoActivity, this.mPresenterProvider.get());
    }
}
