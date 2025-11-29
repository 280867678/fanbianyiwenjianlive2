package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.p093ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVRecommendPresenter extends BaseLVideoPresenter<LVRecommendContract.Model, LVRecommendContract.View, List<LVideoPage>> implements LVideoItemOnClick {
    Integer lastId = 0;
    private SVideoAdDataManager sVideoAdDataManager;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public LVRecommendPresenter(LVRecommendContract.Model model, LVRecommendContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.playType = 1;
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        this.sVideoAdDataManager = new SVideoAdDataManager();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new AttentionLVideoAdapter(this);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((LVRecommendContract.Model) this.mModel).queryNextPage(this.lastId, this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<LVideoPage> list) {
        if (list != null && !list.isEmpty()) {
            this.lastId = Integer.valueOf(list.get(list.size() - 1).getId());
        }
        return super.convertPageData((LVRecommendPresenter) list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return this.sVideoAdDataManager.getVideoData(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter, com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.lvideo.mvp.presenter.LVRecommendPresenter.1
            @Override // java.lang.Runnable
            public void run() {
                if (((BasePresenter) LVRecommendPresenter.this).mRootView != null) {
                    ((LVRecommendContract.View) ((BasePresenter) LVRecommendPresenter.this).mRootView).showCurrentPosition();
                }
            }
        }, 1000L);
        if (getRequestDataType() == 2 || getRequestDataType() == 1) {
            ((LVRecommendContract.View) this.mRootView).selectPos(0);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.lastId = null;
        super.onRefresh();
    }
}
