package com.seven.movie.pay.mvp.p097ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.pay.mvp.presenter.LoufengPayPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.LoufengPayActivity_MembersInjector */
/* loaded from: classes2.dex */
public final class LoufengPayActivity_MembersInjector implements MembersInjector<LoufengPayActivity> {
    private final Provider<LoufengPayPresenter> mPresenterProvider;

    public LoufengPayActivity_MembersInjector(Provider<LoufengPayPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LoufengPayActivity> create(Provider<LoufengPayPresenter> provider) {
        return new LoufengPayActivity_MembersInjector(provider);
    }

    public void injectMembers(LoufengPayActivity loufengPayActivity) {
        BaseActivity_MembersInjector.injectMPresenter(loufengPayActivity, this.mPresenterProvider.get());
    }
}
