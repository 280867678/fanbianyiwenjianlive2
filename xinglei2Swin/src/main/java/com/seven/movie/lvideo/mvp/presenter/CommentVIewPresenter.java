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
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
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
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract$Model;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract$View;
import com.seven.movie.lvideo.mvp.ui.adapter.CommentAdapter;
import com.seven.movie.lvideo.mvp.ui.adapter.CommentAdapter$OnClickCallBack;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

public class CommentVIewPresenter extends HLWBasePagePresenter<CommentVIewContract$Model, CommentVIewContract$View, List<CommentBean>> {
    protected LoadingDialog mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private int vId = null;

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public CommentVIewPresenter(CommentVIewContract$Model commentVIewContract$Model, CommentVIewContract$View commentVIewContract$View) {
        super(commentVIewContract$Model, commentVIewContract$View);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new CommentAdapter();
    }

    protected Observable exePageRequest() {
        List data = this.mAdapter.getData();
        int id = data.size() > 0 ? ((CommentBean) data.get(data.size() - 1)).getId() : 0;
        CommentRequestBean commentRequestBean = new CommentRequestBean();
        commentRequestBean.setBusinessType(1);
        commentRequestBean.setLastId(id);
        commentRequestBean.setVodId(this.vId);
        this.mPageEngine.setParam(commentRequestBean);
        return ((CommentVIewContract$Model) this.mModel).queryComment(this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<CommentBean> list) {
        int i = this.requestDataType;
        if ((i == 1 || i == 2) && list.size() > 0) {
            i = ((CommentBean) list.get(0)).getCommentCount();
            ((CommentVIewContract$View) this.mRootView).setCommentNum(i);
            EventBus.getDefault().post(Integer.valueOf(i), SVIDEO.LVIDEO_COMMENT_CHANGE);
        }
        return list;
    }

    public void init(Bundle bundle) {
        if (bundle != null) {
            this.vId = bundle.getInt(ApiConstant.VIDEO_ID);
        }
        super.init(bundle);
        loadFirstData();
        initOnClick();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    public void submitComment(String str, int i, boolean z) {
        CommentRequestBean commentRequestBean = new CommentRequestBean();
        commentRequestBean.setBusinessType(1);
        commentRequestBean.setVodId(this.vId);
        commentRequestBean.setContent(str);
        this.mLoadingDialog.showDialog();
        final String str2 = str;
        final int i2 = i;
        final boolean z2 = z;
        ((CommentVIewContract$Model) this.mModel).submitComment(commentRequestBean).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CommentSubmitResponse>(this.mApplication) {
            public void onSuccessHandler(CommentSubmitResponse commentSubmitResponse) throws Exception {
                CommentVIewPresenter.this.submitRefresh(commentSubmitResponse, str2, i2, z2);
                CommentVIewPresenter.this.mLoadingDialog.hiddenDialog();
            }

            public void onErrorHandlerMsg(@NotNull String str) {
                super.onErrorHandlerMsg(str);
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
        commentSubmitResponse = this.mAdapter.getData();
        commentSubmitResponse.add(0, commentBean);
        this.mAdapter.setNewData(commentSubmitResponse);
        i++;
        ((CommentVIewContract$View) this.mRootView).submitUpdateComment(i);
        EventBus.getDefault().post(Integer.valueOf(i), SVIDEO.LVIDEO_COMMENT_CHANGE);
    }

    private void reportComment(int i) {
        ((CommentVIewContract$Model) this.mModel).reportComment(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CommentReportResponse>(this.mApplication) {
            public void onSuccessHandler(CommentReportResponse commentReportResponse) throws Exception {
                ToastUtils.showShort("举报成功");
            }
        });
    }

    private void likeComment(int i, final int i2) {
        ((CommentVIewContract$Model) this.mModel).likeComment(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CommentLikeResponse>(this.mApplication) {
            public void onSuccessHandler(CommentLikeResponse commentLikeResponse) throws Exception {
                if (commentLikeResponse.getOperateState() == 1) {
                    ((CommentBean) CommentVIewPresenter.this.mAdapter.getData().get(i2)).setLikeFlag(commentLikeResponse.isOperateType());
                    int likeNum = ((CommentBean) CommentVIewPresenter.this.mAdapter.getData().get(i2)).getLikeNum();
                    ((CommentBean) CommentVIewPresenter.this.mAdapter.getData().get(i2)).setLikeNum(commentLikeResponse.isOperateType() != null ? likeNum + 1 : likeNum - 1);
                    ((CommentAdapter) CommentVIewPresenter.this.mAdapter).refreshLike(i2);
                }
            }
        });
    }

    private void upUserInfo(int i) {
        ((CommentVIewContract$Model) this.mModel).upUserInfo(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<ShortAuthorRep>(this.mApplication) {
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
        ((CommentAdapter) this.mAdapter).setOnClickCallBack(new CommentAdapter$OnClickCallBack() {
            public void OnLike(int i, int i2) {
                CommentVIewPresenter.this.likeComment(i, i2);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$CommentVIewPresenter$VVF1-NPJ0uAEmWuwqyjH_CDFRgg());
    }

    public /* synthetic */ void lambda$initOnClick$0$CommentVIewPresenter(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        baseQuickAdapter = view.getId();
        if (baseQuickAdapter == R.id.ll_report) {
            this.mPopupWindowService.centerPopupConfirm(((CommentVIewContract$View) this.mRootView).getMContext(), "确认举报评论？", new OnConfirm() {
                public void onConfirm() {
                    CommentVIewPresenter.this.reportComment(((CommentBean) CommentVIewPresenter.this.mAdapter.getData().get(i)).getId());
                }
            });
        } else if (baseQuickAdapter == R.id.iv_head) {
            upUserInfo(((CommentBean) this.mAdapter.getData().get(i)).getUserId());
        }
    }
}
