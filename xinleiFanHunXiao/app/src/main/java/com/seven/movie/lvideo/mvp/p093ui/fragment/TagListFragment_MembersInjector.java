package com.seven.movie.lvideo.mvp.p093ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.TagListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.TagListFragment_MembersInjector */
/* loaded from: classes14.dex */
public final class TagListFragment_MembersInjector implements MembersInjector<TagListFragment> {
    private final Provider<TagListPresenter> mPresenterProvider;

    public TagListFragment_MembersInjector(Provider<TagListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<TagListFragment> create(Provider<TagListPresenter> provider) {
        return new TagListFragment_MembersInjector(provider);
    }

    public void injectMembers(TagListFragment tagListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(tagListFragment, this.mPresenterProvider.get());
    }
}
