package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.PromotionVipNew1Fragment_MembersInjector */
/* loaded from: classes6.dex */
public final class PromotionVipNew1Fragment_MembersInjector implements MembersInjector<PromotionVipNew1Fragment> {
    private final Provider<PromotionVipNew1Presenter> mPresenterProvider;

    public PromotionVipNew1Fragment_MembersInjector(Provider<PromotionVipNew1Presenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionVipNew1Fragment> create(Provider<PromotionVipNew1Presenter> provider) {
        return new PromotionVipNew1Fragment_MembersInjector(provider);
    }

    public void injectMembers(PromotionVipNew1Fragment promotionVipNew1Fragment) {
        BaseFragment_MembersInjector.injectMPresenter(promotionVipNew1Fragment, this.mPresenterProvider.get());
    }
}
