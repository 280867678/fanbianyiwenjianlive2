package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.lvideo.mvp.contract.LVHotContract;
import com.seven.movie.lvideo.mvp.model.entity.FoundTagBean;
import com.seven.movie.lvideo.mvp.p093ui.adapter.FoundTagAdapter;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVHotHeaderView;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@FragmentScope
/* loaded from: classes14.dex */
public class LVHotPresenter extends HLWBasePagePresenter<LVHotContract.Model, LVHotContract.View, List<FoundTagBean>> {
    LVHotHeaderView headerView;

    @Inject
    public LVHotPresenter(LVHotContract.Model model, LVHotContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        FoundTagAdapter foundTagAdapter = new FoundTagAdapter(this.mApplication);
        this.headerView = new LVHotHeaderView(this.mApplication);
        foundTagAdapter.addHeaderView(this.headerView);
        return foundTagAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((LVHotContract.Model) this.mModel).queryWonderfulFind(this.mPageEngine.getmPage());
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.headerView.requestData();
        super.onRefresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<FoundTagBean> list) {
        if (getRequestDataType() == 1 || getRequestDataType() == 2) {
            this.headerView.showLayoutFound(true ^ list.isEmpty());
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        if (getRequestDataType() == 2) {
            EventBus.getDefault().post("", EventBusHub.SVIDEO.REFRESH_END);
        }
    }
}
