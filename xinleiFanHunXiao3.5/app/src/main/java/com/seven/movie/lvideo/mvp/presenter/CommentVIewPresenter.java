package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.CommentBean;
import com.seven.movie.commonservice.lvideo.bean.CommentLikeResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentReportResponse;
import com.seven.movie.commonservice.lvideo.bean.CommentRequestBean;
import com.seven.movie.commonservice.lvideo.bean.CommentSubmitResponse;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.CommentAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

/* loaded from: classes14.dex */
public class CommentVIewPresenter extends HLWBasePagePresenter<CommentVIewContract.Model, CommentVIewContract.View, List<CommentBean>> {
    private int vId = 0;
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    protected LoadingDialog mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public CommentVIewPresenter(CommentVIewContract.Model model, CommentVIewContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new CommentAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        List data = this.mAdapter.getData();
        int id = data.size() > 0 ? ((CommentBean) data.get(data.size() - 1)).getId() : 0;
        CommentRequestBean commentRequestBean = new CommentRequestBean();
        commentRequestBean.setBusinessType(1);
        commentRequestBean.setLastId(id);
        commentRequestBean.setVodId(this.vId);
        this.mPageEngine.setParam(commentRequestBean);
        return ((CommentVIewContract.Model) this.mModel).queryComment(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<CommentBean> list) {
        int i = this.requestDataType;
        if ((i == 1 || i == 2) && list.size() > 0) {
            int commentCount = list.get(0).getCommentCount();
            ((CommentVIewContract.View) this.mRootView).setCommentNum(commentCount);
            EventBus.getDefault().post(Integer.valueOf(commentCount), EventBusHub.SVIDEO.LVIDEO_COMMENT_CHANGE);
        }
        return list;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        if (bundle != null) {
            this.vId = bundle.getInt(ApiConstant.VIDEO_ID);
        }
        super.init(bundle);
        loadFirstData();
        initOnClick();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    public void submitComment(final String str, final int i, final boolean z) {
        CommentRequestBean commentRequestBean = new CommentRequestBean();
        commentRequestBean.setBusinessType(1);
        commentRequestBean.setVodId(this.vId);
        commentRequestBean.setContent(str);
        this.mLoadingDialog.showDialog();
        ((CommentVIewContract.Model) this.mModel).submitComment(commentRequestBean).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CommentSubmitResponse>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter.1
            public void onSuccessHandler(CommentSubmitResponse commentSubmitResponse) throws Exception {
                CommentVIewPresenter.this.submitRefresh(commentSubmitResponse, str, i, z);
                CommentVIewPresenter.this.mLoadingDialog.hiddenDialog();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str2) {
                super.onErrorHandlerMsg(str2);
                CommentVIewPresenter.this.mLoadingDialog.hiddenDialog();
            }
        });
    }

    public void submitRefresh(CommentSubmitResponse commentSubmitResponse, String str, int i, boolean z) {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        CommentBean commentBean = new CommentBean();
        commentBean.setNickName(sessionUser.getNickName());
        commentBean.setAvatarUrl(sessionUser.getAvatarPath());
        commentBean.setAvatarId((int) sessionUser.getAvatarId());
        commentBean.setLikeNum(0);
        commentBean.setLikeFlag(false);
        commentBean.setContent(str);
        commentBean.setCreateTime(commentSubmitResponse.getCreateTime());
        commentBean.setId(commentSubmitResponse.getId());
        commentBean.setUserId(sessionUser.getUserId());
        commentBean.setUp(z);
        List data = this.mAdapter.getData();
        data.add(0, commentBean);
        this.mAdapter.setNewData(data);
        int i2 = i + 1;
        ((CommentVIewContract.View) this.mRootView).submitUpdateComment(i2);
        EventBus.getDefault().post(Integer.valueOf(i2), EventBusHub.SVIDEO.LVIDEO_COMMENT_CHANGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportComment(int i) {
        ((CommentVIewContract.Model) this.mModel).reportComment(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CommentReportResponse>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter.2
            public void onSuccessHandler(CommentReportResponse commentReportResponse) throws Exception {
                ToastUtils.showShort("举报成功");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void likeComment(int i, final int i2) {
        ((CommentVIewContract.Model) this.mModel).likeComment(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CommentLikeResponse>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter.3
            public void onSuccessHandler(CommentLikeResponse commentLikeResponse) throws Exception {
                if (commentLikeResponse.getOperateState() == 1) {
                    ((CommentBean) ((HLWBasePagePresenter) CommentVIewPresenter.this).mAdapter.getData().get(i2)).setLikeFlag(commentLikeResponse.isOperateType());
                    int likeNum = ((CommentBean) ((HLWBasePagePresenter) CommentVIewPresenter.this).mAdapter.getData().get(i2)).getLikeNum();
                    ((CommentBean) ((HLWBasePagePresenter) CommentVIewPresenter.this).mAdapter.getData().get(i2)).setLikeNum(commentLikeResponse.isOperateType() ? likeNum + 1 : likeNum - 1);
                    ((CommentAdapter) ((HLWBasePagePresenter) CommentVIewPresenter.this).mAdapter).refreshLike(i2);
                }
            }
        });
    }

    private void upUserInfo(int i) {
        ((CommentVIewContract.Model) this.mModel).upUserInfo(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<ShortAuthorRep>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter.4
            public void onSuccessHandler(ShortAuthorRep shortAuthorRep) throws Exception {
                if (shortAuthorRep != null) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable(ApiConstant.DATA, shortAuthorRep);
                    StartActivityUtils.upInfo(bundle);
                    return;
                }
                ToastUtils.showShort("up主不存在");
            }
        });
    }

    private void initOnClick() {
        ((CommentAdapter) this.mAdapter).setOnClickCallBack(new CommentAdapter.OnClickCallBack() { // from class: com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter.5
            @Override // com.seven.movie.lvideo.mvp.p093ui.adapter.CommentAdapter.OnClickCallBack
            public void OnLike(int i, int i2) {
                CommentVIewPresenter.this.likeComment(i, i2);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$CommentVIewPresenter$VVF1-NPJ0uAEmWuwqyjH_CDFRgg
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CommentVIewPresenter.this.lambda$initOnClick$0$CommentVIewPresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initOnClick$0$CommentVIewPresenter(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        int id = view.getId();
        if (id == C4717R.C4722id.ll_report) {
            this.mPopupWindowService.centerPopupConfirm(((CommentVIewContract.View) this.mRootView).getMContext(), "确认举报评论？", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter.6
                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                public void onConfirm() {
                    CommentVIewPresenter.this.reportComment(((CommentBean) ((HLWBasePagePresenter) CommentVIewPresenter.this).mAdapter.getData().get(i)).getId());
                }
            });
        } else if (id == C4717R.C4722id.iv_head) {
            upUserInfo(((CommentBean) this.mAdapter.getData().get(i)).getUserId());
        }
    }
}
