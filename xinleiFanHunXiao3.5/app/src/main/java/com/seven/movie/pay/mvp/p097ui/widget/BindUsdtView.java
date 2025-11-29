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
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.BindView;
import com.seven.movie.commonres.widget.WithDrawMoneyDialog;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import com.seven.movie.pay.mvp.p097ui.widget.BindUsdtView;
import com.slzhibo.library.analytics.AopConstants;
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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001WB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020@J\u0006\u0010D\u001a\u00020@J\u0006\u0010E\u001a\u00020@J\u0010\u0010F\u001a\u00020@2\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010KJ\u0010\u0010L\u001a\u00020@2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u001e\u0010M\u001a\u00020@2\u0006\u0010N\u001a\u00020H2\u0006\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020HJ\u0010\u0010Q\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010KJ\u000e\u0010R\u001a\u00020@2\u0006\u0010P\u001a\u00020HJ\u0010\u0010S\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010KJ\u000e\u0010T\u001a\u00020@2\u0006\u0010U\u001a\u00020VR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001c\u00100\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u001c\u00103\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,R\u001c\u00106\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R\u001c\u00109\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010*\"\u0004\b;\u0010,R\u001c\u0010<\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010*\"\u0004\b>\u0010,¨\u0006X"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindview", "Lcom/seven/movie/commonres/widget/BindView;", "getBindview", "()Lcom/seven/movie/commonres/widget/BindView;", "setBindview", "(Lcom/seven/movie/commonres/widget/BindView;)V", "edtMoney", "Landroid/widget/EditText;", "getEdtMoney", "()Landroid/widget/EditText;", "setEdtMoney", "(Landroid/widget/EditText;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "getMLiveConfigIncomep", "()Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setMLiveConfigIncomep", "(Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;)V", "moneyDialog", "Lcom/seven/movie/commonres/widget/WithDrawMoneyDialog;", "payOnClickListener", "Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "getPayOnClickListener", "()Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "setPayOnClickListener", "(Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;)V", "tvPay", "Landroid/widget/TextView;", "getTvPay", "()Landroid/widget/TextView;", "setTvPay", "(Landroid/widget/TextView;)V", "tvPayFree", "getTvPayFree", "setTvPayFree", "tvTips1", "getTvTips1", "setTvTips1", "tvTips2", "getTvTips2", "setTvTips2", "tvTips3", "getTvTips3", "setTvTips3", "tvTips4", "getTvTips4", "setTvTips4", "tvTips5", "getTvTips5", "setTvTips5", "enableBindBtn", "", "isEnable", "", "initId", "initListener", "initView", "payInfo", "money1", "", "setErcText", "text", "", "setLiveConfigIncomep", "setMinAndMax", "min", "max", "num", "setPayBtnText", "setPayFree", "setTextName", "setTips4Text", AopConstants.TIME_KEY, "", "PayOnClickListener", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.BindUsdtView */
/* loaded from: classes2.dex */
public final class BindUsdtView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private BindView bindview;
    @Nullable
    private EditText edtMoney;
    private final Lazy feedBackServiceBizService$delegate;
    @Nullable
    private LiveConfigIncomep mLiveConfigIncomep;
    private WithDrawMoneyDialog moneyDialog;
    @Nullable
    private PayOnClickListener payOnClickListener;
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "", "payOnClick", "", "money", "", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.pay.mvp.ui.widget.BindUsdtView$PayOnClickListener */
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
    public BindUsdtView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(BindUsdtView$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy;
        initView();
        initId();
        initListener();
    }

    public /* synthetic */ BindUsdtView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
        View view = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_bind_usdt, (ViewGroup) null, false);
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
        this.tvPay = (TextView) findViewById(C5080R.C5085id.tv_pay);
        this.tvPayFree = (TextView) findViewById(C5080R.C5085id.tv_pay_free);
    }

    public final void initListener() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        this.moneyDialog = new WithDrawMoneyDialog(appManager.getTopActivity());
        WithDrawMoneyDialog withDrawMoneyDialog = this.moneyDialog;
        Intrinsics.checkNotNull(withDrawMoneyDialog);
        withDrawMoneyDialog.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindUsdtView$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(@Nullable View view) {
                WithDrawMoneyDialog withDrawMoneyDialog2;
                WithDrawMoneyDialog withDrawMoneyDialog3;
                BindUsdtView.PayOnClickListener payOnClickListener = BindUsdtView.this.getPayOnClickListener();
                if (payOnClickListener != null) {
                    withDrawMoneyDialog3 = BindUsdtView.this.moneyDialog;
                    payOnClickListener.payOnClick(String.valueOf((withDrawMoneyDialog3 != null ? withDrawMoneyDialog3.getWithMoney() : 0) / 100));
                }
                withDrawMoneyDialog2 = BindUsdtView.this.moneyDialog;
                if (withDrawMoneyDialog2 != null) {
                    withDrawMoneyDialog2.dismiss();
                }
            }
        });
        EditText editText = this.edtMoney;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.pay.mvp.ui.widget.BindUsdtView$initListener$2
                @Override // android.text.TextWatcher
                public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable editable) {
                    BindUsdtView.this.enableBindBtn(String.valueOf(editable).length() > 0);
                }
            });
        }
        TextStyleUtils.setSelectStyleText(getContext(), "7.如有疑问，请联系客服", "联系客服", C5080R.C5083color.color_theme1, this.tvTips5, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindUsdtView$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackServiceBizService feedBackServiceBizService;
                feedBackServiceBizService = BindUsdtView.this.getFeedBackServiceBizService();
                feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        TextView textView = this.tvPay;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.BindUsdtView$initListener$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BindUsdtView bindUsdtView = BindUsdtView.this;
                    EditText edtMoney = bindUsdtView.getEdtMoney();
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
                    bindUsdtView.payInfo(NumberUtils.getStrintToInt(valueOf.subSequence(i, length + 1).toString()));
                }
            });
        }
    }

    public final void setLiveConfigIncomep(@Nullable LiveConfigIncomep liveConfigIncomep) {
        this.mLiveConfigIncomep = liveConfigIncomep;
    }

    public final void setPayBtnText(@Nullable String str) {
        TextView textView = this.tvPay;
        if (textView != null) {
            if (str == null) {
                str = "确认提现";
            }
            textView.setText(str);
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

    public final void enableBindBtn(boolean z) {
        TextView textView = this.tvPay;
        if (textView != null) {
            textView.setEnabled(z);
        }
        TextView textView2 = this.tvPay;
        if (textView2 != null) {
            textView2.setBackgroundResource(z ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
        }
        TextView textView3 = this.tvPay;
        if (textView3 != null) {
            textView3.setTextColor(ContextCompat.getColor(getContext(), z ? C5080R.C5083color.color_btn_text : C5080R.C5083color.public_white));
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

    public final void setTips4Text(long j) {
        TextView textView = this.tvTips3;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = context.getResources().getString(C5080R.string.withdraw_tips_usdt_bind_3);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ithdraw_tips_usdt_bind_3)");
            Object[] objArr = {TimesUtils.getWeekOfDate(j)};
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            textView.setText(format);
        }
    }

    public final void setPayFree(int i) {
        if (i == 0) {
            TextView textView = this.tvPayFree;
            if (textView != null) {
                textView.setText("USDT提现不需要手续费");
            }
            TextView textView2 = this.tvTips4;
            if (textView2 != null) {
                textView2.setText("6.USDT提现不需要手续费");
                return;
            }
            return;
        }
        TextView textView3 = this.tvPayFree;
        if (textView3 != null) {
            textView3.setText("手续费" + i + '%');
        }
        TextView textView4 = this.tvTips4;
        if (textView4 != null) {
            textView4.setText("6.提现会扣除" + i + "%手续费");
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
        UsdtConfigp usdt = liveConfigIncomep != null ? liveConfigIncomep.getUsdt() : null;
        int i2 = i * 100;
        int i3 = 0;
        if (usdt == null || usdt.isMSwitch()) {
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
                    if (i2 < (usdt != null ? usdt.getPerMinAmount() : 0)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        Object[] objArr = new Object[1];
                        if (usdt != null) {
                            num = Integer.valueOf(usdt.getRealMinAmount());
                        }
                        objArr[0] = num;
                        str = String.format("最低提现金额为%d", Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    } else {
                        if (i2 % (usdt != null ? usdt.getPerCardinalNumber() : 0) != 0) {
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            Object[] objArr2 = new Object[1];
                            if (usdt != null) {
                                num = Integer.valueOf(usdt.getRealCardinalNumber());
                            }
                            objArr2[0] = num;
                            str = String.format("提现金额至少为%d的倍数", Arrays.copyOf(objArr2, objArr2.length));
                            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                        } else {
                            if (i2 >= (usdt != null ? usdt.getPerMinAmount() : 0)) {
                                if (i2 <= (usdt != null ? usdt.getPerMaxAmount() : 0)) {
                                    str = null;
                                }
                            }
                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                            Object[] objArr3 = new Object[2];
                            objArr3[0] = usdt != null ? Integer.valueOf(usdt.getRealMinAmount()) : null;
                            if (usdt != null) {
                                num = Integer.valueOf(usdt.getRealMaxAmount());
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
        int i4 = i2 / 100;
        if (usdt != null) {
            i3 = usdt.getPerTaxRate();
        }
        int i5 = i4 * i3;
        WithDrawMoneyDialog withDrawMoneyDialog2 = this.moneyDialog;
        if (withDrawMoneyDialog2 != null) {
            withDrawMoneyDialog2.setText(i2, i5, i2 - i5);
        }
    }
}
