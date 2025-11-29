package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.os.Parcelable;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.helper.HEditHelper$IEditListener;
import com.seven.movie.common.helper.HEditHelper$IOnItemClick;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.TopVideoBean;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$Model;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$View;
import com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter;
import com.seven.movie.lvideo.mvp.ui.adapter.WorksItemAdapter$OnClickCallBack;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@FragmentScope
public class WorksListPresenter extends HLWBasePagePresenter<WorksListContract$Model, WorksListContract$View, List<PublicVideoPage>> {
    private HEditHelper<PublicVideoPage> hEditHelper;
    private boolean isDelete;
    private boolean isRefreshRequest = true;
    private LVideoModelService lVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    protected LoadingDialog mLoadingDialog;
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private SearchLongParamsq searchLongParamsq = new SearchLongParamsq();
    private SharePostService sharePostService = ((SharePostService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_SHARE_POST));
    private int totalNum = null;
    int type;
    private int videoType;
    private WorksItemAdapter worksItemAdapter;

    @Inject
    public WorksListPresenter(WorksListContract$Model worksListContract$Model, WorksListContract$View worksListContract$View) {
        super(worksListContract$Model, worksListContract$View);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
        this.mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
    }

    protected BaseQuickAdapter providerAdapter() {
        this.worksItemAdapter = new WorksItemAdapter(this.type, this.videoType);
        return this.worksItemAdapter;
    }

