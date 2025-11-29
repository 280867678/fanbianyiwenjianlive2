package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.bean.OrderPaymentp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.FeedBackOrderAdapter;
import com.seven.movie.user.mvp.contract.FeedBackOrderContract;
import com.seven.movie.user.mvp.presenter.FeedBackOrderPresenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackOrderComponent;
import com.seven.movie.user.p112di.module.FeedBackOrderModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.USER_FEEDBACK_ORDER)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u0006\u0010\u001e\u001a\u00020\u0013J\u0006\u0010\u001f\u001a\u00020\u0013J\u0018\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\u0013H\u0014J\b\u0010%\u001a\u00020\u0013H\u0014J\b\u0010&\u001a\u00020\u0013H\u0016J\b\u0010'\u001a\u00020\u0013H\u0016J\b\u0010(\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020\u0013H\u0016J\b\u0010*\u001a\u00020\u0013H\u0016J\u0018\u0010+\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016J\u0010\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020.H\u0016J\u0006\u0010/\u001a\u00020\u0013J\b\u00100\u001a\u00020\u0013H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u00061"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/FeedBackOrderActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/FeedBackOrderPresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackOrderContract$View;", "Lcom/seven/movie/commonres/recyclerview/MyRecyclerView$OnRefreshListener;", "()V", "feedBackOrderAdapter", "Lcom/seven/movie/user/mvp/adapter/FeedBackOrderAdapter;", "getFeedBackOrderAdapter", "()Lcom/seven/movie/user/mvp/adapter/FeedBackOrderAdapter;", "setFeedBackOrderAdapter", "(Lcom/seven/movie/user/mvp/adapter/FeedBackOrderAdapter;)V", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setMLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "addData", "", "data", "", "Lcom/seven/movie/commonservice/user/bean/OrderPaymentp;", "addFooter", "footerView", "Landroid/view/View;", "addHeader", "headView", "getLayoutId", "", "initEmpty", "initRecyclerView", "initRequest", "isShowLoading", "", "isRefresh", "initTitleBarView", "initWidget", "killMyself", "onLoadMoreData", "onRefreshData", "onRefreshErrorData", "onRefreshNoData", "setData", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showError", "showLoadingView", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackOrderActivity */
/* loaded from: classes6.dex */
public final class FeedBackOrderActivity extends HLWBaseActivity<FeedBackOrderPresenter> implements FeedBackOrderContract.View, MyRecyclerView.OnRefreshListener {
    private HashMap _$_findViewCache;
    @Nullable
    private FeedBackOrderAdapter feedBackOrderAdapter;
    @Nullable
    private LinearLayoutManager mLayoutManager;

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

    @Nullable
    public final FeedBackOrderAdapter getFeedBackOrderAdapter() {
        return this.feedBackOrderAdapter;
    }

    public final void setFeedBackOrderAdapter(@Nullable FeedBackOrderAdapter feedBackOrderAdapter) {
        this.feedBackOrderAdapter = feedBackOrderAdapter;
    }

    @Nullable
    public final LinearLayoutManager getMLayoutManager() {
        return this.mLayoutManager;
    }

    public final void setMLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.mLayoutManager = linearLayoutManager;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerFeedBackOrderComponent.builder().appComponent(appComponent).feedBackOrderModule(new FeedBackOrderModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_feedbackorder;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("请选择订单号");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initRecyclerView();
    }

    public final void initRecyclerView() {
        initEmpty();
        this.feedBackOrderAdapter = new FeedBackOrderAdapter();
        this.mLayoutManager = new LinearLayoutManager(this);
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).setLayoutManager(this.mLayoutManager);
        MyRecyclerView rv_list = (MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setAdapter(this.feedBackOrderAdapter);
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).setPageNum(10);
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).setListener(this);
        FeedBackOrderAdapter feedBackOrderAdapter = this.feedBackOrderAdapter;
        if (feedBackOrderAdapter != null) {
            feedBackOrderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.FeedBackOrderActivity$initRecyclerView$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    List<OrderPaymentp> data;
                    OrderPaymentp orderPaymentp;
                    EventBus eventBus = EventBus.getDefault();
                    FeedBackOrderAdapter feedBackOrderAdapter2 = FeedBackOrderActivity.this.getFeedBackOrderAdapter();
                    eventBus.post((feedBackOrderAdapter2 == null || (data = feedBackOrderAdapter2.getData()) == null || (orderPaymentp = data.get(i)) == null) ? null : orderPaymentp.getId(), EventBusHub.FEEDBACK_ORDER_ID);
                    FeedBackOrderActivity.this.killMyself();
                }
            });
        }
    }

    public final void initEmpty() {
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).showBtnEmpty(false);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackOrderContract.View
    public void setData(@Nullable List<OrderPaymentp> list) {
        MyRecyclerView rv_list = (MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackOrderContract.View
    public void addData(@Nullable List<OrderPaymentp> list) {
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).setMoreData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackOrderContract.View
    public void addHeader(@NotNull View headView) {
        Intrinsics.checkNotNullParameter(headView, "headView");
        FeedBackOrderAdapter feedBackOrderAdapter = this.feedBackOrderAdapter;
        if (feedBackOrderAdapter != null) {
            feedBackOrderAdapter.addHeaderView(headView);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackOrderContract.View
    public void addFooter(@NotNull View footerView) {
        Intrinsics.checkNotNullParameter(footerView, "footerView");
        FeedBackOrderAdapter feedBackOrderAdapter = this.feedBackOrderAdapter;
        if (feedBackOrderAdapter != null) {
            feedBackOrderAdapter.addFooterView(footerView);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    private final void initRequest(boolean z, boolean z2) {
        FeedBackOrderPresenter feedBackOrderPresenter = (FeedBackOrderPresenter) this.mPresenter;
        if (feedBackOrderPresenter != null) {
            feedBackOrderPresenter.getOrderList(z, z2);
        }
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshData() {
        initRequest(false, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onLoadMoreData() {
        initRequest(false, false);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshNoData() {
        initRequest(true, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshErrorData() {
        initRequest(true, true);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).showEmptyView(1);
    }

    public final void showError() {
        ((MyRecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_list)).showEmptyView(3);
    }
}
