package com.seven.movie.svideo.mvp.p109ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SVideoClassifyListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.activity.SVideoClassifyListActivity_MembersInjector */
/* loaded from: classes4.dex */
public final class SVideoClassifyListActivity_MembersInjector implements MembersInjector<SVideoClassifyListActivity> {
    private final Provider<SVideoClassifyListPresenter> mPresenterProvider;

    public SVideoClassifyListActivity_MembersInjector(Provider<SVideoClassifyListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SVideoClassifyListActivity> create(Provider<SVideoClassifyListPresenter> provider) {
        return new SVideoClassifyListActivity_MembersInjector(provider);
    }

    public void injectMembers(SVideoClassifyListActivity sVideoClassifyListActivity) {
        BaseActivity_MembersInjector.injectMPresenter(sVideoClassifyListActivity, this.mPresenterProvider.get());
    }
}
