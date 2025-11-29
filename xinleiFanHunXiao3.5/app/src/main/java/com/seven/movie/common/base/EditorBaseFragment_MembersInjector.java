package com.seven.movie.common.base;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class EditorBaseFragment_MembersInjector<P extends IPresenter> implements MembersInjector<EditorBaseFragment<P>> {
    private final Provider<P> mPresenterProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((EditorBaseFragment) ((EditorBaseFragment) obj));
    }

    public EditorBaseFragment_MembersInjector(Provider<P> provider) {
        this.mPresenterProvider = provider;
    }

    public static <P extends IPresenter> MembersInjector<EditorBaseFragment<P>> create(Provider<P> provider) {
        return new EditorBaseFragment_MembersInjector(provider);
    }

    public void injectMembers(EditorBaseFragment<P> editorBaseFragment) {
        BaseFragment_MembersInjector.injectMPresenter(editorBaseFragment, this.mPresenterProvider.get());
    }
}
