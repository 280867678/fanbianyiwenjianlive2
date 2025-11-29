package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressCollectContract;
import com.seven.movie.actress.mvp.p059ui.adapter.MovieAvatarCollectionAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.VideoModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class ActressCollectPresenter extends HLWBasePagePresenter<VideoModel, ActressCollectContract.View, List<PActress>> {
    private HEditHelper<PActress> hEditHelper;
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);

    @Inject
    public ActressCollectPresenter(VideoModel videoModel, ActressCollectContract.View view) {
        super(videoModel, view);
        this.mPageEngine.newBuilder().setPageSize(50).builder();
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
        return new MovieAvatarCollectionAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return this.mContentModelService.queryGirlList(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PActress> list) {
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            return this.hEditHelper.convertData(list);
        }
        return this.hEditHelper.addConvertData(list);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        ((ActressCollectContract.View) this.mRootView).showItemSelectState();
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_PAGE)
    public void notifyCollectPage(int i) {
        onRefresh();
    }

    public void removeLikes(List<Integer> list) {
        DeleteLikeq deleteLikeq = new DeleteLikeq();
        deleteLikeq.setId(list);
        deleteLikeq.setLikesType(3);
        this.mContentModelService.deleteCollect(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.actress.mvp.presenter.ActressCollectPresenter.1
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
                while (i < ((HLWBasePagePresenter) ActressCollectPresenter.this).mAdapter.getData().size()) {
                    if (((HEditBean) ((HLWBasePagePresenter) ActressCollectPresenter.this).mAdapter.getData().get(i)).isSelect()) {
                        ((HLWBasePagePresenter) ActressCollectPresenter.this).mAdapter.getData().remove(i);
                        i--;
                    }
                    i++;
                }
                ((ActressCollectContract.View) ((BasePresenter) ActressCollectPresenter.this).mRootView).showDeleteSuccess();
            }
        }, deleteLikeq);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((ActressCollectContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.actress.mvp.presenter.ActressCollectPresenter.2
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                ArrayList arrayList = new ArrayList();
                if (!(list == null || list.size() == 0)) {
                    for (HEditBean hEditBean : list) {
                        PActress pActress = (PActress) hEditBean.getData();
                        if (pActress != null) {
                            arrayList.add(Integer.valueOf(pActress.getId()));
                        }
                    }
                    ActressCollectPresenter.this.removeLikes(arrayList);
                }
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) ActressCollectPresenter.this).mAdapter.notifyDataSetChanged();
                if (((HLWBasePagePresenter) ActressCollectPresenter.this).mAdapter.getData().size() == 0) {
                    ((ActressCollectContract.View) ((BasePresenter) ActressCollectPresenter.this).mRootView).showEmptyView();
                    ActressCollectPresenter.this.setStatus();
                }
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.actress.mvp.presenter.ActressCollectPresenter.3
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((ActressCollectContract.View) ((BasePresenter) ActressCollectPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((MovieAvatarCollectionAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        super.onRefresh();
    }

    public List<Integer> getRemoveId(List<PActress> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(Integer.valueOf(list.get(i).getId()));
        }
        return arrayList;
    }

    public void setStatus() {
        EventBus.getDefault().post(0, EventBusHub.COLLECT_REFRESH);
    }
}