    protected Observable exePageRequest() {
        int i;
        if (this.videoType == 1) {
            i = this.type;
            if (i == 0) {
                return ((WorksListContract$Model) this.mModel).userReleaseWorksNew(this.mPageEngine.getmPage());
            }
            if (i == 1) {
                return ((WorksListContract$Model) this.mModel).userSnapshotWorks(this.mPageEngine.getmPage());
            }
            return ((WorksListContract$Model) this.mModel).downlongVideoList(this.mPageEngine.getmPage());
        }
        i = this.type;
        if (i == 0) {
            return ((WorksListContract$Model) this.mModel).worksVideoListNew(this.mPageEngine.getmPage());
        }
        if (i == 1) {
            return ((WorksListContract$Model) this.mModel).uploadVideoList(this.mPageEngine.getmPage());
        }
        return ((WorksListContract$Model) this.mModel).downVideoList(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        int size;
        for (size = list.size() - 1; size >= 0; size--) {
            PublicVideoPage publicVideoPage = (PublicVideoPage) list.get(size);
            if (publicVideoPage == null) {
                list.remove(size);
            } else if (publicVideoPage.getShowState() == 0) {
                list.remove(size);
            }
        }
        size = this.requestDataType;
        if (size != 1) {
            if (size != 2) {
                list = this.hEditHelper.addConvertData(list);
                ((WorksListContract$View) this.mRootView).showItemSelectState();
                return list;
            }
        }
        EventBus.getDefault().post(Integer.valueOf(this.type), EventBusHub.TITLE_EDIT_CHANGE);
        return this.hEditHelper.convertData(list);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.videoType = bundle.getInt("video_type");
        }
        String str = "";
        if (this.videoType == 1 && this.type == 0) {
            this.searchLongParamsq.setTitle(str);
            this.mPageEngine.setParam(this.searchLongParamsq);
        } else if (this.videoType == 2 && this.type == 0) {
            this.searchLongParamsq.setTitle(str);
            this.mPageEngine.setParam(this.searchLongParamsq);
        }
        if (this.type == 0) {
            ((WorksListContract$View) this.mRootView).showSearchText();
        }
        super.init(bundle);
        bundle = this.lVideoModelService;
        if (bundle != null) {
            IRepositoryManager iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                bundle.initModelService(iRepositoryManager);
            }
        }
        loadFirstData();
        initOnClick();
    }

    private void initOnClick() {
        ((WorksItemAdapter) this.mAdapter).setClickCallBack(new WorksItemAdapter$OnClickCallBack() {
            public void OnPlay(int i) {
                WorksListPresenter worksListPresenter = WorksListPresenter.this;
                if (worksListPresenter.type == 1) {
                    ((WorksListContract$View) worksListPresenter.mRootView).showMessage("审核页签中的影片不支持播放");
                    return;
                }
                int access$100 = worksListPresenter.videoType;
                String str = ApiConstant.DATA;
                if (access$100 == 1) {
                    access$100 = ((PublicVideoPage) ((HEditBean) WorksListPresenter.this.mAdapter.getData().get(i)).getData()).getId();
                    if (WorksListPresenter.this.type == 0) {
                        StartActivityUtils.playerActivity(access$100);
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putParcelable(str, (Parcelable) ((HEditBean) WorksListPresenter.this.mAdapter.getData().get(i)).getData());
                        StartActivityUtils.openReviewLongVideoDetail(bundle);
                    }
                    return;
                }
                bundle = new Bundle();
                bundle.putInt(ApiConstant.VIDEO_ID, ((PublicVideoPage) ((HEditBean) WorksListPresenter.this.mAdapter.getData().get(i)).getData()).getId());
                bundle.putString("type", WorksListPresenter.this.type == 0 ? "worksVideoList" : "uploadVideoList");
                bundle.putInt(str, SessionManager.getDefault().getSessionUser().getUserId());
                i = new ArrayList();
                for (int i2 = 0; i2 < WorksListPresenter.this.mAdapter.getData().size(); i2++) {
                    i.add((PublicVideoPage) ((HEditBean) WorksListPresenter.this.mAdapter.getData().get(i2)).getData());
                }
                SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(i));
                Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, bundle);
            }

            public void reason(String str) {
                WorksListPresenter.this.mPopupWindowService.centerPopupOneConfirm(((WorksListContract$View) WorksListPresenter.this.mRootView).getHActivity(), str, "确定", null);
            }

            public void share(int i, int i2, String str) {
                WorksListPresenter.this.sharePostService.sharePost(i, i2, str);
            }

            public void setTop(int i, boolean z, int i2) {
                WorksListPresenter.this.setVideoTop(i, z, i2);
            }
        });
    }

    private void setVideoTop(int i, boolean z, int i2) {
        TopVideoBean topVideoBean = new TopVideoBean();
        topVideoBean.setTop(z ^ 1);
        topVideoBean.setId(i);
        if (this.videoType == 1) {
            setLongTop(topVideoBean, z, i2);
        } else {
            setShortTop(topVideoBean, z, i2);
        }
    }

    public void setLongTop(TopVideoBean topVideoBean, final boolean z, final int i) {
        this.lVideoModelService.setLongTop(composeNoLoading(), new NetModelCallback<Boolean>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onFail(String str) {
            }

            public void onSuccess(Boolean bool) {
                ((PublicVideoPage) ((HEditBean) WorksListPresenter.this.worksItemAdapter.getData().get(i)).getData()).setTop(z ^ 1);
                WorksListPresenter.this.worksItemAdapter.notifyItemChanged(i);
            }
        }, topVideoBean);
    }

    public void setShortTop(TopVideoBean topVideoBean, final boolean z, final int i) {
        this.lVideoModelService.setShortTop(composeNoLoading(), new NetModelCallback<Boolean>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onFail(String str) {
            }

            public void onSuccess(Boolean bool) {
                ((PublicVideoPage) ((HEditBean) WorksListPresenter.this.worksItemAdapter.getData().get(i)).getData()).setTop(z ^ 1);
                WorksListPresenter.this.worksItemAdapter.notifyItemChanged(i);
            }
        }, topVideoBean);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        ((WorksListContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper$IEditListener() {
            public void deleteAll(List<HEditBean> list) {
                if (list == null) {
                    return;
                }
                if (list.size() != 0) {
                    final List arrayList = new ArrayList();
                    for (int size = list.size() - 1; size >= 0; size--) {
                        arrayList.add(Integer.valueOf(((PublicVideoPage) ((HEditBean) list.get(size)).getData()).getId()));
                    }
                    WorksListPresenter.this.mPopupWindowService.centerPopupConfirm(AppManager.getAppManager().getTopActivity(), "删除后无法复原\n确认删除作品？", new OnConfirm() {
                        public void onConfirm() {
                            WorksListPresenter.this.deleteVideo(arrayList);
                        }
                    });
                }
            }

            public void refresh() {
                WorksListPresenter.this.mAdapter.notifyDataSetChanged();
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper$IOnItemClick() {
            public void onItemClick() {
                ((WorksListContract$View) WorksListPresenter.this.mRootView).showItemSelectState();
            }
        });
        ((WorksItemAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    private void deleteVideo(final List<Integer> list) {
        ((WorksListContract$Model) this.mModel).deleteVideo(list, this.videoType).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) {
            public void onSuccessHandler(String str) throws Exception {
                ToastUtils.showShort("删除成功");
                WorksListPresenter.this.isDelete = true;
                WorksListPresenter.this.loadFirstData();
                ((WorksListContract$View) WorksListPresenter.this.mRootView).showDeleteSuccess();
                if (((WorksListContract$View) WorksListPresenter.this.mRootView).getRefreshTotalNumListener() != null) {
                    str = ((WorksListContract$View) WorksListPresenter.this.mRootView).getRefreshTotalNumListener();
                    WorksListPresenter worksListPresenter = WorksListPresenter.this;
                    str.getTotalNum(worksListPresenter.type, worksListPresenter.totalNum - list.size());
                }
            }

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

    protected void loadPageEnd() {
        super.loadPageEnd();
        ((WorksListContract$View) this.mRootView).showItemSelectState();
        this.totalNum = this.mPageEngine.getTotalCount();
        if (((WorksListContract$View) this.mRootView).getRefreshTotalNumListener() != null && !this.isDelete && this.isRefreshRequest) {
            ((WorksListContract$View) this.mRootView).getRefreshTotalNumListener().getTotalNum(this.type, this.totalNum);
            this.isRefreshRequest = false;
            this.isDelete = false;
        }
    }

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
