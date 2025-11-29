package com.seven.movie.community.mvp.p073ui.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import com.seven.movie.commonres.utils.GridLayoutDecoration;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.RefreshPageResponse;
import com.seven.movie.community.mvp.contract.CommunityViewContract;
import com.seven.movie.community.mvp.model.CommunityViewModel;
import com.seven.movie.community.mvp.p073ui.adapter.item.CommunityItemAdapter;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import com.seven.movie.community.mvp.presenter.CommunityPageViewPresenter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00070\u0003¢\u0006\u0002\b\u0004:\u00015B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J\u0006\u0010\u0019\u001a\u00020\u0017J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\u001e\u001a\u00020\u000fJ\b\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#H\u0016J\u000e\u0010&\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)J\u001a\u0010*\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010,H\u0016J\u0006\u0010-\u001a\u00020\u0017J\u0014\u0010.\u001a\u00020\u00172\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f00J\b\u00101\u001a\u00020\u0017H\u0016J\b\u00102\u001a\u00020\u0017H\u0016J\b\u00103\u001a\u00020\u0017H\u0016J\b\u00104\u001a\u00020\u0017H\u0016J\u000e\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityPageView;", "Landroid/widget/FrameLayout;", "Lcom/seven/movie/community/mvp/contract/CommunityViewContract$View;", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshLoadMoreListener;", "Lorg/jetbrains/annotations/NotNull;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataBundle", "Landroid/os/Bundle;", "mGloadingHolder", "Lcom/seven/movie/commonres/loading/Gloading$Holder;", "pageId", "", "presenter", "Lcom/seven/movie/community/mvp/presenter/CommunityPageViewPresenter;", "pullToRefreshRecyclerView", "Lcom/seven/movie/commonres/recyclerview/PullToRefreshRecyclerView;", "showUserInfo", "", "finishPullToRefresh", "", "status", "fullScrollTop", "getHActivity", "Landroid/app/Activity;", "hiddenLoading", "initData", "type", "initLoadingStatusViewIfNeed", "initView", "onLoadMore", "p0", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadRetry", C1065j.f696e, "refreshData", "refreshDataPosition", "refreshPageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshPageResponse;", "setAdapter", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setModel", "setResultData", "datas", "", "showEmptyView", "showErrorView", "showLoadingView", "showNoNetworkView", "TypeCheck", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityPageView */
/* loaded from: classes11.dex */
public final class CommunityPageView extends FrameLayout implements CommunityViewContract.View, OnRefreshLoadMoreListener {
    private HashMap _$_findViewCache;
    private Bundle dataBundle;
    private Gloading.C4088Holder mGloadingHolder;
    private int pageId;
    private CommunityPageViewPresenter presenter;
    private PullToRefreshRecyclerView pullToRefreshRecyclerView;
    private boolean showUserInfo;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityPageView$TypeCheck;", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityPageView$TypeCheck */
    /* loaded from: classes.dex */
    public @interface TypeCheck {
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

    public final void setModel() {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityPageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showUserInfo = true;
        initView();
    }

    public /* synthetic */ CommunityPageView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void initView() {
        this.pullToRefreshRecyclerView = new PullToRefreshRecyclerView(getContext(), null);
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.pullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.addItemDecoration(new GridLayoutDecoration(0, 1, (int) DeviceUtils.dpToPixel(getContext(), 8.0f)));
        }
        addView(this.pullToRefreshRecyclerView);
    }

    public static /* synthetic */ void initData$default(CommunityPageView communityPageView, Bundle bundle, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        communityPageView.initData(bundle, i);
    }

