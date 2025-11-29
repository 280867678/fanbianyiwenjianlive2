package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Parcelable;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.TopVideoBean;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.WorksListContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.WorksItemAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@FragmentScope
/* loaded from: classes14.dex */
public class WorksListPresenter extends HLWBasePagePresenter<WorksListContract.Model, WorksListContract.View, List<PublicVideoPage>> {
    private HEditHelper<PublicVideoPage> hEditHelper;
    private boolean isDelete;
    int type;
    private int videoType;
    private WorksItemAdapter worksItemAdapter;
    private int totalNum = 0;
    private boolean isRefreshRequest = true;
    private SearchLongParamsq searchLongParamsq = new SearchLongParamsq();
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    private LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private SharePostService sharePostService = (SharePostService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_SHARE_POST);
    protected LoadingDialog mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());

    @Inject
    public WorksListPresenter(WorksListContract.Model model, WorksListContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.worksItemAdapter = new WorksItemAdapter(this.type, this.videoType);
        return this.worksItemAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        if (this.videoType == 1) {
            int i = this.type;
            if (i == 0) {
                return ((WorksListContract.Model) this.mModel).userReleaseWorksNew(this.mPageEngine.getmPage());
            }
            if (i == 1) {
                return ((WorksListContract.Model) this.mModel).userSnapshotWorks(this.mPageEngine.getmPage());
            }
            return ((WorksListContract.Model) this.mModel).downlongVideoList(this.mPageEngine.getmPage());
        }
        int i2 = this.type;
        if (i2 == 0) {
            return ((WorksListContract.Model) this.mModel).worksVideoListNew(this.mPageEngine.getmPage());
        }
        if (i2 == 1) {
            return ((WorksListContract.Model) this.mModel).uploadVideoList(this.mPageEngine.getmPage());
        }
        return ((WorksListContract.Model) this.mModel).downVideoList(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            PublicVideoPage publicVideoPage = (PublicVideoPage) list.get(size);
            if (publicVideoPage == null) {
                list.remove(size);
            } else if (publicVideoPage.getShowState() == 0) {
                list.remove(size);
            }
        }
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            EventBus.getDefault().post(Integer.valueOf(this.type), EventBusHub.TITLE_EDIT_CHANGE);
            return this.hEditHelper.convertData(list);
        }
        List<HEditBean<PublicVideoPage>> addConvertData = this.hEditHelper.addConvertData(list);
        ((WorksListContract.View) this.mRootView).showItemSelectState();
        return addConvertData;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        IRepositoryManager iRepositoryManager;
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.videoType = bundle.getInt("video_type");
        }
        if (this.videoType == 1 && this.type == 0) {
            this.searchLongParamsq.setTitle("");
            this.mPageEngine.setParam(this.searchLongParamsq);
        } else if (this.videoType == 2 && this.type == 0) {
            this.searchLongParamsq.setTitle("");
            this.mPageEngine.setParam(this.searchLongParamsq);
        }
        if (this.type == 0) {
            ((WorksListContract.View) this.mRootView).showSearchText();
        }
        super.init(bundle);
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (!(lVideoModelService == null || (iRepositoryManager = this.mRepositoryManager) == null)) {
            lVideoModelService.initModelService(iRepositoryManager);
        }
        loadFirstData();
        initOnClick();
    }

    private void initOnClick() {
        ((WorksItemAdapter) this.mAdapter).setClickCallBack(new WorksItemAdapter.OnClickCallBack() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.1
            @Override // com.seven.movie.lvideo.mvp.p093ui.adapter.WorksItemAdapter.OnClickCallBack
            public void OnPlay(int i) {
                WorksListPresenter worksListPresenter = WorksListPresenter.this;
                if (worksListPresenter.type == 1) {
                    ((WorksListContract.View) ((BasePresenter) worksListPresenter).mRootView).showMessage("审核页签中的影片不支持播放");
                } else if (worksListPresenter.videoType == 1) {
                    int id = ((PublicVideoPage) ((HEditBean) ((HLWBasePagePresenter) WorksListPresenter.this).mAdapter.getData().get(i)).getData()).getId();
                    if (WorksListPresenter.this.type == 0) {
                        StartActivityUtils.playerActivity(id);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelable(ApiConstant.DATA, (Parcelable) ((HEditBean) ((HLWBasePagePresenter) WorksListPresenter.this).mAdapter.getData().get(i)).getData());
                    StartActivityUtils.openReviewLongVideoDetail(bundle);
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(ApiConstant.VIDEO_ID, ((PublicVideoPage) ((HEditBean) ((HLWBasePagePresenter) WorksListPresenter.this).mAdapter.getData().get(i)).getData()).getId());
                    bundle2.putString("type", WorksListPresenter.this.type == 0 ? "worksVideoList" : "uploadVideoList");
                    bundle2.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < ((HLWBasePagePresenter) WorksListPresenter.this).mAdapter.getData().size(); i2++) {
                        arrayList.add((PublicVideoPage) ((HEditBean) ((HLWBasePagePresenter) WorksListPresenter.this).mAdapter.getData().get(i2)).getData());
                    }
                    SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(arrayList));
                    Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle2);
                }
            }

            @Override // com.seven.movie.lvideo.mvp.p093ui.adapter.WorksItemAdapter.OnClickCallBack
            public void reason(String str) {
                WorksListPresenter.this.mPopupWindowService.centerPopupOneConfirm(((WorksListContract.View) ((BasePresenter) WorksListPresenter.this).mRootView).getHActivity(), str, "确定", null);
            }

            @Override // com.seven.movie.lvideo.mvp.p093ui.adapter.WorksItemAdapter.OnClickCallBack
            public void share(int i, int i2, String str) {
                WorksListPresenter.this.sharePostService.sharePost(i, i2, str);
            }

            @Override // com.seven.movie.lvideo.mvp.p093ui.adapter.WorksItemAdapter.OnClickCallBack
            public void setTop(int i, boolean z, int i2) {
                WorksListPresenter.this.setVideoTop(i, z, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoTop(int i, boolean z, int i2) {
        TopVideoBean topVideoBean = new TopVideoBean();
        topVideoBean.setTop(!z ? 1 : 0);
        topVideoBean.setId(i);
        if (this.videoType == 1) {
            setLongTop(topVideoBean, z, i2);
        } else {
            setShortTop(topVideoBean, z, i2);
        }
    }

    public void setLongTop(TopVideoBean topVideoBean, final boolean z, final int i) {
        this.lVideoModelService.setLongTop(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.2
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
                WorksListPresenter.this.worksItemAdapter.getData().get(i).getData().setTop(!z ? 1 : 0);
                WorksListPresenter.this.worksItemAdapter.notifyItemChanged(i);
            }
        }, topVideoBean);
    }

    public void setShortTop(TopVideoBean topVideoBean, final boolean z, final int i) {
        this.lVideoModelService.setShortTop(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.3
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
                WorksListPresenter.this.worksItemAdapter.getData().get(i).getData().setTop(!z ? 1 : 0);
                WorksListPresenter.this.worksItemAdapter.notifyItemChanged(i);
            }
        }, topVideoBean);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((WorksListContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.4
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                if (!(list == null || list.size() == 0)) {
                    final ArrayList arrayList = new ArrayList();
                    for (int size = list.size() - 1; size >= 0; size--) {
                        arrayList.add(Integer.valueOf(((PublicVideoPage) list.get(size).getData()).getId()));
                    }
                    WorksListPresenter.this.mPopupWindowService.centerPopupConfirm(AppManager.getAppManager().getTopActivity(), "删除后无法复原\n确认删除作品？", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.4.1
                        @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                        public void onConfirm() {
                            WorksListPresenter.this.deleteVideo(arrayList);
                        }
                    });
                }
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) WorksListPresenter.this).mAdapter.notifyDataSetChanged();
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.5
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((WorksListContract.View) ((BasePresenter) WorksListPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((WorksItemAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteVideo(final List<Integer> list) {
        ((WorksListContract.Model) this.mModel).deleteVideo(list, this.videoType).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.WorksListPresenter.6
            public void onSuccessHandler(String str) throws Exception {
                ToastUtils.showShort("删除成功");
                WorksListPresenter.this.isDelete = true;
                WorksListPresenter.this.loadFirstData();
                ((WorksListContract.View) ((BasePresenter) WorksListPresenter.this).mRootView).showDeleteSuccess();
                if (((WorksListContract.View) ((BasePresenter) WorksListPresenter.this).mRootView).getRefreshTotalNumListener() != null) {
                    RefreshTotalNumListener refreshTotalNumListener = ((WorksListContract.View) ((BasePresenter) WorksListPresenter.this).mRootView).getRefreshTotalNumListener();
                    WorksListPresenter worksListPresenter = WorksListPresenter.this;
                    refreshTotalNumListener.getTotalNum(worksListPresenter.type, worksListPresenter.totalNum - list.size());
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void uploadConfig() {
        StartActivityUtils.upload();
    }

    public void refreshList() {
        super.onRefresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        ((WorksListContract.View) this.mRootView).showItemSelectState();
        this.totalNum = this.mPageEngine.getTotalCount();
        if (((WorksListContract.View) this.mRootView).getRefreshTotalNumListener() != null && !this.isDelete && this.isRefreshRequest) {
            ((WorksListContract.View) this.mRootView).getRefreshTotalNumListener().getTotalNum(this.type, this.totalNum);
            this.isRefreshRequest = false;
            this.isDelete = false;
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.isRefreshRequest = true;
        super.onRefresh();
    }

    public boolean isLongVideoType() {
        return this.videoType == 1;
    }

    public void setTop(boolean z) {
        this.worksItemAdapter.setTop(z);
        this.worksItemAdapter.notifyDataSetChanged();
    }

    public void searchText(String str) {
        this.searchLongParamsq.setTitle(str);
        this.mPageEngine.setParam(this.searchLongParamsq);
        loadFirstData();
    }
}
