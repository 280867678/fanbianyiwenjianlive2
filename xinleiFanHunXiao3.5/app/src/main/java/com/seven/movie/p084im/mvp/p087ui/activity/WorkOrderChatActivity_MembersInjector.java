package com.seven.movie.p084im.mvp.p087ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.p084im.mvp.presenter.WorkOrderChatPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.im.mvp.ui.activity.WorkOrderChatActivity_MembersInjector */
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
