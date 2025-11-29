package com.seven.movie.live.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.live.mvp.presenter.ChargeSuccessOrderPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ChargeSuccessOrderActivity_MembersInjector implements MembersInjector<ChargeSuccessOrderActivity> {
    private final Provider<ChargeSuccessOrderPresenter> mPresenterProvider;

    public ChargeSuccessOrderActivity_MembersInjector(Provider<ChargeSuccessOrderPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChargeSuccessOrderActivity> create(Provider<ChargeSuccessOrderPresenter> provider) {
        return new ChargeSuccessOrderActivity_MembersInjector(provider);
    }

    public void injectMembers(ChargeSuccessOrderActivity chargeSuccessOrderActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargeSuccessOrderActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