    public final void initData(@NotNull Bundle dataBundle, @TypeCheck int i) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.dataBundle = dataBundle;
        this.pageId = dataBundle.getInt(CommunityPagePresenter.DATA, 0);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        IRepositoryManager repositoryManager = ArmsUtils.obtainAppComponentFromContext(appManager.getApp()).repositoryManager();
        Intrinsics.checkNotNullExpressionValue(repositoryManager, "ArmsUtils.obtainAppCompo….app).repositoryManager()");
        this.presenter = new CommunityPageViewPresenter(new CommunityViewModel(repositoryManager), this);
        CommunityPageViewPresenter communityPageViewPresenter = this.presenter;
        if (communityPageViewPresenter != null) {
            communityPageViewPresenter.setRequestType(i);
        }
        CommunityPageViewPresenter communityPageViewPresenter2 = this.presenter;
        if (communityPageViewPresenter2 != null) {
            communityPageViewPresenter2.init(dataBundle);
        }
        initLoadingStatusViewIfNeed();
    }

    public final void refreshData(@NotNull Bundle dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.dataBundle = dataBundle;
        CommunityPageViewPresenter communityPageViewPresenter = this.presenter;
        if (communityPageViewPresenter != null) {
            communityPageViewPresenter.init(dataBundle);
        }
    }

    private final void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this.pullToRefreshRecyclerView).withRetry(new Runnable() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityPageView$initLoadingStatusViewIfNeed$1
                @Override // java.lang.Runnable
                public final void run() {
                    CommunityPageView.this.onLoadRetry();
                }
            });
            LoadEntity loadEntity = new LoadEntity("暂无数据");
            Gloading.C4088Holder holder = this.mGloadingHolder;
            if (holder != null) {
                holder.withData(loadEntity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadRetry() {
        CommunityPageViewPresenter communityPageViewPresenter = this.presenter;
        if (communityPageViewPresenter != null) {
            communityPageViewPresenter.init(this.dataBundle);
        }
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void setAdapter(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.pullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.configRecyclerView(linearLayoutManager);
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView2 = this.pullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView2 != null) {
            pullToRefreshRecyclerView2.setOnRefreshLoadMoreListener(this);
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView3 = this.pullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView3 != null) {
            pullToRefreshRecyclerView3.setAdapter(baseQuickAdapter);
        }
        PullToRefreshRecyclerView pullToRefreshRecyclerView4 = this.pullToRefreshRecyclerView;
        BaseQuickAdapter baseQuickAdapter2 = null;
        BaseQuickAdapter adapter = pullToRefreshRecyclerView4 != null ? pullToRefreshRecyclerView4.getAdapter() : null;
        if (adapter != null) {
            ((CommunityItemAdapter) adapter).showUserInfo(this.showUserInfo);
            PullToRefreshRecyclerView pullToRefreshRecyclerView5 = this.pullToRefreshRecyclerView;
            if (pullToRefreshRecyclerView5 != null) {
                baseQuickAdapter2 = pullToRefreshRecyclerView5.getAdapter();
            }
            if (baseQuickAdapter2 != null) {
                ((CommunityItemAdapter) baseQuickAdapter2).setPageId(this.pageId);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.item.CommunityItemAdapter");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.item.CommunityItemAdapter");
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.pullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.doRefresh(i);
        }
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NotNull RefreshLayout p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CommunityPageViewPresenter communityPageViewPresenter = this.presenter;
        if (communityPageViewPresenter != null) {
            communityPageViewPresenter.onLoadMore();
        }
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(@NotNull RefreshLayout p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CommunityPageViewPresenter communityPageViewPresenter = this.presenter;
        if (communityPageViewPresenter != null) {
            communityPageViewPresenter.onRefresh();
        }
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
        if (this.mGloadingHolder != null) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            if (sessionManager.isSystemStartup()) {
                Gloading.C4088Holder holder = this.mGloadingHolder;
                Intrinsics.checkNotNull(holder);
                holder.showLoadFailed();
                return;
            }
            SessionManager sessionManager2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager2.getSessionUser();
            Intrinsics.checkNotNull(sessionUser);
            Intrinsics.checkNotNullExpressionValue(sessionUser, "MMKVSessionManager.getDefault().sessionUser!!");
            if (sessionUser.isYellowState()) {
                Gloading.C4088Holder holder2 = this.mGloadingHolder;
                Intrinsics.checkNotNull(holder2);
                holder2.showGoDownload();
                return;
            }
            Gloading.C4088Holder holder3 = this.mGloadingHolder;
            Intrinsics.checkNotNull(holder3);
            holder3.showLoadFailed();
        }
    }

    public final void fullScrollTop() {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.pullToRefreshRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.scrollToPosition(0);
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

    public final void showUserInfo(boolean z) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView;
        BaseQuickAdapter adapter;
        this.showUserInfo = z;
        if (z && (pullToRefreshRecyclerView = this.pullToRefreshRecyclerView) != null && (adapter = pullToRefreshRecyclerView.getAdapter()) != null) {
            if (adapter != null) {
                ((CommunityItemAdapter) adapter).showUserInfo(z);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.item.CommunityItemAdapter");
        }
    }

    public final void refreshDataPosition(@NotNull RefreshPageResponse refreshPageResponse) {
        List<Integer> list;
        Intrinsics.checkNotNullParameter(refreshPageResponse, "refreshPageResponse");
        if (refreshPageResponse.getPosition() != -1 && this.pageId == refreshPageResponse.getPageId()) {
            PullToRefreshRecyclerView pullToRefreshRecyclerView = this.pullToRefreshRecyclerView;
            String str = null;
            BaseQuickAdapter adapter = pullToRefreshRecyclerView != null ? pullToRefreshRecyclerView.getAdapter() : null;
            if (adapter != null) {
                CommunityItemAdapter communityItemAdapter = (CommunityItemAdapter) adapter;
                MultiTypeItem multiTypeItem = communityItemAdapter.getData().get(refreshPageResponse.getPosition());
                if (multiTypeItem.getItemType() == 1) {
                    PageResponse pageResponse = (PageResponse) multiTypeItem.getData();
                    if (pageResponse != null) {
                        PageResponse pageResponse2 = refreshPageResponse.getPageResponse();
                        if (pageResponse2 == null || (list = pageResponse2.getCommunityData()) == null) {
                            list = new ArrayList<>();
                        }
                        pageResponse.setCommunityData(list);
                    }
                    if (pageResponse != null) {
                        PageResponse pageResponse3 = refreshPageResponse.getPageResponse();
                        if (pageResponse3 != null) {
                            str = pageResponse3.getM3u8Format();
                        }
                        pageResponse.setM3u8Format(str);
                    }
                    communityItemAdapter.notifyItemChanged(refreshPageResponse.getPosition());
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.item.CommunityItemAdapter");
        }
    }

    public final void setResultData(@NotNull List<Integer> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        CommunityPageViewPresenter communityPageViewPresenter = this.presenter;
        if (communityPageViewPresenter != null) {
            communityPageViewPresenter.setSearchResultData(datas);
        }
    }
}
