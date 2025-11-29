package com.seven.movie.user.mvp.p113ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.user.mvp.presenter.RedemptionCodePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity_MembersInjector */
/* loaded from: classes6.dex */
public final class RedemptionCodeActivity_MembersInjector implements MembersInjector<RedemptionCodeActivity> {
    private final Provider<RedemptionCodePresenter> mPresenterProvider;

    public RedemptionCodeActivity_MembersInjector(Provider<RedemptionCodePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<RedemptionCodeActivity> create(Provider<RedemptionCodePresenter> provider) {
        return new RedemptionCodeActivity_MembersInjector(provider);
    }

    public void injectMembers(RedemptionCodeActivity redemptionCodeActivity) {
        BaseActivity_MembersInjector.injectMPresenter(redemptionCodeActivity, this.mPresenterProvider.get());
    }
}
