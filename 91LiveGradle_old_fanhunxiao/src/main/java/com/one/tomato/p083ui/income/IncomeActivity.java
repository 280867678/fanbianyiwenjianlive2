package com.one.tomato.p083ui.income;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.dialog.PaySafeCenterDialog;
import com.one.tomato.entity.BalanceBean;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.income.IncomeActivity */
/* compiled from: IncomeActivity.kt */
public final class IncomeActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private static final String INTENT_ACCOUNT_TYPE = INTENT_ACCOUNT_TYPE;
    private HashMap _$_findViewCache;
    private int accountType = 1;
    private BalanceBean balanceBean;
    private PaySafeCenterDialog paySafeCenterDialog;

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
        return R.layout.activity_my_income;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.ui.income.IncomeActivity$Companion */
    /* compiled from: IncomeActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getINTENT_ACCOUNT_TYPE() {
            return IncomeActivity.INTENT_ACCOUNT_TYPE;
        }

        public final void startActivity(Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            LoginInfo loginInfo = DBUtil.getLoginInfo();
            Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
            if (!loginInfo.isLogin()) {
                LoginActivity.Companion.startActivity(context);
                return;
            }
            Intent intent = new Intent();
            intent.setClass(context, IncomeActivity.class);
            intent.putExtra(getINTENT_ACCOUNT_TYPE(), i);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ImmersionBarUtil.init(this, (int) R.id.ll_title);
        Intent intent = getIntent();
        Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra(INTENT_ACCOUNT_TYPE, 1)) : null;
        if (valueOf != null) {
            this.accountType = valueOf.intValue();
            int i = this.accountType;
            if (i == 1) {
                ((TextView) _$_findCachedViewById(R$id.tv_title)).setText(R.string.income_title_live);
                ((TextView) _$_findCachedViewById(R$id.tv_account_avail_label)).setText(R.string.income_balance);
            } else if (i == 2) {
                ((TextView) _$_findCachedViewById(R$id.tv_title)).setText(R.string.income_title_up);
                ((TextView) _$_findCachedViewById(R$id.tv_account_avail_label)).setText(R.string.income_balance);
            } else if (i == 3) {
                ((TextView) _$_findCachedViewById(R$id.tv_title)).setText(R.string.income_title_game);
                ((TextView) _$_findCachedViewById(R$id.tv_account_avail_label)).setText(R.string.income_balance);
                TextView textView = (TextView) _$_findCachedViewById(R$id.tv_game_tip);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_game_tip");
                textView.setVisibility(0);
            } else if (i == 4) {
                ((TextView) _$_findCachedViewById(R$id.tv_title)).setText(R.string.income_title_purse);
                ((TextView) _$_findCachedViewById(R$id.right_txt)).setText(R.string.inspect_record);
                View _$_findCachedViewById = _$_findCachedViewById(R$id.view_vertical_line);
                Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById, "view_vertical_line");
                _$_findCachedViewById.setVisibility(0);
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_account_purse);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_account_purse");
                linearLayout.setVisibility(0);
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_purse_tip);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_purse_tip");
                textView2.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_account_avail_label)).setText(R.string.income_enable_amount_lable);
            } else if (i == 5) {
                ((TextView) _$_findCachedViewById(R$id.tv_title)).setText(R.string.income_title_spread);
                ((TextView) _$_findCachedViewById(R$id.tv_account_avail_label)).setText(R.string.income_balance);
            }
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        setListener();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        getIncomeAccountBalance();
    }

    private final void setListener() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_back);
        if (imageView != null) {
            imageView.setOnClickListener(new IncomeActivity$setListener$1(this));
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.right_txt);
        if (textView != null) {
            textView.setOnClickListener(new IncomeActivity$setListener$2(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_income_submit);
        if (textView2 != null) {
            textView2.setOnClickListener(new IncomeActivity$setListener$3(this));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_income_safe_center);
        if (textView3 != null) {
            textView3.setOnClickListener(new IncomeActivity$setListener$4(this));
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.rl_income_feekback);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new IncomeActivity$setListener$5(this));
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_button);
        if (textView4 != null) {
            textView4.setOnClickListener(new IncomeActivity$setListener$6(this));
        }
    }

    /* access modifiers changed from: private */
    public final void getIncomeAccountBalance() {
        ApiImplService.Companion.getApiImplService().requestIncomeAccountBalance(DBUtil.getMemberId(), this.accountType).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new IncomeActivity$getIncomeAccountBalance$1(this)).subscribe(new IncomeActivity$getIncomeAccountBalance$2(this));
    }

    /* access modifiers changed from: private */
    public final void updateViews(BalanceBean balanceBean2) {
        this.balanceBean = balanceBean2;
        if (this.accountType == 4) {
            ((TextView) _$_findCachedViewById(R$id.tv_account_avail)).setText(FormatUtil.formatTomato2RMB(balanceBean2.getCanWithdrawBalance()));
        } else {
            ((TextView) _$_findCachedViewById(R$id.tv_account_avail)).setText(FormatUtil.formatTomato2RMB(balanceBean2.getWalletBalance()));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_account_purse)).setText(FormatUtil.formatTomato2RMB(balanceBean2.getWalletBalance()));
        if (!TextUtils.isEmpty(balanceBean2.getAlipayAccount()) || !TextUtils.isEmpty(balanceBean2.getBankAccount())) {
            ((TextView) _$_findCachedViewById(R$id.tv_income_submit)).setText(R.string.income_cash_text);
        } else {
            ((TextView) _$_findCachedViewById(R$id.tv_income_submit)).setText(R.string.income_bind_alipay);
        }
    }

    /* access modifiers changed from: private */
    public final void showSafeCenterDialog() {
        if (this.balanceBean != null) {
            this.paySafeCenterDialog = new PaySafeCenterDialog(this);
            PaySafeCenterDialog paySafeCenterDialog2 = this.paySafeCenterDialog;
            if (paySafeCenterDialog2 != null) {
                paySafeCenterDialog2.setBalanceInfo(this.balanceBean);
                BalanceBean balanceBean2 = this.balanceBean;
                if (balanceBean2 != null) {
                    if (!balanceBean2.isHasSetTransactionPwd()) {
                        PaySafeCenterDialog paySafeCenterDialog3 = this.paySafeCenterDialog;
                        if (paySafeCenterDialog3 != null) {
                            paySafeCenterDialog3.hasTradePwd(false);
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        PaySafeCenterDialog paySafeCenterDialog4 = this.paySafeCenterDialog;
                        if (paySafeCenterDialog4 != null) {
                            paySafeCenterDialog4.hasTradePwd(true);
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    }
                    BalanceBean balanceBean3 = this.balanceBean;
                    if (balanceBean3 != null) {
                        if (TextUtils.isEmpty(balanceBean3.getAlipayAccount())) {
                            PaySafeCenterDialog paySafeCenterDialog5 = this.paySafeCenterDialog;
                            if (paySafeCenterDialog5 != null) {
                                paySafeCenterDialog5.hasBindAlipay(false);
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        } else {
                            PaySafeCenterDialog paySafeCenterDialog6 = this.paySafeCenterDialog;
                            if (paySafeCenterDialog6 != null) {
                                paySafeCenterDialog6.hasBindAlipay(true);
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        }
                        BalanceBean balanceBean4 = this.balanceBean;
                        if (balanceBean4 != null) {
                            if (TextUtils.isEmpty(balanceBean4.getBankAccount())) {
                                PaySafeCenterDialog paySafeCenterDialog7 = this.paySafeCenterDialog;
                                if (paySafeCenterDialog7 != null) {
                                    paySafeCenterDialog7.hasBindBank(false);
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            } else {
                                PaySafeCenterDialog paySafeCenterDialog8 = this.paySafeCenterDialog;
                                if (paySafeCenterDialog8 != null) {
                                    paySafeCenterDialog8.hasBindBank(true);
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            }
                            PaySafeCenterDialog paySafeCenterDialog9 = this.paySafeCenterDialog;
                            if (paySafeCenterDialog9 != null) {
                                paySafeCenterDialog9.show();
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void setEmptyViewState(boolean z) {
        if (!z) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.emp_recharge);
            if (linearLayout == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (linearLayout.getVisibility() == 0) {
                LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.emp_recharge);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "emp_recharge");
                linearLayout2.setVisibility(8);
                TextView textView = (TextView) _$_findCachedViewById(R$id.right_txt);
                if (textView != null) {
                    textView.setVisibility(0);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        } else {
            LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.emp_recharge);
            if (linearLayout3 == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (linearLayout3.getVisibility() == 8) {
                LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R$id.emp_recharge);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout4, "emp_recharge");
                linearLayout4.setVisibility(0);
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.right_txt);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
    }
}
