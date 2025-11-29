package com.seven.movie.imgsearch.mvp.p089ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.imgsearch.mvp.ui.fragment.ImgSearchResultFragment_MembersInjector */
/* loaded from: classes13.dex */
public final class ImgSearchResultFragment_MembersInjector implements MembersInjector<ImgSearchResultFragment> {
    private final Provider<ImgSearchResultPresenter> mPresenterProvider;

    public ImgSearchResultFragment_MembersInjector(Provider<ImgSearchResultPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ImgSearchResultFragment> create(Provider<ImgSearchResultPresenter> provider) {
        return new ImgSearchResultFragment_MembersInjector(provider);
    }

    public void injectMembers(ImgSearchResultFragment imgSearchResultFragment) {
        BaseFragment_MembersInjector.injectMPresenter(imgSearchResultFragment, this.mPresenterProvider.get());
    }
}
