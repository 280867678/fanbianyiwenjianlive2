package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.BasePresenter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.PUpVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import com.seven.movie.svideo.mvp.ui.adpter.LongLikeVideoAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class SVideoCollectPresenter extends HLWBasePagePresenter<VideoModel, SVideoCollectContract.View, List<PUpVideoPage>> {
    private HEditHelper<VideoDataBean> hEditHelper;
    private int type = 1;
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    VideoDataService mVideoDataService = (VideoDataService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_DATA_SERVICE);

    @Inject
    public SVideoCollectPresenter(VideoModel videoModel, SVideoCollectContract.View view) {
        super(videoModel, view);
        this.mPageEngine.newBuilder().setPageSize(10).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mContentModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new LongLikeVideoAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        return this.mContentModelService.queryLongCollects(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PUpVideoPage> list) {
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            return this.hEditHelper.convertData(this.mVideoDataService.getUpVideoPage(list));
        }
        return this.hEditHelper.addConvertData(this.mVideoDataService.getUpVideoPage(list));
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        ((SVideoCollectContract.View) this.mRootView).showItemSelectState();
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE)
    public void notifyCollectPage(int i) {
        if (i == this.type) {
            onRefresh();
        }
    }

    public void removeLikes(List<Integer> list) {
        DeleteLikeq deleteLikeq = new DeleteLikeq();
        deleteLikeq.setId(list);
        deleteLikeq.setLikesType(this.type);
        this.mContentModelService.deleteCollect(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            public void onSuccess(Boolean bool) {
                int i = 0;
                while (i < ((HLWBasePagePresenter) SVideoCollectPresenter.this).mAdapter.getData().size()) {
                    if (((HEditBean) ((HLWBasePagePresenter) SVideoCollectPresenter.this).mAdapter.getData().get(i)).isSelect()) {
                        ((HLWBasePagePresenter) SVideoCollectPresenter.this).mAdapter.getData().remove(i);
                        i--;
                    }
                    i++;
                }
                ((SVideoCollectContract.View) ((BasePresenter) SVideoCollectPresenter.this).mRootView).showDeleteSuccess();
            }
        }, deleteLikeq);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((SVideoCollectContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter.2
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                VideoDataBean videoDataBean;
                ArrayList arrayList = new ArrayList();
                if (!(list == null || list.size() == 0)) {
                    for (HEditBean hEditBean : list) {
                        if ((hEditBean.getData() instanceof VideoDataBean) && (videoDataBean = (VideoDataBean) hEditBean.getData()) != null) {
                            arrayList.add(Integer.valueOf(videoDataBean.getId()));
                        }
                    }
                    SVideoCollectPresenter.this.removeLikes(arrayList);
                }
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) SVideoCollectPresenter.this).mAdapter.notifyDataSetChanged();
                if (((HLWBasePagePresenter) SVideoCollectPresenter.this).mAdapter.getData().size() == 0) {
                    ((SVideoCollectContract.View) ((BasePresenter) SVideoCollectPresenter.this).mRootView).showEmptyView();
                    SVideoCollectPresenter.this.setStatus();
                }
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter.3
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((SVideoCollectContract.View) ((BasePresenter) SVideoCollectPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((LongLikeVideoAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
        if (r0 == 5) goto L_0x0014;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setStatus() {
        /*
            r4 = this;
            int r0 = r4.type
            r1 = 4
            r2 = 2
            r3 = 1
            if (r0 != r3) goto L_0x0009
        L_0x0007:
            r1 = 1
            goto L_0x0014
        L_0x0009:
            if (r0 != r2) goto L_0x000d
            r1 = 2
            goto L_0x0014
        L_0x000d:
            if (r0 != r1) goto L_0x0011
            r1 = 3
            goto L_0x0014
        L_0x0011:
            r2 = 5
            if (r0 != r2) goto L_0x0007
        L_0x0014:
            org.simple.eventbus.EventBus r0 = org.simple.eventbus.EventBus.getDefault()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "collect_refresh"
            r0.post(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.svideo.mvp.presenter.SVideoCollectPresenter.setStatus():void");
    }
}
