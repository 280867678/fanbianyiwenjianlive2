package com.seven.movie.live.mvp.p091ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.live.mvp.presenter.ChargeSuccessOrderPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.live.mvp.ui.activity.ChargeSuccessOrderActivity_MembersInjector */
/* loaded from: classes13.dex */
public final class ChargeSuccessOrderActivity_MembersInjector implements MembersInjector<ChargeSuccessOrderActivity> {
    private final Provider<ChargeSuccessOrderPresenter> mPresenterProvider;

    public ChargeSuccessOrderActivity_MembersInjector(Provider<ChargeSuccessOrderPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChargeSuccessOrderActivity> create(Provider<ChargeSuccessOrderPresenter> provider) {
        return new ChargeSuccessOrderActivity_MembersInjector(provider);
    }

    public void injectMembers(ChargeSuccessOrderActivity chargeSuccessOrderActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargeSuccessOrderActivity, this.mPresenterProvider.get());
    }
}
