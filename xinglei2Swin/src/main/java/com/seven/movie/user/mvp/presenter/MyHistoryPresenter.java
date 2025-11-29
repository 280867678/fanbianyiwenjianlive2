package com.seven.movie.user.mvp.presenter;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.user.mvp.contract.MyHistoryContract$Model;
import com.seven.movie.user.mvp.contract.MyHistoryContract$View;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class MyHistoryPresenter extends HLWBasePresenter<MyHistoryContract$Model, MyHistoryContract$View> {
    @Inject
    public MyHistoryPresenter(MyHistoryContract$Model myHistoryContract$Model, MyHistoryContract$View myHistoryContract$View) {
        super(myHistoryContract$Model, myHistoryContract$View);
    }

    @Subscriber(tag = "defualt_history_status")
    public void setDefualtStatus(int i) {
        ((MyHistoryContract$View) this.mRootView).setRefresh(i);
    }
}
