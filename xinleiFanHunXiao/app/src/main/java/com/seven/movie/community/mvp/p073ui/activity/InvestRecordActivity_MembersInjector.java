package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.InvestRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.InvestRecordActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class InvestRecordActivity_MembersInjector implements MembersInjector<InvestRecordActivity> {
    private final Provider<InvestRecordPresenter> mPresenterProvider;

    public InvestRecordActivity_MembersInjector(Provider<InvestRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<InvestRecordActivity> create(Provider<InvestRecordPresenter> provider) {
        return new InvestRecordActivity_MembersInjector(provider);
    }

    public void injectMembers(InvestRecordActivity investRecordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(investRecordActivity, this.mPresenterProvider.get());
    }
}
