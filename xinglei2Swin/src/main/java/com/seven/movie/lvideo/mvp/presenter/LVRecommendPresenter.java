package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVRecommendPresenter extends BaseLVideoPresenter<LVRecommendContract$Model, LVRecommendContract$View, List<LVideoPage>> implements LVideoItemOnClick {
    Integer lastId = Integer.valueOf(null);
    private SVideoAdDataManager sVideoAdDataManager;

    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public LVRecommendPresenter(LVRecommendContract$Model lVRecommendContract$Model, LVRecommendContract$View lVRecommendContract$View) {
        super(lVRecommendContract$Model, lVRecommendContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.playType = 1;
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        this.sVideoAdDataManager = new SVideoAdDataManager();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new AttentionLVideoAdapter(this);
    }

    protected Observable exePageRequest() {
        return ((LVRecommendContract$Model) this.mModel).queryNextPage(this.lastId, this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<LVideoPage> list) {
        if (!(list == null || list.isEmpty())) {
            this.lastId = Integer.valueOf(((LVideoPage) list.get(list.size() - 1)).getId());
        }
        return super.convertPageData(list);
    }

    protected List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return this.sVideoAdDataManager.getVideoData(list);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        new Handler().postDelayed(new LVRecommendPresenter$1(this), 1000);
        if (getRequestDataType() == 2 || getRequestDataType() == 1) {
            ((LVRecommendContract$View) this.mRootView).selectPos(0);
        }
    }

    public void onRefresh() {
        this.lastId = null;
        super.onRefresh();
    }
}
