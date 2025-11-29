package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.VipRightsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.VipRightsActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class VipRightsActivity_MembersInjector implements MembersInjector<VipRightsActivity> {
    private final Provider<VipRightsPresenter> mPresenterProvider;

    public VipRightsActivity_MembersInjector(Provider<VipRightsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<VipRightsActivity> create(Provider<VipRightsPresenter> provider) {
        return new VipRightsActivity_MembersInjector(provider);
    }

    public void injectMembers(VipRightsActivity vipRightsActivity) {
        BaseActivity_MembersInjector.injectMPresenter(vipRightsActivity, this.mPresenterProvider.get());
    }
}
