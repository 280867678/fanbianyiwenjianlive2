package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.UniversalPromotionMainNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.UniversalPromotionMainNewActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class UniversalPromotionMainNewActivity_MembersInjector implements MembersInjector<UniversalPromotionMainNewActivity> {
    private final Provider<UniversalPromotionMainNewPresenter> mPresenterProvider;

    public UniversalPromotionMainNewActivity_MembersInjector(Provider<UniversalPromotionMainNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UniversalPromotionMainNewActivity> create(Provider<UniversalPromotionMainNewPresenter> provider) {
        return new UniversalPromotionMainNewActivity_MembersInjector(provider);
    }

    public void injectMembers(UniversalPromotionMainNewActivity universalPromotionMainNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(universalPromotionMainNewActivity, this.mPresenterProvider.get());
    }
}
