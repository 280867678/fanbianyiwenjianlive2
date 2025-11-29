package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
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
import com.seven.movie.svideo.mvp.p109ui.adpter.LongLikeVideoAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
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

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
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
    */
    public void setStatus() {
        int i = this.type;
        int i2 = 4;
        if (i != 1) {
            if (i == 2) {
                i2 = 2;
            } else if (i == 4) {
                i2 = 3;
            }
            EventBus.getDefault().post(Integer.valueOf(i2), EventBusHub.COLLECT_REFRESH);
        }
        i2 = 1;
        EventBus.getDefault().post(Integer.valueOf(i2), EventBusHub.COLLECT_REFRESH);
    }
}
