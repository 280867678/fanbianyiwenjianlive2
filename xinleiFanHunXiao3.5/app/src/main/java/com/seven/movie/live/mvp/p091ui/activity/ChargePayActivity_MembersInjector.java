package com.seven.movie.live.mvp.p091ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.live.mvp.presenter.ChargePayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.live.mvp.ui.activity.ChargePayActivity_MembersInjector */
/* loaded from: classes13.dex */
public final class ChargePayActivity_MembersInjector implements MembersInjector<ChargePayActivity> {
    private final Provider<ChargePayPresenter> mPresenterProvider;

    public ChargePayActivity_MembersInjector(Provider<ChargePayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChargePayActivity> create(Provider<ChargePayPresenter> provider) {
        return new ChargePayActivity_MembersInjector(provider);
    }

    public void injectMembers(ChargePayActivity chargePayActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargePayActivity, this.mPresenterProvider.get());
    }
}
