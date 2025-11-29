package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.view.WrapContentLinearLayoutManager;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract;
import com.seven.movie.lvideo.mvp.model.CommentVIewModel;
import com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.CommentView */
/* loaded from: classes14.dex */
public class CommentView extends BottomPopupView implements OnRefreshLoadMoreListener, CommentVIewContract.View {
    private int commentCount;
    private ImageView ivClose;
    private LinearLayout llEmpty;
    protected BaseQuickAdapter mAdapter;
    private CommentVIewPresenter mCommentVIewPresenter;
    private Context mContext;
    private PopupWindowService mPopupWindowService;
    private PullToRefreshRecyclerView rvComment;
    private TextView tvCommentCount;
    private TextView tvInput;
    private TextView tvSend;
    private int vId = 0;
    private boolean isSendBack = false;
    private boolean isAuthor = false;

    @Override // com.jess.arms.mvp.IView
    public Activity getHActivity() {
        return null;
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void hiddenLoading() {
        IView.CC.$default$hiddenLoading(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void killMyself() {
        IView.CC.$default$killMyself(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showDefaultView() {
        IView.CC.$default$showDefaultView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showEmptyView(String str) {
        IView.CC.$default$showEmptyView(this, str);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showErrorView() {
        IView.CC.$default$showErrorView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showLoadingView() {
        IView.CC.$default$showLoadingView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showMessage(@NonNull String str) {
        IView.CC.$default$showMessage(this, str);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showNoNetworkView() {
        IView.CC.$default$showNoNetworkView(this);
    }

    public CommentView(@NonNull Context context) {
        super(context);
        this.mContext = context;
        initPresenter();
    }

    public void initPresenter() {
        this.mCommentVIewPresenter = new CommentVIewPresenter(new CommentVIewModel(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager()), this);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4717R.C4724layout.comment_view;
    }

    public void setVId(int i) {
        this.vId = i;
    }

    public int getvId() {
        return this.vId;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public void isAuthor(boolean z) {
        this.isAuthor = z;
    }

    public void clearComment() {
        TextView textView = this.tvInput;
        if (textView != null) {
            textView.setText("");
            this.tvSend.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.ivClose = (ImageView) findViewById(C4717R.C4722id.iv_close);
        this.tvCommentCount = (TextView) findViewById(C4717R.C4722id.tv_comment_count);
        this.tvInput = (TextView) findViewById(C4717R.C4722id.tv_input);
        this.tvSend = (TextView) findViewById(C4717R.C4722id.tv_send);
        this.rvComment = (PullToRefreshRecyclerView) findViewById(C4717R.C4722id.ptr_recycler_view);
        this.llEmpty = (LinearLayout) findViewById(C4717R.C4722id.ll_empty);
        this.rvComment.setVisibility(0);
        this.llEmpty.setVisibility(8);
        this.rvComment.configRecyclerView(new LinearLayoutManager(this.mContext));
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$CommentView$ZnAnWX-g2iY8qmKZn_WhteWMp4g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommentView.this.lambda$init$0$CommentView(view);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.VIDEO_ID, this.vId);
        this.mCommentVIewPresenter.init(bundle);
        this.tvInput.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.CommentView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
                    CommentView.this.isSendBack = false;
                    CommentView.this.mPopupWindowService.commentInput(CommentView.this.mContext, CommentView.this.tvInput.getText().toString(), new OnInputCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.widget.CommentView.1.1
                        @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                        public /* synthetic */ void onAddFile() {
                            OnInputCallBack.CC.$default$onAddFile(this);
                        }

                        @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                        public void onConfirm(String str) {
                            CommentView.this.mCommentVIewPresenter.submitComment(str, CommentView.this.commentCount, CommentView.this.isAuthor);
                        }

                        @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                        public void onCancel(String str) {
                            if (!CommentView.this.isSendBack) {
                                CommentView.this.tvInput.setText(str);
                                CommentView.this.tvSend.setSelected(StringUtils.isNotEmpty(str));
                            }
                        }
                    });
                    return;
                }
                ToastUtils.showShort("已禁言，无法发表评论");
            }
        });
        this.tvSend.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.lvideo.mvp.ui.widget.CommentView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                String charSequence = CommentView.this.tvInput.getText().toString();
                if (StringUtils.isNotEmpty(charSequence)) {
                    SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                    if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
                        CommentView.this.mCommentVIewPresenter.submitComment(charSequence, CommentView.this.commentCount, CommentView.this.isAuthor);
                    } else {
                        ToastUtils.showShort("已禁言，无法发表评论");
                    }
                }
            }
        });
        TextView textView = this.tvCommentCount;
        textView.setText(NumberUtils.formatNumberToW(this.commentCount) + "条评论");
    }

    public /* synthetic */ void lambda$init$0$CommentView(View view) {
        dismiss();
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        this.mCommentVIewPresenter.onLoadMore();
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        this.mCommentVIewPresenter.onRefresh();
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.rvComment;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.doRefresh(i);
        }
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        this.rvComment.setAdapter(baseQuickAdapter);
        this.rvComment.setOnRefreshLoadMoreListener(this);
        initRecyclerView();
    }

    protected void initRecyclerView() {
        this.rvComment.configRecyclerView(new WrapContentLinearLayoutManager(getContext()));
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.View
    public Context getMContext() {
        return this.mContext;
    }

    @Override // com.jess.arms.mvp.IView
    public void showEmptyView() {
        this.rvComment.setVisibility(8);
        this.llEmpty.setVisibility(0);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.View
    public void submitUpdateComment(int i) {
        this.rvComment.setVisibility(0);
        this.llEmpty.setVisibility(8);
        this.commentCount = i;
        TextView textView = this.tvCommentCount;
        textView.setText(NumberUtils.formatNumberToW(i) + "条评论");
        this.isSendBack = true;
        this.tvInput.setText("");
        this.tvSend.setSelected(false);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.CommentVIewContract.View
    public void setCommentNum(int i) {
        this.commentCount = i;
        TextView textView = this.tvCommentCount;
        textView.setText(NumberUtils.formatNumberToW(i) + "条评论");
    }
}
