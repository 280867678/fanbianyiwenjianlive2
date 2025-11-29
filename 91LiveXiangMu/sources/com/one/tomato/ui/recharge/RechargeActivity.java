package com.one.tomato.ui.recharge;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.ui.income.IncomeActivity;
import com.one.tomato.ui.income.InspectRecordActivity;
import com.one.tomato.ui.recharge.RechargeFragment;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeActivity.kt */
/* loaded from: classes3.dex */
public final class RechargeActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private RechargeFragment rechargeFragment;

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
        return R.layout.activity_recharge;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: RechargeActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, RechargeActivity.class);
            context.startActivity(intent);
        }
    }

    public final RechargeFragment getRechargeFragment() {
        return this.rechargeFragment;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        BaseApplication application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        if (Intrinsics.areEqual(application.getApkChannelId(), "018")) {
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_withdraw);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_avail_withdraw);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_avail_balance_hint);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_avail_balance);
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_balance_hint);
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_balance);
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.tv_record);
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = (TextView) _$_findCachedViewById(R$id.tv_balance_hint_018);
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = (TextView) _$_findCachedViewById(R$id.tv_balance_018);
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            TextView textView10 = (TextView) _$_findCachedViewById(R$id.tv_record_018);
            if (textView10 != null) {
                textView10.setVisibility(0);
            }
        }
        addListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        getRechargeAccountBalance();
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkExpressionValueIsNotNull(beginTransaction, "supportFragmentManager.beginTransaction()");
        RechargeFragment.Companion companion = RechargeFragment.Companion;
        this.rechargeFragment = companion.getInstance(companion.getBUSINESS_TYPE_PURSE());
        RechargeFragment rechargeFragment = this.rechargeFragment;
        if (rechargeFragment != null) {
            beginTransaction.add(R.id.framelayout, rechargeFragment);
            beginTransaction.commitAllowingStateLoss();
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeActivity$addListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeActivity.this.finish();
            }
        });
        ((TextView) _$_findCachedViewById(R$id.tv_withdraw)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeActivity$addListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                IncomeActivity.Companion companion = IncomeActivity.Companion;
                mContext = RechargeActivity.this.getMContext();
                if (mContext != null) {
                    companion.startActivity(mContext, 4);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        ((TextView) _$_findCachedViewById(R$id.tv_record)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeActivity$addListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = RechargeActivity.this.getMContext();
                if (mContext != null) {
                    RechargeRecordActivity.startActivity(mContext, 0);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_record_018);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeActivity$addListener$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    mContext = RechargeActivity.this.getMContext();
                    if (mContext != null) {
                        RechargeRecordActivity.startActivity(mContext, 0);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            });
        }
        ((TextView) _$_findCachedViewById(R$id.tv_avail_withdraw)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeActivity$addListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                InspectRecordActivity.Companion companion = InspectRecordActivity.Companion;
                mContext = RechargeActivity.this.getMContext();
                if (mContext != null) {
                    companion.startActivity(mContext);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_recharge_confirm);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeActivity$addListener$6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RechargeFragment rechargeFragment = RechargeActivity.this.getRechargeFragment();
                    if (rechargeFragment != null) {
                        rechargeFragment.rechargeConfirmDialog();
                    }
                }
            });
        }
    }

    public final void getRechargeAccountBalance() {
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<RechargeAccount>() { // from class: com.one.tomato.ui.recharge.RechargeActivity$getRechargeAccountBalance$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable e) {
                Intrinsics.checkParameterIsNotNull(e, "e");
            }

            public void onResult(RechargeAccount bean) {
                Intrinsics.checkParameterIsNotNull(bean, "bean");
                ((TextView) RechargeActivity.this._$_findCachedViewById(R$id.tv_balance)).setText(FormatUtil.formatTomato2RMB(String.valueOf(bean.balance)));
                TextView textView = (TextView) RechargeActivity.this._$_findCachedViewById(R$id.tv_balance_018);
                if (textView != null) {
                    textView.setText(FormatUtil.formatTomato2RMB(String.valueOf(bean.balance)));
                }
                ((TextView) RechargeActivity.this._$_findCachedViewById(R$id.tv_avail_balance)).setText(FormatUtil.formatTomato2RMB(String.valueOf(bean.withdrawPassBalance)));
            }
        });
    }
}
