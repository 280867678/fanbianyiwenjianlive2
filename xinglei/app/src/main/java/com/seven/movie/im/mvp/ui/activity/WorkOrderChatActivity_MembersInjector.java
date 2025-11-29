package com.seven.movie.im.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.im.mvp.presenter.WorkOrderChatPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes13.dex */
public final class WorkOrderChatActivity_MembersInjector implements MembersInjector<WorkOrderChatActivity> {
    private final Provider<WorkOrderChatPresenter> mPresenterProvider;

    public WorkOrderChatActivity_MembersInjector(Provider<WorkOrderChatPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<WorkOrderChatActivity> create(Provider<WorkOrderChatPresenter> provider) {
        return new WorkOrderChatActivity_MembersInjector(provider);
    }

    public void injectMembers(WorkOrderChatActivity workOrderChatActivity) {
        BaseActivity_MembersInjector.injectMPresenter(workOrderChatActivity, this.mPresenterProvider.get());
    }
}
