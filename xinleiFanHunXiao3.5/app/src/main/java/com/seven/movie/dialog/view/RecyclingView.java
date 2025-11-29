package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.interfaces.XPopupCallback;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001+B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0005H\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0014J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0002J \u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0007H\u0002J \u0010$\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0007H\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u001aH\u0016J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m104d2 = {"Lcom/seven/movie/dialog/view/RecyclingView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "type", "", "balance", "", "quotaConversionWalletp", "Lcom/seven/movie/commonservice/wallet/bean/QuotaConversionWalletp;", "(Landroid/content/Context;IJLcom/seven/movie/commonservice/wallet/bean/QuotaConversionWalletp;)V", "(Landroid/content/Context;)V", "balanceInto", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mQuotaConversionWalletp", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "Lkotlin/Lazy;", "getImplLayoutId", "init", "", "initDialog", "initOnClickListener", "initPopupContent", "initRequest", "initView", "pay", "operateType", "platformId", "tradeAmount", "requestTransfer", "setConfirmEnable", "enable", "", "setOnKeyNewListener", "et", "Landroid/widget/EditText;", "BackPressNewListener", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class RecyclingView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private long balance;
    private final int balanceInto;
    private LoadingDialog loadingNetDialog;
    private QuotaConversionWalletp mQuotaConversionWalletp;
    private WalletModelService mWalletModelService;
    private final Lazy payPwService$delegate;
    private int type;

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclingView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        this.balanceInto = 1;
        lazy = LazyKt__LazyJVMKt.lazy(RecyclingView$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy;
    }

    public static final /* synthetic */ QuotaConversionWalletp access$getMQuotaConversionWalletp$p(RecyclingView recyclingView) {
        QuotaConversionWalletp quotaConversionWalletp = recyclingView.mQuotaConversionWalletp;
        if (quotaConversionWalletp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mQuotaConversionWalletp");
        }
        return quotaConversionWalletp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_recyling;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecyclingView(@NotNull Context context, int i, long j, @NotNull QuotaConversionWalletp quotaConversionWalletp) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(quotaConversionWalletp, "quotaConversionWalletp");
        this.type = i;
        this.balance = j;
        this.mQuotaConversionWalletp = quotaConversionWalletp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        View contentView = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.centerPopupContainer, false);
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            layoutParams2.height = XPopupUtils.getWindowHeight(getContext());
            layoutParams2.width = XPopupUtils.getWindowWidth(getContext());
            this.centerPopupContainer.addView(contentView, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
        setConfirmEnable(false);
        initDialog();
        initRequest();
        initOnClickListener();
    }

    private final void initView() {
        long j;
        LinearLayout llDialog = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.llDialog);
        Intrinsics.checkNotNullExpressionValue(llDialog, "llDialog");
        llDialog.setVisibility(0);
        KeyBoardView keyBoardView = (KeyBoardView) _$_findCachedViewById(C4417R.C4422id.kvView);
        if (this.type == this.balanceInto) {
            j = this.balance;
        } else {
            QuotaConversionWalletp quotaConversionWalletp = this.mQuotaConversionWalletp;
            if (quotaConversionWalletp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mQuotaConversionWalletp");
            }
            j = quotaConversionWalletp.getBalance();
        }
        keyBoardView.setMaxValue(j);
        TextView tvTitle = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        tvTitle.setText(this.type == this.balanceInto ? "转入" : "转出");
        TextView tvAll = (TextView) _$_findCachedViewById(C4417R.C4422id.tvAll);
        Intrinsics.checkNotNullExpressionValue(tvAll, "tvAll");
        tvAll.setText(this.type == this.balanceInto ? "全部转入" : "全部转出");
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    private final void initRequest() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.mWalletModelService = (WalletModelService) convertServiceForUri;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        IRepositoryManager repositoryManager = ArmsUtils.obtainAppComponentFromContext(appManager.getApp()).repositoryManager();
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
        }
        walletModelService.initModelService(repositoryManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfirmEnable(boolean z) {
        TextView tvRight = (TextView) _$_findCachedViewById(C4417R.C4422id.tvRight);
        Intrinsics.checkNotNullExpressionValue(tvRight, "tvRight");
        tvRight.setEnabled(z);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvRight)).setBackgroundResource(z ? C4417R.C4421drawable.tv_recycling_confirm_bg : C4417R.C4421drawable.btn_white_enable_nomal);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvRight)).setTextColor(ContextCompat.getColor(getContext(), z ? C4417R.C4420color.text_button_change : C4417R.C4420color.text_9f));
    }

    private final void initOnClickListener() {
        ((RelativeLayout) _$_findCachedViewById(C4417R.C4422id.rlInput)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RecyclingView$initOnClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextView tvInput = (TextView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.tvInput);
                Intrinsics.checkNotNullExpressionValue(tvInput, "tvInput");
                ((KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView)).setText(tvInput.getText().toString());
                AnimationUtil.startMoveToBottom((KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView), 200);
                KeyBoardView kvView = (KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView);
                Intrinsics.checkNotNullExpressionValue(kvView, "kvView");
                kvView.setVisibility(0);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(C4417R.C4422id.rlBg)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RecyclingView$initOnClickListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KeyBoardView kvView = (KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView);
                Intrinsics.checkNotNullExpressionValue(kvView, "kvView");
                if (kvView.getVisibility() == 0) {
                    AnimationUtil.startBottomToGone((KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView));
                    KeyBoardView kvView2 = (KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView);
                    Intrinsics.checkNotNullExpressionValue(kvView2, "kvView");
                    kvView2.setVisibility(8);
                    return;
                }
                RecyclingView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvRight)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RecyclingView$initOnClickListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                RecyclingView recyclingView = RecyclingView.this;
                i = recyclingView.type;
                int platformId = RecyclingView.access$getMQuotaConversionWalletp$p(RecyclingView.this).getPlatformId();
                TextView tvInput = (TextView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.tvInput);
                Intrinsics.checkNotNullExpressionValue(tvInput, "tvInput");
                recyclingView.pay(i, platformId, MoneyUtils.getStringToIntMoney(tvInput.getText().toString()));
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvLeft)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RecyclingView$initOnClickListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecyclingView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvAll)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RecyclingView$initOnClickListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                int i2;
                String str;
                long j;
                TextView tvInput = (TextView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.tvInput);
                Intrinsics.checkNotNullExpressionValue(tvInput, "tvInput");
                i = RecyclingView.this.type;
                i2 = RecyclingView.this.balanceInto;
                if (i == i2) {
                    j = RecyclingView.this.balance;
                    str = MoneyUtils.getRealMoneyCent(j);
                } else {
                    str = RecyclingView.access$getMQuotaConversionWalletp$p(RecyclingView.this).getHandleBalance();
                }
                tvInput.setText(str);
                TextView tvInput2 = (TextView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.tvInput);
                Intrinsics.checkNotNullExpressionValue(tvInput2, "tvInput");
                ((KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView)).setText(tvInput2.getText().toString());
                RecyclingView recyclingView = RecyclingView.this;
                TextView tvInput3 = (TextView) recyclingView._$_findCachedViewById(C4417R.C4422id.tvInput);
                Intrinsics.checkNotNullExpressionValue(tvInput3, "tvInput");
                recyclingView.setConfirmEnable(tvInput3.getText().toString().length() > 0);
            }
        });
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.llDialog)).setOnClickListener(RecyclingView$initOnClickListener$6.INSTANCE);
        ((KeyBoardView) _$_findCachedViewById(C4417R.C4422id.kvView)).setInputListener(new KeyBoardView.OnClickNumListener() { // from class: com.seven.movie.dialog.view.RecyclingView$initOnClickListener$7
            @Override // com.seven.movie.commonres.widget.KeyBoardView.OnClickNumListener
            public final void onInputNum(String str) {
                RecyclingView.this.setConfirmEnable(!TextUtils.isEmpty(str));
                TextView tvInput = (TextView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.tvInput);
                Intrinsics.checkNotNullExpressionValue(tvInput, "tvInput");
                tvInput.setText(str);
            }
        });
        ((KeyBoardView) _$_findCachedViewById(C4417R.C4422id.kvView)).setOnClickListener(RecyclingView$initOnClickListener$8.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pay(final int i, final int i2, final long j) {
        if (this.type == this.balanceInto) {
            getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.dialog.view.RecyclingView$pay$1
                @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
                public void pay() {
                    RecyclingView.this.requestTransfer(i, i2, j);
                }
            });
        } else {
            requestTransfer(i, i2, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestTransfer(int i, int i2, long j) {
        if (i == this.balanceInto) {
            if (j == 0) {
                ToastUtils.showShort("转入金额不能为0");
                return;
            } else if (j > this.balance) {
                ToastUtils.showShort("转入金额大于了账户余额");
                return;
            }
        } else if (j == 0) {
            ToastUtils.showShort("转出金额不能为0");
            return;
        } else {
            QuotaConversionWalletp quotaConversionWalletp = this.mQuotaConversionWalletp;
            if (quotaConversionWalletp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mQuotaConversionWalletp");
            }
            if (j > quotaConversionWalletp.getBalance()) {
                ToastUtils.showShort("转出金额大于了游戏余额");
                return;
            }
        }
        Recyclingq recyclingq = new Recyclingq();
        recyclingq.setOperateType(i);
        recyclingq.setPlatformId(i2);
        recyclingq.setTradeAmount(j);
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
        }
        walletModelService.transfer(RecyclingView$requestTransfer$1.INSTANCE, new RecyclingView$requestTransfer$2(this, i2), recyclingq);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/dialog/view/RecyclingView$BackPressNewListener;", "Landroid/view/View$OnKeyListener;", "(Lcom/seven/movie/dialog/view/RecyclingView;)V", "onKey", "", "v", "Landroid/view/View;", "keyCode", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public final class BackPressNewListener implements View.OnKeyListener {
        public BackPressNewListener() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(@NotNull View v, int i, @NotNull KeyEvent event) {
            XPopupCallback xPopupCallback;
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(event, "event");
            if (i != 4 || event.getAction() != 1) {
                return false;
            }
            Boolean bool = RecyclingView.this.popupInfo.isDismissOnBackPressed;
            Intrinsics.checkNotNullExpressionValue(bool, "popupInfo.isDismissOnBackPressed");
            if (bool.booleanValue() && ((xPopupCallback = RecyclingView.this.popupInfo.xPopupCallback) == null || !xPopupCallback.onBackPressed())) {
                KeyBoardView kvView = (KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView);
                Intrinsics.checkNotNullExpressionValue(kvView, "kvView");
                if (kvView.getVisibility() == 0) {
                    AnimationUtil.startBottomToGone((KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView));
                    KeyBoardView kvView2 = (KeyBoardView) RecyclingView.this._$_findCachedViewById(C4417R.C4422id.kvView);
                    Intrinsics.checkNotNullExpressionValue(kvView2, "kvView");
                    kvView2.setVisibility(8);
                } else {
                    RecyclingView.this.dismissOrHideSoftInput();
                }
            }
            return true;
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void setOnKeyNewListener() {
        setOnKeyListener(new BackPressNewListener());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void setOnKeyNewListener(@NotNull EditText et) {
        Intrinsics.checkNotNullParameter(et, "et");
        et.setOnKeyListener(new BackPressNewListener());
    }
}
