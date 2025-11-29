package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.MakeMoneyPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MakeMoneyActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class MakeMoneyActivity_MembersInjector implements MembersInjector<MakeMoneyActivity> {
    private final Provider<MakeMoneyPresenter> mPresenterProvider;

    public MakeMoneyActivity_MembersInjector(Provider<MakeMoneyPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MakeMoneyActivity> create(Provider<MakeMoneyPresenter> provider) {
        return new MakeMoneyActivity_MembersInjector(provider);
    }

    public void injectMembers(MakeMoneyActivity makeMoneyActivity) {
        BaseActivity_MembersInjector.injectMPresenter(makeMoneyActivity, this.mPresenterProvider.get());
    }
}
