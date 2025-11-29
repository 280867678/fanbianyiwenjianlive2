package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract$View;
import com.seven.movie.svideo.mvp.ui.adpter.LongLikeVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class SVideoCollectPresenter extends HLWBasePagePresenter<VideoModel, SVideoCollectContract$View, List<PUpVideoPage>> {
    private HEditHelper<VideoDataBean> hEditHelper;
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    VideoDataService mVideoDataService = ((VideoDataService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_DATA_SERVICE));
    private int type = 1;

    @Inject
    public SVideoCollectPresenter(VideoModel videoModel, SVideoCollectContract$View sVideoCollectContract$View) {
        super(videoModel, sVideoCollectContract$View);
        this.mPageEngine.newBuilder().setPageSize(10).builder();
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mContentModelService.initModelService(this.mRepositoryManager);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new LongLikeVideoAdapter();
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        return this.mContentModelService.queryLongCollects(this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<PUpVideoPage> list) {
        int i = this.requestDataType;
        if (i != 1) {
            if (i != 2) {
                return this.hEditHelper.addConvertData(this.mVideoDataService.getUpVideoPage(list));
            }
        }
        return this.hEditHelper.convertData(this.mVideoDataService.getUpVideoPage(list));
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        ((SVideoCollectContract$View) this.mRootView).showItemSelectState();
    }

    @Subscriber(tag = "collect_action_svide_type_page")
    public void notifyCollectPage(int i) {
        if (i == this.type) {
            onRefresh();
        }
    }

    public void removeLikes(List<Integer> list) {
        DeleteLikeq deleteLikeq = new DeleteLikeq();
        deleteLikeq.setId(list);
        deleteLikeq.setLikesType(this.type);
        this.mContentModelService.deleteCollect(composeNoLoading(), new SVideoCollectPresenter$1(this), deleteLikeq);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        ((SVideoCollectContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new SVideoCollectPresenter$2(this));
        this.hEditHelper.setOnItemClick(new SVideoCollectPresenter$3(this));
        ((LongLikeVideoAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setStatus() {
        /*
        r4 = this;
        r0 = r4.type;
        r1 = 4;
        r2 = 2;
        r3 = 1;
        if (r0 != r3) goto L_0x0009;
    L_0x0007:
        r1 = 1;
        goto L_0x0014;
    L_0x0009:
        if (r0 != r2) goto L_0x000d;
    L_0x000b:
        r1 = 2;
        goto L_0x0014;
    L_0x000d:
        if (r0 != r1) goto L_0x0011;
    L_0x000f:
        r1 = 3;
        goto L_0x0014;
    L_0x0011:
        r2 = 5;
        if (r0 != r2) goto L_0x0007;
    L_0x0014:
        r0 = org.simple.eventbus.EventBus.getDefault();
        r1 = java.lang.Integer.valueOf(r1);
        r2 = "collect_refresh";
        r0.post(r1, r2);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter.setStatus():void");
    }
}
