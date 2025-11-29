package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.PromotionVipPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.PromotionVipFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class PromotionVipFragment_MembersInjector implements MembersInjector<PromotionVipFragment> {
    private final Provider<PromotionVipPresenter> mPresenterProvider;

    public PromotionVipFragment_MembersInjector(Provider<PromotionVipPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<PromotionVipFragment> create(Provider<PromotionVipPresenter> provider) {
        return new PromotionVipFragment_MembersInjector(provider);
    }

    public void injectMembers(PromotionVipFragment promotionVipFragment) {
        BaseFragment_MembersInjector.injectMPresenter(promotionVipFragment, this.mPresenterProvider.get());
    }
}
