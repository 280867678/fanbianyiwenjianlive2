package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.MypromotionPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MypromotionActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class MypromotionActivity_MembersInjector implements MembersInjector<MypromotionActivity> {
    private final Provider<MypromotionPresenter> mPresenterProvider;

    public MypromotionActivity_MembersInjector(Provider<MypromotionPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MypromotionActivity> create(Provider<MypromotionPresenter> provider) {
        return new MypromotionActivity_MembersInjector(provider);
    }

    public void injectMembers(MypromotionActivity mypromotionActivity) {
        BaseActivity_MembersInjector.injectMPresenter(mypromotionActivity, this.mPresenterProvider.get());
    }
}
