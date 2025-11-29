package com.seven.movie.pay.mvp.p097ui.widget;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.HideUtils;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.BindView;
import com.seven.movie.commonres.widget.WithDrawMoneyDialog;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtNewConfigp;
import com.seven.movie.pay.mvp.p097ui.widget.BindFlashUsdtView;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001]B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u001aJ\u0006\u0010L\u001a\u00020JJ\u0006\u0010M\u001a\u00020JJ\u0006\u0010N\u001a\u00020JJ\u0010\u0010O\u001a\u00020J2\u0006\u0010P\u001a\u00020QH\u0002J\u0010\u0010R\u001a\u00020J2\b\u0010S\u001a\u0004\u0018\u00010TJ\u0010\u0010U\u001a\u00020J2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u001e\u0010V\u001a\u00020J2\u0006\u0010W\u001a\u00020Q2\u0006\u0010X\u001a\u00020Q2\u0006\u0010Y\u001a\u00020QJ\u0015\u0010Z\u001a\u00020J2\b\u0010S\u001a\u0004\u0018\u00010H¢\u0006\u0002\u0010[J\u0010\u0010\\\u001a\u00020J2\b\u0010S\u001a\u0004\u0018\u00010TR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u001c\u00102\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R\u001c\u00105\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R\u001c\u00108\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010,\"\u0004\b:\u0010.R\u001c\u0010;\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010,\"\u0004\b=\u0010.R\u001c\u0010>\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010,\"\u0004\b@\u0010.R\u001c\u0010A\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010,\"\u0004\bC\u0010.R\u001c\u0010D\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010,\"\u0004\bF\u0010.R\u000e\u0010G\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/BindFlashUsdtView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindview", "Lcom/seven/movie/commonres/widget/BindView;", "getBindview", "()Lcom/seven/movie/commonres/widget/BindView;", "setBindview", "(Lcom/seven/movie/commonres/widget/BindView;)V", "edtMoney", "Landroid/widget/EditText;", "getEdtMoney", "()Landroid/widget/EditText;", "setEdtMoney", "(Landroid/widget/EditText;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "isExchange", "", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "getMLiveConfigIncomep", "()Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setMLiveConfigIncomep", "(Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;)V", "moneyDialog", "Lcom/seven/movie/commonres/widget/WithDrawMoneyDialog;", "payOnClickListener", "Lcom/seven/movie/pay/mvp/ui/widget/BindFlashUsdtView$PayOnClickListener;", "getPayOnClickListener", "()Lcom/seven/movie/pay/mvp/ui/widget/BindFlashUsdtView$PayOnClickListener;", "setPayOnClickListener", "(Lcom/seven/movie/pay/mvp/ui/widget/BindFlashUsdtView$PayOnClickListener;)V", "tvExchangeBtn", "Landroid/widget/TextView;", "getTvExchangeBtn", "()Landroid/widget/TextView;", "setTvExchangeBtn", "(Landroid/widget/TextView;)V", "tvPay", "getTvPay", "setTvPay", "tvPayFree", "getTvPayFree", "setTvPayFree", "tvTips1", "getTvTips1", "setTvTips1", "tvTips2", "getTvTips2", "setTvTips2", "tvTips3", "getTvTips3", "setTvTips3", "tvTips4", "getTvTips4", "setTvTips4", "tvTips5", "getTvTips5", "setTvTips5", "tvUsdtNum", "getTvUsdtNum", "setTvUsdtNum", "usdtRate", "", "enableBindBtn", "", "isEnable", "initId", "initListener", "initView", "payInfo", "money1", "", "setErcText", "text", "", "setLiveConfigIncomep", "setMinAndMax", "min", "max", "num", "setTextExchangeName", "(Ljava/lang/Float;)V", "setTextName", "PayOnClickListener", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.BindFlashUsdtView */
/* loaded from: classes2.dex */
public final class BindFlashUsdtView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private BindView bindview;
    @Nullable
    private EditText edtMoney;
    private final Lazy feedBackServiceBizService$delegate;
    private boolean isExchange;
    @Nullable
    private LiveConfigIncomep mLiveConfigIncomep;
    private WithDrawMoneyDialog moneyDialog;
    @Nullable
    private PayOnClickListener payOnClickListener;
    @Nullable
    private TextView tvExchangeBtn;
    @Nullable
    private TextView tvPay;
    @Nullable
    private TextView tvPayFree;
    @Nullable
    private TextView tvTips1;
    @Nullable
    private TextView tvTips2;
    @Nullable
    private TextView tvTips3;
    @Nullable
    private TextView tvTips4;
    @Nullable
    private TextView tvTips5;
    @Nullable
    private TextView tvUsdtNum;
    private float usdtRate;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/BindFlashUsdtView$PayOnClickListener;", "", "payOnClick", "", "money", "", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.pay.mvp.ui.widget.BindFlashUsdtView$PayOnClickListener */
    /* loaded from: classes2.dex */
    public interface PayOnClickListener {
        void payOnClick(@Nullable String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedBackServiceBizService getFeedBackServiceBizService() {
        return (FeedBackServiceBizService) this.feedBackServiceBizService$delegate.getValue();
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
    public BindFlashUsdtView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(BindFlashUsdtView$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy;
        initView();
        initId();
        initListener();
    }

    public /* synthetic */ BindFlashUsdtView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final BindView getBindview() {
        return this.bindview;
    }

    public final void setBindview(@Nullable BindView bindView) {
        this.bindview = bindView;
    }

    @Nullable
    public final EditText getEdtMoney() {
        return this.edtMoney;
    }

    public final void setEdtMoney(@Nullable EditText editText) {
        this.edtMoney = editText;
    }

    @Nullable
    public final TextView getTvTips1() {
        return this.tvTips1;
    }

    public final void setTvTips1(@Nullable TextView textView) {
        this.tvTips1 = textView;
    }

    @Nullable
    public final TextView getTvTips2() {
        return this.tvTips2;
    }

    public final void setTvTips2(@Nullable TextView textView) {
        this.tvTips2 = textView;
    }

    @Nullable
    public final TextView getTvTips3() {
        return this.tvTips3;
    }

    public final void setTvTips3(@Nullable TextView textView) {
        this.tvTips3 = textView;
    }

    @Nullable
    public final TextView getTvTips4() {
        return this.tvTips4;
    }

    public final void setTvTips4(@Nullable TextView textView) {
        this.tvTips4 = textView;
    }

    @Nullable
    public final TextView getTvTips5() {
        return this.tvTips5;
    }

    public final void setTvTips5(@Nullable TextView textView) {
        this.tvTips5 = textView;
    }

    @Nullable
    public final TextView getTvPay() {
        return this.tvPay;
    }

    public final void setTvPay(@Nullable TextView textView) {
        this.tvPay = textView;
    }

    @Nullable
    public final TextView getTvExchangeBtn() {
        return this.tvExchangeBtn;
    }

    public final void setTvExchangeBtn(@Nullable TextView textView) {
        this.tvExchangeBtn = textView;
    }

    @Nullable
    public final TextView getTvUsdtNum() {
        return this.tvUsdtNum;
    }

    public final void setTvUsdtNum(@Nullable TextView textView) {
        this.tvUsdtNum = textView;
    }

    @Nullable
    public final TextView getTvPayFree() {
        return this.tvPayFree;
    }

    public final void setTvPayFree(@Nullable TextView textView) {
        this.tvPayFree = textView;
    }

    @Nullable
    public final PayOnClickListener getPayOnClickListener() {
        return this.payOnClickListener;
    }

    public final void setPayOnClickListener(@Nullable PayOnClickListener payOnClickListener) {
        this.payOnClickListener = payOnClickListener;
    }

    @Nullable
    public final LiveConfigIncomep getMLiveConfigIncomep() {
        return this.mLiveConfigIncomep;
    }

    public final void setMLiveConfigIncomep(@Nullable LiveConfigIncomep liveConfigIncomep) {
        this.mLiveConfigIncomep = liveConfigIncomep;
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_bind_flash_usdt, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
    }

    public final void initId() {
        this.bindview = (BindView) findViewById(C5080R.C5085id.bv_bank_card);
        this.edtMoney = (EditText) findViewById(C5080R.C5085id.edt_money);
        this.tvTips1 = (TextView) findViewById(C5080R.C5085id.tv_tips1);
        this.tvTips2 = (TextView) findViewById(C5080R.C5085id.tv_tips2);
        this.tvTips3 = (TextView) findViewById(C5080R.C5085id.tv_tips3);
        this.tvTips4 = (TextView) findViewById(C5080R.C5085id.tv_tips4);
        this.tvTips5 = (TextView) findViewById(C5080R.C5085id.tv_tips5);
        this.tvExchangeBtn = (TextView) findViewById(C5080R.C5085id.tv_exchange_btn);
        this.tvUsdtNum = (TextView) findViewById(C5080R.C5085id.tv_usdt_num);
        this.tvPay = (TextView) findViewById(C5080R.C5085id.tv_pay);
        this.tvPayFree = (TextView) findViewById(C5080R.C5085id.tv_pay_free);
    }

    public final void initListener() {
        TextView textView;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        this.moneyDialog = new WithDrawMoneyDialog(appManager.getTopActivity());
        WithDrawMoneyDialog withDrawMoneyDialog = this.moneyDialog;
        Intrinsics.checkNotNull(withDrawMoneyDialog);
        withDrawMoneyDialog.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindFlashUsdtView$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(@Nullable View view) {
                WithDrawMoneyDialog withDrawMoneyDialog2;
                WithDrawMoneyDialog withDrawMoneyDialog3;
                BindFlashUsdtView.PayOnClickListener payOnClickListener = BindFlashUsdtView.this.getPayOnClickListener();
                if (payOnClickListener != null) {
                    withDrawMoneyDialog3 = BindFlashUsdtView.this.moneyDialog;
                    payOnClickListener.payOnClick(String.valueOf((withDrawMoneyDialog3 != null ? withDrawMoneyDialog3.getWithMoney() : 0) / 100));
                }
                withDrawMoneyDialog2 = BindFlashUsdtView.this.moneyDialog;
                if (withDrawMoneyDialog2 != null) {
                    withDrawMoneyDialog2.dismiss();
                }
            }
        });
        EditText editText = this.edtMoney;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.pay.mvp.ui.widget.BindFlashUsdtView$initListener$2
                @Override // android.text.TextWatcher
                public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable editable) {
                    boolean z;
                    float f;
                    boolean z2 = true;
                    BindFlashUsdtView.this.enableBindBtn(String.valueOf(editable).length() > 0);
                    z = BindFlashUsdtView.this.isExchange;
                    if (z) {
                        if (String.valueOf(editable).length() <= 0) {
                            z2 = false;
                        }
                        if (z2) {
                            TextView tvUsdtNum = BindFlashUsdtView.this.getTvUsdtNum();
                            if (tvUsdtNum != null) {
                                tvUsdtNum.setVisibility(0);
                            }
                            f = BindFlashUsdtView.this.usdtRate;
                            Double d = MoneyUtils.floatToDouble(Float.valueOf(f));
                            Intrinsics.checkNotNullExpressionValue(d, "d");
                            Double div = MoneyUtils.div(MoneyUtils.getRealMoney(String.valueOf(editable)), d.doubleValue());
                            Intrinsics.checkNotNullExpressionValue(div, "MoneyUtils.div(MoneyUtil…toString()).toDouble(),d)");
                            String formatNumberBig2 = MoneyUtils.formatNumberBig2(div.doubleValue());
                            TextView tvUsdtNum2 = BindFlashUsdtView.this.getTvUsdtNum();
                            if (tvUsdtNum2 != null) {
                                tvUsdtNum2.setText("约为 " + formatNumberBig2 + " 颗USDT");
                                return;
                            }
                            return;
                        }
                    }
                    TextView tvUsdtNum3 = BindFlashUsdtView.this.getTvUsdtNum();
                    if (tvUsdtNum3 != null) {
                        tvUsdtNum3.setVisibility(8);
                    }
                }
            });
        }
        TextStyleUtils.setSelectStyleText(getContext(), "5.如有疑问，请联系客服", "联系客服", C5080R.C5083color.color_theme1, this.tvTips4, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindFlashUsdtView$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackServiceBizService feedBackServiceBizService;
                feedBackServiceBizService = BindFlashUsdtView.this.getFeedBackServiceBizService();
                feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        TextView textView2 = this.tvPay;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindFlashUsdtView$initListener$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindFlashUsdtView bindFlashUsdtView = BindFlashUsdtView.this;
                    EditText edtMoney = bindFlashUsdtView.getEdtMoney();
                    String valueOf = String.valueOf(edtMoney != null ? edtMoney.getText() : null);
                    int length = valueOf.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = Intrinsics.compare((int) valueOf.charAt(!z ? i : length), 32) <= 0;
                        if (!z) {
                            if (!z2) {
                                z = true;
                            } else {
                                i++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    bindFlashUsdtView.payInfo(NumberUtils.getStrintToInt(valueOf.subSequence(i, length + 1).toString()));
                }
            });
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Integer[] usdtFlash = sessionUser != null ? sessionUser.getUsdtFlash() : null;
        if (usdtFlash != null && usdtFlash.length >= 2 && (textView = this.tvTips5) != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = context.getResources().getString(C5080R.string.withdraw_tips_usdt_flash_bind_4);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…w_tips_usdt_flash_bind_4)");
            Object[] objArr = {usdtFlash[0], usdtFlash[1]};
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            textView.setText(format);
        }
    }

    public final void setLiveConfigIncomep(@Nullable LiveConfigIncomep liveConfigIncomep) {
        UsdtNewConfigp usdtFlash;
        UsdtNewConfigp usdtFlash2;
        this.mLiveConfigIncomep = liveConfigIncomep;
        if (!(liveConfigIncomep == null || (usdtFlash2 = liveConfigIncomep.getUsdtFlash()) == null)) {
            double perTaxRate = usdtFlash2.getPerTaxRate();
            if (perTaxRate == 0.0d) {
                TextView textView = this.tvTips3;
                if (textView != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    textView.setText(context.getResources().getString(C5080R.string.withdraw_tips_usdt_flash_bind_free_3));
                }
                TextView textView2 = this.tvPayFree;
                if (textView2 != null) {
                    textView2.setText("USDT闪提不需要手续费");
                }
            } else {
                TextView textView3 = this.tvTips3;
                if (textView3 != null) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    String string = context2.getResources().getString(C5080R.string.withdraw_tips_usdt_flash_bind_3);
                    Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…w_tips_usdt_flash_bind_3)");
                    Object[] objArr = {MoneyUtils.getRealMoney(perTaxRate)};
                    String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
                    Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                    textView3.setText(format);
                }
                TextView textView4 = this.tvPayFree;
                if (textView4 != null) {
                    textView4.setText("手续费" + MoneyUtils.formatNumberBig2(perTaxRate) + "颗USDT");
                }
            }
        }
        if (liveConfigIncomep != null && (usdtFlash = liveConfigIncomep.getUsdtFlash()) != null) {
            usdtFlash.getPerMaxAmount();
            setMinAndMax(liveConfigIncomep.getUsdtFlash().getRealMinAmount(), liveConfigIncomep.getUsdtFlash().getRealMaxAmount(), liveConfigIncomep.getUsdtFlash().getRealCardinalNumber());
        }
    }

    public final void setErcText(@Nullable String str) {
        BindView bindView = this.bindview;
        if (bindView != null) {
            bindView.setText(HideUtils.hideUsdtNo(str));
        }
    }

    public final void setTextName(@Nullable String str) {
        BindView bindView = this.bindview;
        if (bindView != null) {
            bindView.setTextName(str);
        }
    }

    public final void setTextExchangeName(@Nullable Float f) {
        this.usdtRate = f != null ? f.floatValue() : 0.0f;
        if (Intrinsics.areEqual(f != null ? Double.valueOf(f.floatValue()) : 0, Double.valueOf(0.0d))) {
            this.isExchange = false;
            TextView textView = this.tvExchangeBtn;
            if (textView != null) {
                textView.setText("当前汇率：N/A");
                return;
            }
            return;
        }
        this.isExchange = true;
        TextView textView2 = this.tvExchangeBtn;
        if (textView2 != null) {
            textView2.setText("当前汇率：" + f);
        }
    }

    public final void enableBindBtn(boolean z) {
        boolean z2 = this.isExchange && z;
        TextView textView = this.tvPay;
        if (textView != null) {
            textView.setEnabled(z2);
        }
        TextView textView2 = this.tvPay;
        if (textView2 != null) {
            textView2.setBackgroundResource(z2 ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
        }
        TextView textView3 = this.tvPay;
        if (textView3 != null) {
            textView3.setTextColor(ContextCompat.getColor(getContext(), z2 ? C5080R.C5083color.color_btn_text : C5080R.C5083color.public_white));
        }
    }

    public final void setMinAndMax(int i, int i2, int i3) {
        TextView textView = this.tvTips1;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = context.getResources().getString(C5080R.string.withdraw_tips_usdt_bind_1);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ithdraw_tips_usdt_bind_1)");
            Object[] objArr = {String.valueOf(i), String.valueOf(i2)};
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            textView.setText(format);
        }
        TextView textView2 = this.tvTips2;
        if (textView2 != null) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            String string2 = context2.getResources().getString(C5080R.string.withdraw_tips_usdt_bind_2);
            Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…ithdraw_tips_usdt_bind_2)");
            Object[] objArr2 = {Integer.valueOf(i3)};
            String format2 = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format2, "java.lang.String.format(format, *args)");
            textView2.setText(format2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void payInfo(int i) {
        Long withdrawAmount;
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        String str = "提现功能正在维护中，请稍后再试";
        if (liveConfigIncomep == null) {
            ToastUtils.showShort(str);
            return;
        }
        Integer num = null;
        UsdtNewConfigp usdtFlash = liveConfigIncomep != null ? liveConfigIncomep.getUsdtFlash() : null;
        int i2 = i * 100;
        if (usdtFlash == null || usdtFlash.isMSwitch()) {
            LiveConfigIncomep liveConfigIncomep2 = this.mLiveConfigIncomep;
            Long withdrawAmount2 = liveConfigIncomep2 != null ? liveConfigIncomep2.getWithdrawAmount() : null;
            long j = 0;
            if (withdrawAmount2 != null && withdrawAmount2.longValue() == 0) {
                str = "无可提现金额";
            } else {
                LiveConfigIncomep liveConfigIncomep3 = this.mLiveConfigIncomep;
                if (!(liveConfigIncomep3 == null || (withdrawAmount = liveConfigIncomep3.getWithdrawAmount()) == null)) {
                    j = withdrawAmount.longValue();
                }
                if (j < i2) {
                    str = "可提现金额不足，无法提现";
                } else {
                    if (i2 < (usdtFlash != null ? usdtFlash.getPerMinAmount() : 0)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        Object[] objArr = new Object[1];
                        if (usdtFlash != null) {
                            num = Integer.valueOf(usdtFlash.getRealMinAmount());
                        }
                        objArr[0] = num;
                        str = String.format("最低提现金额为%d", Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    } else {
                        if (i2 % (usdtFlash != null ? usdtFlash.getPerCardinalNumber() : 0) != 0) {
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            Object[] objArr2 = new Object[1];
                            if (usdtFlash != null) {
                                num = Integer.valueOf(usdtFlash.getRealCardinalNumber());
                            }
                            objArr2[0] = num;
                            str = String.format("提现金额至少为%d的倍数", Arrays.copyOf(objArr2, objArr2.length));
                            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                        } else {
                            if (i2 >= (usdtFlash != null ? usdtFlash.getPerMinAmount() : 0)) {
                                if (i2 <= (usdtFlash != null ? usdtFlash.getPerMaxAmount() : 0)) {
                                    str = null;
                                }
                            }
                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                            Object[] objArr3 = new Object[2];
                            objArr3[0] = usdtFlash != null ? Integer.valueOf(usdtFlash.getRealMinAmount()) : null;
                            if (usdtFlash != null) {
                                num = Integer.valueOf(usdtFlash.getRealMaxAmount());
                            }
                            objArr3[1] = num;
                            str = String.format("单笔提现金额需在%d~%d元之间", Arrays.copyOf(objArr3, objArr3.length));
                            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                        }
                    }
                }
            }
        }
        if (str != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            Intrinsics.checkNotNull(topActivity);
            JumpDialog jumpDialog = new JumpDialog(topActivity);
            jumpDialog.setTtitle("温馨提示");
            jumpDialog.setContent(str);
            jumpDialog.show();
            jumpDialog.setStatus(1);
            return;
        }
        WithDrawMoneyDialog withDrawMoneyDialog = this.moneyDialog;
        if (withDrawMoneyDialog != null) {
            withDrawMoneyDialog.show();
        }
        double d = i / this.usdtRate;
        WithDrawMoneyDialog withDrawMoneyDialog2 = this.moneyDialog;
        if (withDrawMoneyDialog2 != null) {
            withDrawMoneyDialog2.setUsdtText(i2, d, usdtFlash != null ? usdtFlash.getPerTaxRate() : 0.0d);
        }
    }
}
