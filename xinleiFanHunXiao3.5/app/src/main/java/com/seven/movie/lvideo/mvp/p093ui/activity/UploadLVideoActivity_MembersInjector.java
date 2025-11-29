package com.seven.movie.lvideo.mvp.p093ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UploadLVideoActivity_MembersInjector */
/* loaded from: classes14.dex */
public final class UploadLVideoActivity_MembersInjector implements MembersInjector<UploadLVideoActivity> {
    private final Provider<UploadLVideoPresenter> mPresenterProvider;

    public UploadLVideoActivity_MembersInjector(Provider<UploadLVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadLVideoActivity> create(Provider<UploadLVideoPresenter> provider) {
        return new UploadLVideoActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadLVideoActivity uploadLVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadLVideoActivity, this.mPresenterProvider.get());
    }
}
