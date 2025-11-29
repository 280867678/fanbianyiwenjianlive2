package com.seven.movie.live.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.live.mvp.presenter.ChargePayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ChargePayActivity_MembersInjector implements MembersInjector<ChargePayActivity> {
    private final Provider<ChargePayPresenter> mPresenterProvider;

    public ChargePayActivity_MembersInjector(Provider<ChargePayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChargePayActivity> create(Provider<ChargePayPresenter> provider) {
        return new ChargePayActivity_MembersInjector(provider);
    }

    public void injectMembers(ChargePayActivity chargePayActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargePayActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
