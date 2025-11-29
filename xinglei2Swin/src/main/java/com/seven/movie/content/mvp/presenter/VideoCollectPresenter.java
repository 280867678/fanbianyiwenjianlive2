package com.seven.movie.content.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.content.mvp.contract.VideoCollectContract$Model;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;
import com.seven.movie.content.mvp.ui.adapter.CollectNewAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class VideoCollectPresenter extends HLWBasePagePresenter<VideoCollectContract$Model, VideoCollectContract$View, PCollect> {
    private HEditHelper<PVideoPage> hEditHelper;
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    private int type;

    @Inject
    public VideoCollectPresenter(VideoCollectContract$Model videoCollectContract$Model, VideoCollectContract$View videoCollectContract$View) {
        super(videoCollectContract$Model, videoCollectContract$View);
    }

    public void init(Bundle bundle) {
        this.type = bundle.getInt("type", 1);
        super.init(bundle);
        this.mContentModelService.initModelService(this.mRepositoryManager);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new CollectNewAdapter();
    }

    protected Observable exePageRequest() {
        Likeq likeq = new Likeq();
        likeq.setLikesType(this.type);
        return this.mContentModelService.queryCollects(likeq);
    }

    protected List convertPageData(PCollect pCollect) {
        List arrayList = new ArrayList();
        int i = this.type;
        if (i == 1) {
            arrayList = pCollect.getAvList();
        } else if (i == 2) {
            arrayList = pCollect.getShortList();
        } else if (i == 4) {
            arrayList = pCollect.getThreeList();
        } else if (i == 5) {
            arrayList = pCollect.getCartoonList();
        }
        return this.hEditHelper.convertData(arrayList);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        ((VideoCollectContract$View) this.mRootView).showItemSelectState();
        this.mStatusViewUse.showNoNextPage(7);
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
        this.mContentModelService.deleteCollect(composeNoLoading(), new VideoCollectPresenter$1(this), deleteLikeq);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        ((VideoCollectContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new VideoCollectPresenter$2(this));
        this.hEditHelper.setOnItemClick(new VideoCollectPresenter$3(this));
        ((CollectNewAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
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
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.content.mvp.presenter.VideoCollectPresenter.setStatus():void");
    }
}
