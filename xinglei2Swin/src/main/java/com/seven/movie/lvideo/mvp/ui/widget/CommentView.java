package com.seven.movie.lvideo.mvp.ui.widget;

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
import com.jess.arms.mvp.IView$-CC;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.view.WrapContentLinearLayoutManager;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack.-CC;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.CommentVIewContract$View;
import com.seven.movie.lvideo.mvp.model.CommentVIewModel;
import com.seven.movie.lvideo.mvp.presenter.CommentVIewPresenter;

public class CommentView extends BottomPopupView implements OnRefreshLoadMoreListener, CommentVIewContract$View {
    private int commentCount;
    private boolean isAuthor = false;
    private boolean isSendBack = false;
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

    public Activity getHActivity() {
        return null;
    }

    public /* synthetic */ void hiddenLoading() {
        IView$-CC.$default$hiddenLoading(this);
    }

    public /* synthetic */ void killMyself() {
        IView$-CC.$default$killMyself(this);
    }

    public /* synthetic */ void showDefaultView() {
        IView$-CC.$default$showDefaultView(this);
    }

    public /* synthetic */ void showEmptyView(String str) {
        IView$-CC.$default$showEmptyView(this, str);
    }

    public /* synthetic */ void showErrorView() {
        IView$-CC.$default$showErrorView(this);
    }

    public /* synthetic */ void showLoadingView() {
        IView$-CC.$default$showLoadingView(this);
    }

    public /* synthetic */ void showMessage(@NonNull String str) {
        IView$-CC.$default$showMessage(this, str);
    }

    public /* synthetic */ void showNoNetworkView() {
        IView$-CC.$default$showNoNetworkView(this);
    }

    public CommentView(@NonNull Context context) {
        super(context);
        this.mContext = context;
        initPresenter();
    }

    public void initPresenter() {
        this.mCommentVIewPresenter = new CommentVIewPresenter(new CommentVIewModel(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager()), this);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
    }

    protected int getImplLayoutId() {
        return R.layout.comment_view;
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

    protected void init() {
        super.init();
        this.ivClose = (ImageView) findViewById(R.id.iv_close);
        this.tvCommentCount = (TextView) findViewById(R.id.tv_comment_count);
        this.tvInput = (TextView) findViewById(R.id.tv_input);
        this.tvSend = (TextView) findViewById(R.id.tv_send);
        this.rvComment = (PullToRefreshRecyclerView) findViewById(R.id.ptr_recycler_view);
        this.llEmpty = (LinearLayout) findViewById(R.id.ll_empty);
        this.rvComment.setVisibility(0);
        this.llEmpty.setVisibility(8);
        this.rvComment.configRecyclerView(new LinearLayoutManager(this.mContext));
        this.ivClose.setOnClickListener(new -$$Lambda$CommentView$ZnAnWX-g2iY8qmKZn_WhteWMp4g(this));
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.VIDEO_ID, this.vId);
        this.mCommentVIewPresenter.init(bundle);
        this.tvInput.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                view = SessionManager.getDefault().getSessionUser();
                if (view == null || view.getForbiddenState() != 1) {
                    CommentView.this.isSendBack = false;
                    CommentView.this.mPopupWindowService.commentInput(CommentView.this.mContext, CommentView.this.tvInput.getText().toString(), new OnInputCallBack() {
                        public /* synthetic */ void onAddFile() {
                            -CC.$default$onAddFile(this);
                        }

                        public void onConfirm(String str) {
                            CommentView.this.mCommentVIewPresenter.submitComment(str, CommentView.this.commentCount, CommentView.this.isAuthor);
                        }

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
        this.tvSend.setOnClickListener(new HOnClickListener(1000) {
            public void onMultiClick(View view) {
                view = CommentView.this.tvInput.getText().toString();
                if (StringUtils.isNotEmpty(view)) {
                    SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                    if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
                        CommentView.this.mCommentVIewPresenter.submitComment(view, CommentView.this.commentCount, CommentView.this.isAuthor);
                    } else {
                        ToastUtils.showShort("已禁言，无法发表评论");
                    }
                }
            }
        });
        TextView textView = this.tvCommentCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(NumberUtils.formatNumberToW(this.commentCount));
        stringBuilder.append("条评论");
        textView.setText(stringBuilder.toString());
    }

    public /* synthetic */ void lambda$init$0$CommentView(View view) {
        dismiss();
    }

    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        this.mCommentVIewPresenter.onLoadMore();
    }

    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        this.mCommentVIewPresenter.onRefresh();
    }

    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.rvComment;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.doRefresh(i);
        }
    }

    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        this.rvComment.setAdapter(baseQuickAdapter);
        this.rvComment.setOnRefreshLoadMoreListener(this);
        initRecyclerView();
    }

    protected void initRecyclerView() {
        this.rvComment.configRecyclerView(new WrapContentLinearLayoutManager(getContext()));
    }

    public Context getMContext() {
        return this.mContext;
    }

    public void showEmptyView() {
        this.rvComment.setVisibility(8);
        this.llEmpty.setVisibility(0);
    }

    public void submitUpdateComment(int i) {
        this.rvComment.setVisibility(0);
        this.llEmpty.setVisibility(8);
        this.commentCount = i;
        TextView textView = this.tvCommentCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(NumberUtils.formatNumberToW(i));
        stringBuilder.append("条评论");
        textView.setText(stringBuilder.toString());
        this.isSendBack = true;
        this.tvInput.setText("");
        this.tvSend.setSelected(false);
    }

    public void setCommentNum(int i) {
        this.commentCount = i;
        TextView textView = this.tvCommentCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(NumberUtils.formatNumberToW(i));
        stringBuilder.append("条评论");
        textView.setText(stringBuilder.toString());
    }
}
