package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001$B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0005H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0014J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J \u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0014H\u0016J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/seven/movie/dialog/view/RecyclingView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "type", "", "balance", "", "quotaConversionWalletp", "Lcom/seven/movie/commonservice/wallet/bean/QuotaConversionWalletp;", "(Landroid/content/Context;IJLcom/seven/movie/commonservice/wallet/bean/QuotaConversionWalletp;)V", "(Landroid/content/Context;)V", "balanceInto", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mQuotaConversionWalletp", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getImplLayoutId", "init", "", "initDialog", "initOnClickListener", "initPopupContent", "initRequest", "initView", "requestTransfer", "operateType", "platformId", "tradeAmount", "setConfirmEnable", "enable", "", "setOnKeyNewListener", "et", "Landroid/widget/EditText;", "BackPressNewListener", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RecyclingView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private long balance;
    private final int balanceInto;
    private LoadingDialog loadingNetDialog;
    private QuotaConversionWalletp mQuotaConversionWalletp;
    private WalletModelService mWalletModelService;
    private int type;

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

    public RecyclingView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.balanceInto = 1;
    }

    public static final /* synthetic */ QuotaConversionWalletp access$getMQuotaConversionWalletp$p(RecyclingView recyclingView) {
        recyclingView = recyclingView.mQuotaConversionWalletp;
        if (recyclingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mQuotaConversionWalletp");
        }
        return recyclingView;
    }

    protected int getImplLayoutId() {
        return R.layout.m_recyling;
    }

    public RecyclingView(@NotNull Context context, int i, long j, @NotNull QuotaConversionWalletp quotaConversionWalletp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(quotaConversionWalletp, "quotaConversionWalletp");
        this(context);
        this.type = i;
        this.balance = j;
        this.mQuotaConversionWalletp = quotaConversionWalletp;
    }

    protected void initPopupContent() {
        View inflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.centerPopupContainer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "contentView");
        LayoutParams layoutParams = inflate.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            layoutParams2.height = XPopupUtils.getWindowHeight(getContext());
            layoutParams2.width = XPopupUtils.getWindowWidth(getContext());
            this.centerPopupContainer.addView(inflate, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    protected void init() {
        super.init();
        initView();
        setConfirmEnable(false);
        initDialog();
        initRequest();
        initOnClickListener();
    }

    private final void initView() {
        long j;
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llDialog);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llDialog");
        linearLayout.setVisibility(0);
        KeyBoardView keyBoardView = (KeyBoardView) _$_findCachedViewById(R.id.kvView);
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
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
        textView.setText(this.type == this.balanceInto ? "转入" : "转出");
        textView = (TextView) _$_findCachedViewById(R.id.tvAll);
        Intrinsics.checkNotNullExpressionValue(textView, "tvAll");
        textView.setText(this.type == this.balanceInto ? "全部转入" : "全部转出");
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    private final void initRequest() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.mWalletModelService = (WalletModelService) convertServiceForUri;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        IRepositoryManager repositoryManager = ArmsUtils.obtainAppComponentFromContext(appManager.getApp()).repositoryManager();
        ModelService modelService = this.mWalletModelService;
        if (modelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
        }
        modelService.initModelService(repositoryManager);
    }

    private final void setConfirmEnable(boolean z) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvRight);
        Intrinsics.checkNotNullExpressionValue(textView, "tvRight");
        textView.setEnabled(z);
        ((TextView) _$_findCachedViewById(R.id.tvRight)).setBackgroundResource(z ? R.drawable.tv_recycling_confirm_bg : R.drawable.btn_white_enable_nomal);
        ((TextView) _$_findCachedViewById(R.id.tvRight)).setTextColor(ContextCompat.getColor(getContext(), z ? R.color.text_button_change : R.color.text_9f));
    }

    private final void initOnClickListener() {
        ((RelativeLayout) _$_findCachedViewById(R.id.rlInput)).setOnClickListener(new RecyclingView$initOnClickListener$1(this));
        ((RelativeLayout) _$_findCachedViewById(R.id.rlBg)).setOnClickListener(new RecyclingView$initOnClickListener$2(this));
        ((TextView) _$_findCachedViewById(R.id.tvRight)).setOnClickListener(new RecyclingView$initOnClickListener$3(this));
        ((TextView) _$_findCachedViewById(R.id.tvLeft)).setOnClickListener(new RecyclingView$initOnClickListener$4(this));
        ((TextView) _$_findCachedViewById(R.id.tvAll)).setOnClickListener(new RecyclingView$initOnClickListener$5(this));
        ((LinearLayout) _$_findCachedViewById(R.id.llDialog)).setOnClickListener(RecyclingView$initOnClickListener$6.INSTANCE);
        ((KeyBoardView) _$_findCachedViewById(R.id.kvView)).setInputListener(new RecyclingView$initOnClickListener$7(this));
        ((KeyBoardView) _$_findCachedViewById(R.id.kvView)).setOnClickListener(RecyclingView$initOnClickListener$8.INSTANCE);
    }

    private final void requestTransfer(int i, int i2, long j) {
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
        i = this.loadingNetDialog;
        if (i != 0) {
            i.showDialog();
        }
        i = this.mWalletModelService;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
        }
        i.transfer(RecyclingView$requestTransfer$1.INSTANCE, new RecyclingView$requestTransfer$2(this, i2), recyclingq);
    }

    public void setOnKeyNewListener() {
        setOnKeyListener(new RecyclingView$BackPressNewListener(this));
    }

    public void setOnKeyNewListener(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "et");
        editText.setOnKeyListener(new RecyclingView$BackPressNewListener(this));
    }
}
