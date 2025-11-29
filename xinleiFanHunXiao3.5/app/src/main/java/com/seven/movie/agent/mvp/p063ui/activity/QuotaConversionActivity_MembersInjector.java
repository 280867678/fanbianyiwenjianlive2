package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.QuotaConversionActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class QuotaConversionActivity_MembersInjector implements MembersInjector<QuotaConversionActivity> {
    private final Provider<QuotaConversionPresenter> mPresenterProvider;

    public QuotaConversionActivity_MembersInjector(Provider<QuotaConversionPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<QuotaConversionActivity> create(Provider<QuotaConversionPresenter> provider) {
        return new QuotaConversionActivity_MembersInjector(provider);
    }

    public void injectMembers(QuotaConversionActivity quotaConversionActivity) {
        BaseActivity_MembersInjector.injectMPresenter(quotaConversionActivity, this.mPresenterProvider.get());
    }
}
