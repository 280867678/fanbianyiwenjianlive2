package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.SelectPicPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class SelectPicActivity_MembersInjector implements MembersInjector<SelectPicActivity> {
    private final Provider<SelectPicPresenter> mPresenterProvider;

    public SelectPicActivity_MembersInjector(Provider<SelectPicPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SelectPicActivity> create(Provider<SelectPicPresenter> provider) {
        return new SelectPicActivity_MembersInjector(provider);
    }

    public void injectMembers(SelectPicActivity selectPicActivity) {
        BaseActivity_MembersInjector.injectMPresenter(selectPicActivity, this.mPresenterProvider.get());
    }
}
