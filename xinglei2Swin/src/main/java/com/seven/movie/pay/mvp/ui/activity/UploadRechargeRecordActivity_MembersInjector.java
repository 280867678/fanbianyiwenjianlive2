package com.seven.movie.pay.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.pay.mvp.presenter.UploadRechargeRecordPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class UploadRechargeRecordActivity_MembersInjector implements MembersInjector<UploadRechargeRecordActivity> {
    private final Provider<UploadRechargeRecordPresenter> mPresenterProvider;

    public UploadRechargeRecordActivity_MembersInjector(Provider<UploadRechargeRecordPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<UploadRechargeRecordActivity> create(Provider<UploadRechargeRecordPresenter> provider) {
        return new UploadRechargeRecordActivity_MembersInjector(provider);
    }

    public void injectMembers(UploadRechargeRecordActivity uploadRechargeRecordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(uploadRechargeRecordActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
