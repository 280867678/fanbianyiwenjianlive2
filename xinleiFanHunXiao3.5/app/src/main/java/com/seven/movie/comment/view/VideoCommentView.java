package com.seven.movie.comment.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.facebook.common.util.UriUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.comment.C3932R;
import com.seven.movie.comment.view.presenter.VideoCommentContract;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.slzhibo.library.http.RequestParams;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\rH\u0016J\u0006\u0010(\u001a\u00020\u001fJ\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u001fH\u0016J\u000e\u0010,\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010-\u001a\u00020\u001fH\u0002J\u0006\u0010.\u001a\u00020\u001fJ\u0010\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u001fH\u0002J\u0010\u00103\u001a\u00020\u001f2\u0006\u00100\u001a\u000201H\u0016J\u001a\u00104\u001a\u00020\u001f2\u0010\u00105\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016J\u0010\u00106\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u000e\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\rJ\u0010\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\rH\u0016J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\rH\u0016J\u0006\u0010=\u001a\u00020\u001fJ\b\u0010>\u001a\u00020\u001fH\u0016J\b\u0010?\u001a\u00020\u001fH\u0016J\u0018\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020!2\u0006\u0010\"\u001a\u00020\rH\u0016J\b\u0010B\u001a\u00020\u001fH\u0016J\b\u0010C\u001a\u00020\u001fH\u0016J\u0010\u0010D\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020!H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006G"}, m104d2 = {"Lcom/seven/movie/comment/view/VideoCommentView;", "Landroid/widget/FrameLayout;", "Lcom/seven/movie/comment/view/presenter/VideoCommentContract$View;", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshLoadMoreListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataBundle", "Landroid/os/Bundle;", "loadItemSize", "", "getLoadItemSize", "()I", "setLoadItemSize", "(I)V", "mAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "mGloadingHolder", "Lcom/seven/movie/commonres/loading/Gloading$Holder;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPullToRefreshRecyclerView", "Lcom/seven/movie/commonres/recyclerview/PullToRefreshRecyclerView;", "onCommentViewListener", "Lcom/seven/movie/comment/view/VideoCommentView$OnCommentViewListener;", "presenter", "Lcom/seven/movie/comment/view/presenter/VideoCommentViewPresenter;", "addComment", "", UriUtil.LOCAL_CONTENT_SCHEME, "", "addCommentType", "addHeaderView", "view", "Landroid/view/View;", "finishPullToRefresh", "status", "fullScrollTop", "getHActivity", "Landroid/app/Activity;", "hiddenLoading", "initData", "initLoadingStatusViewIfNeed", "initView", "onLoadMore", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadRetry", C1065j.f696e, "setAdapter", "adapter", "setCommentViewListener", "setLoadPageSize", RequestParams.PAGE_SIZE, "showAddCommentResult", "addStatus", "showCommentInfo", "replyCount", "showCommentTip", "showEmptyView", "showErrorView", "showInput", "hintText", "showLoadingView", "showNoNetworkView", "showPopupWindow", "data", "OnCommentViewListener", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class VideoCommentView extends FrameLayout implements VideoCommentContract.View, OnRefreshLoadMoreListener {
    private HashMap _$_findViewCache;
    private Bundle dataBundle;
    private int loadItemSize = 20;
    private BaseQuickAdapter<?, ?> mAdapter;
    private Gloading.C4088Holder mGloadingHolder;
    private PopupWindowService mPopupWindowService;
    private PullToRefreshRecyclerView mPullToRefreshRecyclerView;
    private OnCommentViewListener onCommentViewListener;
    private VideoCommentViewPresenter presenter;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/comment/view/VideoCommentView$OnCommentViewListener;", "", "addCommentResult", "", "addStatus", "", "showCommentInfo", "replyCount", "showInput", "hintText", "", "addCommentType", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface OnCommentViewListener {
        void addCommentResult(int i);

        void showCommentInfo(int i);

        void showInput(@NotNull String str, int i);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.jess.arms.mvp.IView
    @Nullable
    public Activity getHActivity() {
        return null;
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
    public /* synthetic */ void showMessage(@NonNull String str) {
        IView.CC.$default$showMessage(this, str);
    }

    public final int getLoadItemSize() {
        return this.loadItemSize;
    }

    public final void setLoadItemSize(int i) {
        this.loadItemSize = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCommentView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCommentView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C3932R.C3939layout.view_video_comment, (ViewGroup) this, true);
        View findViewById = findViewById(C3932R.C3937id.ptr_recycler_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.ptr_recycler_view)");
        this.mPullToRefreshRecyclerView = (PullToRefreshRecyclerView) findViewById;
    }

    public final void showCommentTip() {
        LinearLayout llCommentTip = (LinearLayout) findViewById(C3932R.C3937id.ll_comment_tip);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        String commentMarquee = sessionBrand != null ? sessionBrand.getCommentMarquee() : null;
        if (commentMarquee == null || commentMarquee.length() == 0) {
            Intrinsics.checkNotNullExpressionValue(llCommentTip, "llCommentTip");
            llCommentTip.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(llCommentTip, "llCommentTip");
        llCommentTip.setVisibility(0);
        TextView tvCommentTip = (TextView) findViewById(C3932R.C3937id.amtv_comment_tip);
        Intrinsics.checkNotNullExpressionValue(tvCommentTip, "tvCommentTip");
        tvCommentTip.setText(commentMarquee);
    }

    public final void setLoadPageSize(int i) {
        this.loadItemSize = i;
    }

    public final void addHeaderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((FrameLayout) _$_findCachedViewById(C3932R.C3937id.fl_comment_header_container)).addView(view);
    }

    public final void initData(@NotNull Bundle dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.dataBundle = dataBundle;
        showCommentTip();
        this.presenter = new VideoCommentViewPresenter(new VideoCommentContract.Model() { // from class: com.seven.movie.comment.view.VideoCommentView$initData$model$1
            @Override // com.jess.arms.mvp.IModel
            public void onDestroy() {
            }
        }, this);
        VideoCommentViewPresenter videoCommentViewPresenter = this.presenter;
        if (videoCommentViewPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoCommentViewPresenter.setLoadPageSize(this.loadItemSize);
        VideoCommentViewPresenter videoCommentViewPresenter2 = this.presenter;
        if (videoCommentViewPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoCommentViewPresenter2.init(dataBundle);
        initLoadingStatusViewIfNeed();
    }

    @Override // com.seven.movie.comment.view.presenter.VideoCommentContract.View
    public void showCommentInfo(int i) {
        OnCommentViewListener onCommentViewListener = this.onCommentViewListener;
        if (onCommentViewListener != null) {
            onCommentViewListener.showCommentInfo(i);
        }
    }

    @Override // com.seven.movie.comment.view.presenter.VideoCommentContract.View
    public void showInput(@NotNull String hintText, int i) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        OnCommentViewListener onCommentViewListener = this.onCommentViewListener;
        if (onCommentViewListener != null) {
            onCommentViewListener.showInput(hintText, i);
        }
    }

    @Override // com.seven.movie.comment.view.presenter.VideoCommentContract.View
    public void showAddCommentResult(int i) {
        OnCommentViewListener onCommentViewListener = this.onCommentViewListener;
        if (onCommentViewListener != null) {
            onCommentViewListener.addCommentResult(i);
        }
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void setAdapter(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
        }
        pullToRefreshRecyclerView.configRecyclerView(linearLayoutManager);
        PullToRefreshRecyclerView pullToRefreshRecyclerView2 = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
        }
        pullToRefreshRecyclerView2.setOnRefreshLoadMoreListener(this);
        this.mAdapter = baseQuickAdapter;
        PullToRefreshRecyclerView pullToRefreshRecyclerView3 = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
        }
        pullToRefreshRecyclerView3.setAdapter(baseQuickAdapter);
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
        }
        pullToRefreshRecyclerView.doRefresh(i);
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        VideoCommentViewPresenter videoCommentViewPresenter = this.presenter;
        if (videoCommentViewPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoCommentViewPresenter.onRefresh();
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        VideoCommentViewPresenter videoCommentViewPresenter = this.presenter;
        if (videoCommentViewPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoCommentViewPresenter.onLoadMore();
    }

    public final void addComment(@NotNull String content, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        boolean z = false;
        if (content.length() == 0) {
            ToastUtils.showShort("必须输入评论内容！");
        } else if (content.length() <= 1) {
            ToastUtils.showShort("评论内容必须多余1个字！");
        } else {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager.getSessionUser();
            if (sessionUser != null) {
                z = sessionUser.getAuth(SessionUser.AUTH_COMMENT);
            }
            if (!z) {
                showPopupWindow("成为【超级VIP】即可发表评论");
                return;
            }
            VideoCommentViewPresenter videoCommentViewPresenter = this.presenter;
            if (videoCommentViewPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            }
            videoCommentViewPresenter.addComment(content, i);
        }
    }

    private final void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            Gloading gloading = Gloading.getDefault();
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
            if (pullToRefreshRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
            }
            this.mGloadingHolder = gloading.wrap(pullToRefreshRecyclerView).withRetry(new Runnable() { // from class: com.seven.movie.comment.view.VideoCommentView$initLoadingStatusViewIfNeed$1
                @Override // java.lang.Runnable
                public final void run() {
                    VideoCommentView.this.onLoadRetry();
                }
            });
            LoadEntity loadEntity = new LoadEntity("暂无评论");
            Gloading.C4088Holder holder = this.mGloadingHolder;
            if (holder != null) {
                holder.withData(loadEntity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadRetry() {
        VideoCommentViewPresenter videoCommentViewPresenter = this.presenter;
        if (videoCommentViewPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoCommentViewPresenter.init(this.dataBundle);
    }

    @Override // com.jess.arms.mvp.IView
    public void showLoadingView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showLoading();
        }
    }

    @Override // com.jess.arms.mvp.IView
    public void showEmptyView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showEmpty();
        }
    }

    @Override // com.jess.arms.mvp.IView
    public void showErrorView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showLoadFailed();
        }
    }

    @Override // com.jess.arms.mvp.IView
    public void showNoNetworkView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showNoNetwork();
        }
    }

    @Override // com.jess.arms.mvp.IView
    public void hiddenLoading() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.hiddenView();
        }
    }

    public final void setCommentViewListener(@Nullable OnCommentViewListener onCommentViewListener) {
        this.onCommentViewListener = onCommentViewListener;
    }

    public final void fullScrollTop() {
        AppBarLayout abl_layout = (AppBarLayout) _$_findCachedViewById(C3932R.C3937id.abl_layout);
        Intrinsics.checkNotNullExpressionValue(abl_layout, "abl_layout");
        ViewGroup.LayoutParams layoutParams = abl_layout.getLayoutParams();
        if (layoutParams != null) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
                if (behavior2.getTopAndBottomOffset() != 0) {
                    behavior2.setTopAndBottomOffset(0);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
    }

    private final void showPopupWindow(String str) {
        if (this.mPopupWindowService == null) {
            this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), str, "去购买", VideoCommentView$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }
}
