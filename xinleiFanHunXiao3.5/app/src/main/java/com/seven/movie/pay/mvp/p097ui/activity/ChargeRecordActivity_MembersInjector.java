package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.ChargeRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class ChargeRecordActivity_MembersInjector implements MembersInjector<ChargeRecordActivity> {
    private final Provider<ChargeRecordPresenter> mPresenterProvider;

    public ChargeRecordActivity_MembersInjector(Provider<ChargeRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ChargeRecordActivity> create(Provider<ChargeRecordPresenter> provider) {
        return new ChargeRecordActivity_MembersInjector(provider);
    }

    public void injectMembers(ChargeRecordActivity chargeRecordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chargeRecordActivity, this.mPresenterProvider.get());
    }
}
