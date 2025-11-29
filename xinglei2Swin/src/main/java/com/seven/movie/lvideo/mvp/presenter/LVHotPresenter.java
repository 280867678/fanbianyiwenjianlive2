package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.lvideo.mvp.contract.LVHotContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVHotContract$View;
import com.seven.movie.lvideo.mvp.model.entity.FoundTagBean;
import com.seven.movie.lvideo.mvp.ui.adapter.FoundTagAdapter;
import com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@FragmentScope
public class LVHotPresenter extends HLWBasePagePresenter<LVHotContract$Model, LVHotContract$View, List<FoundTagBean>> {
    LVHotHeaderView headerView;

    @Inject
    public LVHotPresenter(LVHotContract$Model lVHotContract$Model, LVHotContract$View lVHotContract$View) {
        super(lVHotContract$Model, lVHotContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    protected BaseQuickAdapter providerAdapter() {
        BaseQuickAdapter foundTagAdapter = new FoundTagAdapter(this.mApplication);
        this.headerView = new LVHotHeaderView(this.mApplication);
        foundTagAdapter.addHeaderView(this.headerView);
        return foundTagAdapter;
    }

    protected Observable exePageRequest() {
        return ((LVHotContract$Model) this.mModel).queryWonderfulFind(this.mPageEngine.getmPage());
    }

    public void onRefresh() {
        this.headerView.requestData();
        super.onRefresh();
    }

    protected List convertPageData(List<FoundTagBean> list) {
        if (getRequestDataType() == 1 || getRequestDataType() == 2) {
            this.headerView.showLayoutFound(true ^ list.isEmpty());
        }
        return list;
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        if (getRequestDataType() == 2) {
            EventBus.getDefault().post("", SVIDEO.REFRESH_END);
        }
    }
}
