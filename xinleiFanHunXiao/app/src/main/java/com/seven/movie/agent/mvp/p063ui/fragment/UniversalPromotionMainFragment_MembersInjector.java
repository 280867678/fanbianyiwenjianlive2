package com.seven.movie.agent.mvp.p063ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.agent.mvp.presenter.UniversalPromotionMainPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.UniversalPromotionMainFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class UniversalPromotionMainFragment_MembersInjector implements MembersInjector<UniversalPromotionMainFragment> {
    private final Provider<UniversalPromotionMainPresenter> mPresenterProvider;

    public UniversalPromotionMainFragment_MembersInjector(Provider<UniversalPromotionMainPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UniversalPromotionMainFragment> create(Provider<UniversalPromotionMainPresenter> provider) {
        return new UniversalPromotionMainFragment_MembersInjector(provider);
    }

    public void injectMembers(UniversalPromotionMainFragment universalPromotionMainFragment) {
        BaseFragment_MembersInjector.injectMPresenter(universalPromotionMainFragment, this.mPresenterProvider.get());
    }
}
