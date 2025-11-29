package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.NotExistPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.NotExistActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class NotExistActivity_MembersInjector implements MembersInjector<NotExistActivity> {
    private final Provider<NotExistPresenter> mPresenterProvider;

    public NotExistActivity_MembersInjector(Provider<NotExistPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<NotExistActivity> create(Provider<NotExistPresenter> provider) {
        return new NotExistActivity_MembersInjector(provider);
    }

    public void injectMembers(NotExistActivity notExistActivity) {
        BaseActivity_MembersInjector.injectMPresenter(notExistActivity, this.mPresenterProvider.get());
    }
}
