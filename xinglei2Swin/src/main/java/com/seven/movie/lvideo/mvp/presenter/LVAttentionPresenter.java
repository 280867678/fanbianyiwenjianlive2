package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVAttentionPresenter extends BaseLVideoPresenter<LVAttentionContract$Model, LVAttentionContract$View, List<LVideoPage>> implements LVideoItemOnClick {
    private SVideoAdDataManager sVideoAdDataManager;

    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public LVAttentionPresenter(LVAttentionContract$Model lVAttentionContract$Model, LVAttentionContract$View lVAttentionContract$View) {
        super(lVAttentionContract$Model, lVAttentionContract$View);
        this.playType = null;
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        this.sVideoAdDataManager = new SVideoAdDataManager();
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    protected BaseQuickAdapter providerAdapter() {
        return new AttentionLVideoAdapter(this);
    }

    protected Observable exePageRequest() {
        return ((LVAttentionContract$Model) this.mModel).queryNextPage("", this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<LVideoPage> list) {
        int i = 0;
        while (i < list.size()) {
            if (!(((LVideoPage) list.get(i)).getUpUser() == null || ((LVideoPage) list.get(i)).getUpUser().isNotice())) {
                ((LVideoPage) list.get(i)).getUpUser().setRelation(1);
            }
            i++;
        }
        return super.convertPageData(list);
    }

    protected List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return this.sVideoAdDataManager.getNoAdsVideoData(list);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        new Handler().postDelayed(new LVAttentionPresenter$1(this), 1000);
        if (getRequestDataType() == 2) {
            ((LVAttentionContract$View) this.mRootView).selectPos(0);
        }
    }
}
