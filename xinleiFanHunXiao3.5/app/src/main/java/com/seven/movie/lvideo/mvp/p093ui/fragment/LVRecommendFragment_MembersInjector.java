package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.LVRecommendPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVRecommendFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class LVRecommendFragment_MembersInjector implements MembersInjector<LVRecommendFragment> {
    private final Provider<LVRecommendPresenter> mPresenterProvider;

    public LVRecommendFragment_MembersInjector(Provider<LVRecommendPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVRecommendFragment> create(Provider<LVRecommendPresenter> provider) {
        return new LVRecommendFragment_MembersInjector(provider);
    }

    public void injectMembers(LVRecommendFragment lVRecommendFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVRecommendFragment, this.mPresenterProvider.get());
    }
}
