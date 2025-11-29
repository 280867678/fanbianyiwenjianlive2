package com.seven.movie.user.mvp.presenter;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.user.mvp.contract.MyHistoryContract;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class MyHistoryPresenter extends HLWBasePresenter<MyHistoryContract.Model, MyHistoryContract.View> {
    @Inject
    public MyHistoryPresenter(MyHistoryContract.Model model, MyHistoryContract.View view) {
        super(model, view);
    }

    @Subscriber(tag = EventBusHub.DEFUALT_HISTORY_STATUS)
    public void setDefualtStatus(int i) {
        ((MyHistoryContract.View) this.mRootView).setRefresh(i);
    }
}
