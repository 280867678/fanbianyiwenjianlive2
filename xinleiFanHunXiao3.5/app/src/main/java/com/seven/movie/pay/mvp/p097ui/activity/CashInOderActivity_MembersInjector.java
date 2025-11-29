package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.CashInOderPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.CashInOderActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class CashInOderActivity_MembersInjector implements MembersInjector<CashInOderActivity> {
    private final Provider<CashInOderPresenter> mPresenterProvider;

    public CashInOderActivity_MembersInjector(Provider<CashInOderPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CashInOderActivity> create(Provider<CashInOderPresenter> provider) {
        return new CashInOderActivity_MembersInjector(provider);
    }

    public void injectMembers(CashInOderActivity cashInOderActivity) {
        BaseActivity_MembersInjector.injectMPresenter(cashInOderActivity, this.mPresenterProvider.get());
    }
}
