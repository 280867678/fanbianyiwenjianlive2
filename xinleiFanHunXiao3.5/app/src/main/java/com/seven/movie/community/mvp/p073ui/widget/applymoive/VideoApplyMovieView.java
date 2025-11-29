package com.seven.movie.community.mvp.p073ui.widget.applymoive;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.mvp.IView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.applymoive.VideoApplyMovieContract;
import com.slzhibo.library.http.RequestParams;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\rH\u0016J\u0006\u0010$\u001a\u00020\u001fJ\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u001fH\u0016J\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010)\u001a\u00020\u001fH\u0002J\u0006\u0010*\u001a\u00020\u001fJ\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u001fH\u0002J\u0010\u0010/\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-H\u0016J\u0006\u00100\u001a\u00020\u001fJ\u001a\u00101\u001a\u00020\u001f2\u0010\u00102\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016J\u001e\u00103\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020&2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rJ\u0010\u00106\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0016\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\rJ\u0010\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\rH\u0016J\b\u0010?\u001a\u00020\u001fH\u0016J\b\u0010@\u001a\u00020\u001fH\u0016J\b\u0010A\u001a\u00020\u001fH\u0016J\b\u0010B\u001a\u00020\u001fH\u0016J\u0018\u0010C\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020&2\u0006\u0010D\u001a\u00020EH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006G"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieView;", "Landroid/widget/FrameLayout;", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshLoadMoreListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataBundle", "Landroid/os/Bundle;", "loadItemSize", "", "getLoadItemSize", "()I", "setLoadItemSize", "(I)V", "mAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "mGloadingHolder", "Lcom/seven/movie/commonres/loading/Gloading$Holder;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPullToRefreshRecyclerView", "Lcom/seven/movie/commonres/recyclerview/PullToRefreshRecyclerView;", "onApplyMovieViewListener", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieView$OnApplyMovieViewListener;", "presenter", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMoviePresenter;", "addHeaderView", "", "view", "Landroid/view/View;", "finishPullToRefresh", "status", "fullScrollTop", "getHActivity", "Landroid/app/Activity;", "hiddenLoading", "initData", "initLoadingStatusViewIfNeed", "initView", "onLoadMore", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadRetry", C1065j.f696e, "refreshApplyMovieData", "setAdapter", "adapter", "setApplyMovieBtn", "upId", "objId", "setApplyMovieViewListener", "setBestId", "bestId", "isEnd", "", "setLoadPageSize", RequestParams.PAGE_SIZE, "showApplyMovieCount", "count", "showEmptyView", "showErrorView", "showLoadingView", "showNoNetworkView", "showPopupWindow", "data", "", "OnApplyMovieViewListener", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMovieView */
/* loaded from: classes11.dex */
public final class VideoApplyMovieView extends FrameLayout implements VideoApplyMovieContract.View, OnRefreshLoadMoreListener {
    private HashMap _$_findViewCache;
    private Bundle dataBundle;
    private int loadItemSize = 10;
    private BaseQuickAdapter<?, ?> mAdapter;
    private Gloading.C4088Holder mGloadingHolder;
    private PopupWindowService mPopupWindowService;
    private PullToRefreshRecyclerView mPullToRefreshRecyclerView;
    private OnApplyMovieViewListener onApplyMovieViewListener;
    private VideoApplyMoviePresenter presenter;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieView$OnApplyMovieViewListener;", "", "showCommentInfo", "", "count", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMovieView$OnApplyMovieViewListener */
    /* loaded from: classes11.dex */
    public interface OnApplyMovieViewListener {
        void showCommentInfo(int i);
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
    public VideoApplyMovieView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoApplyMovieView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.view_video_apply_movie, (ViewGroup) this, true);
        View findViewById = findViewById(C4334R.C4339id.ptr_recycler_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.ptr_recycler_view)");
        this.mPullToRefreshRecyclerView = (PullToRefreshRecyclerView) findViewById;
    }

    @Override // com.seven.movie.community.mvp.p073ui.widget.applymoive.VideoApplyMovieContract.View
    public void showApplyMovieCount(int i) {
        OnApplyMovieViewListener onApplyMovieViewListener = this.onApplyMovieViewListener;
        if (onApplyMovieViewListener != null) {
            onApplyMovieViewListener.showCommentInfo(i);
        }
    }

    public final void setLoadPageSize(int i) {
        this.loadItemSize = i;
    }

    public final void addHeaderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_comment_header_container)).addView(view);
    }

    public final void initData(@NotNull Bundle dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.dataBundle = dataBundle;
        this.presenter = new VideoApplyMoviePresenter(new VideoApplyMovieContract.Model() { // from class: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMovieView$initData$model$1
            @Override // com.jess.arms.mvp.IModel
            public void onDestroy() {
            }
        }, this);
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.setLoadPageSize(this.loadItemSize);
        VideoApplyMoviePresenter videoApplyMoviePresenter2 = this.presenter;
        if (videoApplyMoviePresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter2.init(dataBundle);
        initLoadingStatusViewIfNeed();
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
        }
        pullToRefreshRecyclerView.doRefresh(i);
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

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.onRefresh();
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.onLoadMore();
    }

    private final void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            Gloading gloading = Gloading.getDefault();
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
            if (pullToRefreshRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
            }
            this.mGloadingHolder = gloading.wrap(pullToRefreshRecyclerView).withRetry(new Runnable() { // from class: com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMovieView$initLoadingStatusViewIfNeed$1
                @Override // java.lang.Runnable
                public final void run() {
                    VideoApplyMovieView.this.onLoadRetry();
                }
            });
            LoadEntity loadEntity = new LoadEntity("暂无推片");
            Gloading.C4088Holder holder = this.mGloadingHolder;
            if (holder != null) {
                holder.withData(loadEntity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadRetry() {
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.init(this.dataBundle);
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

    public final void fullScrollTop() {
        AppBarLayout abl_layout = (AppBarLayout) _$_findCachedViewById(C4334R.C4339id.abl_layout);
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

    public final void setApplyMovieBtn(@NotNull Activity context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        if (sessionUser == null || i != sessionUser.getUserId()) {
            SessionManager sessionManager2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser2 = sessionManager2.getSessionUser();
            if (!(sessionUser2 != null ? sessionUser2.getAuth(SessionUser.AUTH_COMMENT) : false)) {
                showPopupWindow(context, "成为【超级VIP】即可推片");
            } else {
                StartActivityUtils.startSearchApplyMovie(i2);
            }
        } else {
            ToastUtils.showShort("无法对自己的求片进行推片");
        }
    }

    private final void showPopupWindow(Activity activity, String str) {
        if (this.mPopupWindowService == null) {
            this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.centerPopupChoose(activity, str, "去购买", VideoApplyMovieView$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    public final void setBestId(int i, boolean z) {
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.setBestId(i, z);
    }

    public final void refreshApplyMovieData() {
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.onRefresh();
    }

    public final void setApplyMovieViewListener(@Nullable OnApplyMovieViewListener onApplyMovieViewListener) {
        this.onApplyMovieViewListener = onApplyMovieViewListener;
    }
}
