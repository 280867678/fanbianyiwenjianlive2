package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UpInfoActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class UpInfoActivity_MembersInjector implements MembersInjector<UpInfoActivity> {
    private final Provider<UpInfoFragmentPresenter> mPresenterProvider;

    public UpInfoActivity_MembersInjector(Provider<UpInfoFragmentPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UpInfoActivity> create(Provider<UpInfoFragmentPresenter> provider) {
        return new UpInfoActivity_MembersInjector(provider);
    }

    public void injectMembers(UpInfoActivity upInfoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(upInfoActivity, this.mPresenterProvider.get());
    }
}
