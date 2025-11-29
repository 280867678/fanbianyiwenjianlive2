package com.seven.movie.smallweb.mvp.p105ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.smallweb.mvp.presenter.SmallWebPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.smallweb.mvp.ui.activity.SmallWebActivity_MembersInjector */
/* loaded from: classes3.dex */
public final class SmallWebActivity_MembersInjector implements MembersInjector<SmallWebActivity> {
    private final Provider<SmallWebPresenter> mPresenterProvider;

    public SmallWebActivity_MembersInjector(Provider<SmallWebPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SmallWebActivity> create(Provider<SmallWebPresenter> provider) {
        return new SmallWebActivity_MembersInjector(provider);
    }

    public void injectMembers(SmallWebActivity smallWebActivity) {
        BaseActivity_MembersInjector.injectMPresenter(smallWebActivity, this.mPresenterProvider.get());
    }
}
