package com.seven.movie.community.mvp.ui.widget.applymoive;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.mvp.IView$-CC;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\rH\u0016J\u0006\u0010$\u001a\u00020\u001fJ\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u001fH\u0016J\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010)\u001a\u00020\u001fH\u0002J\u0006\u0010*\u001a\u00020\u001fJ\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u001fH\u0002J\u0010\u0010/\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-H\u0016J\u0006\u00100\u001a\u00020\u001fJ\u001a\u00101\u001a\u00020\u001f2\u0010\u00102\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016J\u001e\u00103\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020&2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rJ\u0010\u00106\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0016\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\rJ\u0010\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\rH\u0016J\b\u0010?\u001a\u00020\u001fH\u0016J\b\u0010@\u001a\u00020\u001fH\u0016J\b\u0010A\u001a\u00020\u001fH\u0016J\b\u0010B\u001a\u00020\u001fH\u0016J\u0018\u0010C\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020&2\u0006\u0010D\u001a\u00020EH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX.¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieView;", "Landroid/widget/FrameLayout;", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieContract$View;", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshLoadMoreListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataBundle", "Landroid/os/Bundle;", "loadItemSize", "", "getLoadItemSize", "()I", "setLoadItemSize", "(I)V", "mAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "mGloadingHolder", "Lcom/seven/movie/commonres/loading/Gloading$Holder;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPullToRefreshRecyclerView", "Lcom/seven/movie/commonres/recyclerview/PullToRefreshRecyclerView;", "onApplyMovieViewListener", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMovieView$OnApplyMovieViewListener;", "presenter", "Lcom/seven/movie/community/mvp/ui/widget/applymoive/VideoApplyMoviePresenter;", "addHeaderView", "", "view", "Landroid/view/View;", "finishPullToRefresh", "status", "fullScrollTop", "getHActivity", "Landroid/app/Activity;", "hiddenLoading", "initData", "initLoadingStatusViewIfNeed", "initView", "onLoadMore", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadRetry", "onRefresh", "refreshApplyMovieData", "setAdapter", "adapter", "setApplyMovieBtn", "upId", "objId", "setApplyMovieViewListener", "setBestId", "bestId", "isEnd", "", "setLoadPageSize", "pageSize", "showApplyMovieCount", "count", "showEmptyView", "showErrorView", "showLoadingView", "showNoNetworkView", "showPopupWindow", "data", "", "OnApplyMovieViewListener", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoApplyMovieView extends FrameLayout implements VideoApplyMovieContract$View, OnRefreshLoadMoreListener {
    private HashMap _$_findViewCache;
    private Bundle dataBundle;
    private int loadItemSize = 10;
    private BaseQuickAdapter<?, ?> mAdapter;
    private Holder mGloadingHolder;
    private PopupWindowService mPopupWindowService;
    private PullToRefreshRecyclerView mPullToRefreshRecyclerView;
    private VideoApplyMovieView$OnApplyMovieViewListener onApplyMovieViewListener;
    private VideoApplyMoviePresenter presenter;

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    @Nullable
    public Activity getHActivity() {
        return null;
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

    public /* synthetic */ void showMessage(@NonNull String str) {
        IView$-CC.$default$showMessage(this, str);
    }

    public final int getLoadItemSize() {
        return this.loadItemSize;
    }

    public final void setLoadItemSize(int i) {
        this.loadItemSize = i;
    }

    public VideoApplyMovieView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        initView();
    }

    public VideoApplyMovieView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_video_apply_movie, this, true);
        View findViewById = findViewById(R.id.ptr_recycler_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.ptr_recycler_view)");
        this.mPullToRefreshRecyclerView = (PullToRefreshRecyclerView) findViewById;
    }

    public void showApplyMovieCount(int i) {
        VideoApplyMovieView$OnApplyMovieViewListener videoApplyMovieView$OnApplyMovieViewListener = this.onApplyMovieViewListener;
        if (videoApplyMovieView$OnApplyMovieViewListener != null) {
            videoApplyMovieView$OnApplyMovieViewListener.showCommentInfo(i);
        }
    }

    public final void setLoadPageSize(int i) {
        this.loadItemSize = i;
    }

    public final void addHeaderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((FrameLayout) _$_findCachedViewById(R.id.fl_comment_header_container)).addView(view);
    }

    public final void initData(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "dataBundle");
        this.dataBundle = bundle;
        this.presenter = new VideoApplyMoviePresenter(new VideoApplyMovieView$initData$model$1(), this);
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        String str = "presenter";
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        videoApplyMoviePresenter.setLoadPageSize(this.loadItemSize);
        videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        videoApplyMoviePresenter.init(bundle);
        initLoadingStatusViewIfNeed();
    }

    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
        }
        pullToRefreshRecyclerView.doRefresh(i);
    }

    public void setAdapter(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter) {
        LayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.mPullToRefreshRecyclerView;
        String str = "mPullToRefreshRecyclerView";
        if (pullToRefreshRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        pullToRefreshRecyclerView.configRecyclerView(linearLayoutManager);
        PullToRefreshRecyclerView pullToRefreshRecyclerView2 = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        pullToRefreshRecyclerView2.setOnRefreshLoadMoreListener(this);
        this.mAdapter = baseQuickAdapter;
        pullToRefreshRecyclerView2 = this.mPullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        pullToRefreshRecyclerView2.setAdapter(baseQuickAdapter);
    }

    public void onRefresh(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        refreshLayout = this.presenter;
        if (refreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        refreshLayout.onRefresh();
    }

    public void onLoadMore(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        refreshLayout = this.presenter;
        if (refreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        refreshLayout.onLoadMore();
    }

    private final void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            Gloading gloading = Gloading.getDefault();
            View view = this.mPullToRefreshRecyclerView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPullToRefreshRecyclerView");
            }
            this.mGloadingHolder = gloading.wrap(view).withRetry(new VideoApplyMovieView$initLoadingStatusViewIfNeed$1(this));
            LoadEntity loadEntity = new LoadEntity("暂无推片");
            Holder holder = this.mGloadingHolder;
            if (holder != null) {
                holder.withData(loadEntity);
            }
        }
    }

    private final void onLoadRetry() {
        VideoApplyMoviePresenter videoApplyMoviePresenter = this.presenter;
        if (videoApplyMoviePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        videoApplyMoviePresenter.init(this.dataBundle);
    }

    public void showLoadingView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showLoading();
        }
    }

    public void showEmptyView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showEmpty();
        }
    }

    public void showErrorView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showLoadFailed();
        }
    }

    public void showNoNetworkView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showNoNetwork();
        }
    }

    public void hiddenLoading() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.hiddenView();
        }
    }

    public final void fullScrollTop() {
        AppBarLayout appBarLayout = (AppBarLayout) _$_findCachedViewById(R.id.abl_layout);
        Intrinsics.checkNotNullExpressionValue(appBarLayout, "abl_layout");
        LayoutParams layoutParams = appBarLayout.getLayoutParams();
        if (layoutParams != null) {
            Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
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

    public final void setApplyMovieBtn(@NotNull Activity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "context");
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser == null || i != sessionUser.getUserId()) {
            i = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(i, str);
            i = i.getSessionUser();
            if ((i != 0 ? i.getAuth(SessionUser.AUTH_COMMENT) : 0) == 0) {
                showPopupWindow(activity, "成为【超级VIP】即可推片");
                return;
            } else {
                StartActivityUtils.startSearchApplyMovie(i2);
                return;
            }
        }
        ToastUtils.showShort("无法对自己的求片进行推片");
    }

    private final void showPopupWindow(Activity activity, String str) {
        if (this.mPopupWindowService == null) {
            this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            Context context = activity;
            String str2 = str;
            popupWindowService.centerPopupChoose(context, str2, "去购买", VideoApplyMovieView$showPopupWindow$1.INSTANCE, "取消", null);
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
        HLWBasePagePresenter hLWBasePagePresenter = this.presenter;
        if (hLWBasePagePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        hLWBasePagePresenter.onRefresh();
    }

    public final void setApplyMovieViewListener(@Nullable VideoApplyMovieView$OnApplyMovieViewListener videoApplyMovieView$OnApplyMovieViewListener) {
        this.onApplyMovieViewListener = videoApplyMovieView$OnApplyMovieViewListener;
    }
}
