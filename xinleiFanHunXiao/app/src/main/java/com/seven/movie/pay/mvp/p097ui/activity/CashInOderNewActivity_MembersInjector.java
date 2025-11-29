package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.CashInOderNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.CashInOderNewActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class CashInOderNewActivity_MembersInjector implements MembersInjector<CashInOderNewActivity> {
    private final Provider<CashInOderNewPresenter> mPresenterProvider;

    public CashInOderNewActivity_MembersInjector(Provider<CashInOderNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CashInOderNewActivity> create(Provider<CashInOderNewPresenter> provider) {
        return new CashInOderNewActivity_MembersInjector(provider);
    }

    public void injectMembers(CashInOderNewActivity cashInOderNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(cashInOderNewActivity, this.mPresenterProvider.get());
    }
}
