package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.content.Intent;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.adapter.RechargeExGameAdapter;
import com.one.tomato.dialog.RechargeExGameDialog;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity extends MvpBaseRecyclerViewActivity<IBaseView, MvpBasePresenter<IBaseView>, RechargeExGameAdapter, RechargeExGame> implements RechargeExGameDialog.RechargeExGameListener {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private RechargeAccount rechargeAccount;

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_recharge_ex_game;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
    }

    public static final /* synthetic */ RechargeExGameAdapter access$getAdapter$p(RechargeExGameActivity rechargeExGameActivity) {
        return (RechargeExGameAdapter) rechargeExGameActivity.getAdapter();
    }

    /* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$Companion */
    /* compiled from: RechargeExGameActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, RechargeExGameActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.recharge_ex);
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(0);
        }
        TextView rightTV2 = getRightTV();
        if (rightTV2 != null) {
            rightTV2.setText(R.string.income_sub_title);
        }
        SmartRefreshLayout refreshLayout = getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.autoRefresh();
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getMContext(), 2));
        }
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getMContext());
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_9);
        builder.setVerticalSpan(R.dimen.dimen_8);
        GridItemDecoration build = builder.build();
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(build);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        addListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public RechargeExGameAdapter createAdapter() {
        return new RechargeExGameAdapter(this, getRecyclerView());
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        requestData();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        requestData();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        getRechargeAccountBalance(false);
    }

    /* access modifiers changed from: private */
    public final void requestData() {
        getRechargeAccountBalance(false);
        requestList();
    }

    private final void addListener() {
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setOnClickListener(new RechargeExGameActivity$addListener$1(this));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_recycle)).setOnClickListener(new RechargeExGameActivity$addListener$2(this));
        ((TextView) _$_findCachedViewById(R$id.tv_recharge)).setOnClickListener(new RechargeExGameActivity$addListener$3(this));
        RechargeExGameAdapter rechargeExGameAdapter = (RechargeExGameAdapter) getAdapter();
        if (rechargeExGameAdapter != null) {
            rechargeExGameAdapter.setOnRechargeExTypeListener(new RechargeExGameActivity$addListener$4(this));
        }
    }

    public final void getRechargeAccountBalance(boolean z) {
        if (z) {
            showWaitingDialog();
        }
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeExGameActivity$getRechargeAccountBalance$1(this));
    }

    public final void requestList() {
        ApiImplService.Companion.getApiImplService().requestExGameList(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeExGameActivity$requestList$1(this));
    }

    /* access modifiers changed from: private */
    public final void requestRecycleAll() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestRecycleAll(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeExGameActivity$requestRecycleAll$1(this));
    }

    /* access modifiers changed from: private */
    public final void showRechargeExGameDialog(RechargeExGame rechargeExGame, int i) {
        new RechargeExGameDialog(this, 1, this.rechargeAccount, rechargeExGame, i, this);
    }

    @Override // com.one.tomato.dialog.RechargeExGameDialog.RechargeExGameListener
    public void rechargeExGameStart() {
        showWaitingDialog();
    }

    @Override // com.one.tomato.dialog.RechargeExGameDialog.RechargeExGameListener
    public void rechargeExGameSuccess(RechargeExGame rechargeExGame, int i, String str) {
        Intrinsics.checkParameterIsNotNull(rechargeExGame, "rechargeExGame");
        Intrinsics.checkParameterIsNotNull(str, "inputStr");
        hideWaitingDialog();
        ToastUtil.showCenterToast((int) R.string.recharge_ex_success);
        double parseDouble = Double.parseDouble(str);
        if (i == 1) {
            rechargeExGame.balance -= parseDouble * ((double) 100);
        } else if (i == 2) {
            rechargeExGame.balance += parseDouble * ((double) 100);
        }
        RechargeExGameAdapter rechargeExGameAdapter = (RechargeExGameAdapter) getAdapter();
        if (rechargeExGameAdapter != null) {
            rechargeExGameAdapter.setRechargeExGame(rechargeExGame);
        }
        getRechargeAccountBalance(false);
    }

    @Override // com.one.tomato.dialog.RechargeExGameDialog.RechargeExGameListener
    public void rechargeExGameFail() {
        hideWaitingDialog();
    }
}
