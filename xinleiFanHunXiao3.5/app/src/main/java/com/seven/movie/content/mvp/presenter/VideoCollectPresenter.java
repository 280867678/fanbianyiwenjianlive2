package com.seven.movie.content.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.content.mvp.contract.VideoCollectContract;
import com.seven.movie.content.mvp.p075ui.adapter.CollectNewAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class VideoCollectPresenter extends HLWBasePagePresenter<VideoCollectContract.Model, VideoCollectContract.View, PCollect> {
    private HEditHelper<PVideoPage> hEditHelper;
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    private int type;

    @Inject
    public VideoCollectPresenter(VideoCollectContract.Model model, VideoCollectContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        this.type = bundle.getInt("type", 1);
        super.init(bundle);
        this.mContentModelService.initModelService(this.mRepositoryManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new CollectNewAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        Likeq likeq = new Likeq();
        likeq.setLikesType(this.type);
        return this.mContentModelService.queryCollects(likeq);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(PCollect pCollect) {
        List<PVideoPage> arrayList = new ArrayList<>();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        ((VideoCollectContract.View) this.mRootView).showItemSelectState();
        this.mStatusViewUse.showNoNextPage(7);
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
        this.mContentModelService.deleteCollect(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.content.mvp.presenter.VideoCollectPresenter.1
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
                while (i < ((HLWBasePagePresenter) VideoCollectPresenter.this).mAdapter.getData().size()) {
                    if (((HEditBean) ((HLWBasePagePresenter) VideoCollectPresenter.this).mAdapter.getData().get(i)).isSelect()) {
                        ((HLWBasePagePresenter) VideoCollectPresenter.this).mAdapter.getData().remove(i);
                        i--;
                    }
                    i++;
                }
                ((VideoCollectContract.View) ((BasePresenter) VideoCollectPresenter.this).mRootView).showDeleteSuccess();
            }
        }, deleteLikeq);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((VideoCollectContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.content.mvp.presenter.VideoCollectPresenter.2
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                ArrayList arrayList = new ArrayList();
                if (!(list == null || list.size() == 0)) {
                    for (HEditBean hEditBean : list) {
                        PVideoPage pVideoPage = (PVideoPage) hEditBean.getData();
                        if (pVideoPage != null) {
                            arrayList.add(Integer.valueOf(pVideoPage.getId()));
                        }
                    }
                    VideoCollectPresenter.this.removeLikes(arrayList);
                }
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) VideoCollectPresenter.this).mAdapter.notifyDataSetChanged();
                if (((HLWBasePagePresenter) VideoCollectPresenter.this).mAdapter.getData().size() == 0) {
                    ((VideoCollectContract.View) ((BasePresenter) VideoCollectPresenter.this).mRootView).showEmptyView();
                    VideoCollectPresenter.this.setStatus();
                }
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.content.mvp.presenter.VideoCollectPresenter.3
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((VideoCollectContract.View) ((BasePresenter) VideoCollectPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((CollectNewAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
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
