package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.entity.VipHistory;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.vip.adapter.VipHistoryAdapter;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipHistoryActivity */
/* compiled from: VipHistoryActivity.kt */
public final class VipHistoryActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, VipHistoryAdapter, VipHistory> {
    public static final Companion Companion = new Companion(null);

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_vip_history;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
    }

    /* renamed from: com.one.tomato.mvp.ui.vip.ui.VipHistoryActivity$Companion */
    /* compiled from: VipHistoryActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, VipHistoryActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.vip_open_history);
        }
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public VipHistoryAdapter createAdapter() {
        return new VipHistoryAdapter(this, getRecyclerView());
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        setState(getGET_LIST_REFRESH());
        setPageNo(1);
        requestList();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
        setState(getGET_LIST_LOAD());
        requestList();
    }

    private final void requestList() {
        ApiImplService.Companion.getApiImplService().requestVipHistory(DBUtil.getMemberId(), getPageNo(), getPageSize()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new VipHistoryActivity$requestList$1(this));
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        refresh();
    }
}
