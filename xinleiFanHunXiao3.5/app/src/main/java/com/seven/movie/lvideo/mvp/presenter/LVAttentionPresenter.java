package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.p093ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVAttentionPresenter extends BaseLVideoPresenter<LVAttentionContract.Model, LVAttentionContract.View, List<LVideoPage>> implements LVideoItemOnClick {
    private SVideoAdDataManager sVideoAdDataManager = new SVideoAdDataManager();

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public LVAttentionPresenter(LVAttentionContract.Model model, LVAttentionContract.View view) {
        super(model, view);
        this.playType = 0;
        this.mPageEngine.newBuilder().setPageSize(10).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new AttentionLVideoAdapter(this);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((LVAttentionContract.Model) this.mModel).queryNextPage("", this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<LVideoPage> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getUpUser() != null && !list.get(i).getUpUser().isNotice()) {
                list.get(i).getUpUser().setRelation(1);
            }
        }
        return super.convertPageData((LVAttentionPresenter) list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return this.sVideoAdDataManager.getNoAdsVideoData(list);
    }

    @Override // com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter, com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.lvideo.mvp.presenter.LVAttentionPresenter.1
            @Override // java.lang.Runnable
            public void run() {
                if (((BasePresenter) LVAttentionPresenter.this).mRootView != null) {
                    ((LVAttentionContract.View) ((BasePresenter) LVAttentionPresenter.this).mRootView).showCurrentPosition();
                }
            }
        }, 1000L);
        if (getRequestDataType() == 2) {
            ((LVAttentionContract.View) this.mRootView).selectPos(0);
        }
    }
}
