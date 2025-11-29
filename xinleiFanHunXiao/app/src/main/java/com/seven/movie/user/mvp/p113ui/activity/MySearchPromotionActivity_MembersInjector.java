package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.MySearchPromotionPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MySearchPromotionActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class MySearchPromotionActivity_MembersInjector implements MembersInjector<MySearchPromotionActivity> {
    private final Provider<MySearchPromotionPresenter> mPresenterProvider;

    public MySearchPromotionActivity_MembersInjector(Provider<MySearchPromotionPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MySearchPromotionActivity> create(Provider<MySearchPromotionPresenter> provider) {
        return new MySearchPromotionActivity_MembersInjector(provider);
    }

    public void injectMembers(MySearchPromotionActivity mySearchPromotionActivity) {
        BaseActivity_MembersInjector.injectMPresenter(mySearchPromotionActivity, this.mPresenterProvider.get());
    }
}
