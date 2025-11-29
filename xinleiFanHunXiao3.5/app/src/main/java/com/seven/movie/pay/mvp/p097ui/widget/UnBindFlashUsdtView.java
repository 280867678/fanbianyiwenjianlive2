package com.seven.movie.pay.mvp.p097ui.widget;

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
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtNewConfigp;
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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u000209J\u0006\u0010:\u001a\u000205J\u0006\u0010;\u001a\u000205J\u0006\u0010<\u001a\u000205J\u0006\u0010=\u001a\u000205J\u0010\u0010>\u001a\u0002052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010?\u001a\u0002052\u0006\u0010@\u001a\u00020AJ\u0006\u0010B\u001a\u000205J\u000e\u0010C\u001a\u0002052\u0006\u0010@\u001a\u00020AR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001c\u0010(\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001c\u0010+\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\u001c\u0010.\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R\u001c\u00101\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\"\"\u0004\b3\u0010$¨\u0006D"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/UnBindFlashUsdtView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "etUsdt", "Landroid/widget/EditText;", "getEtUsdt", "()Landroid/widget/EditText;", "setEtUsdt", "(Landroid/widget/EditText;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "getMLiveConfigIncomep", "()Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setMLiveConfigIncomep", "(Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "getMOnClickListener", "()Landroid/view/View$OnClickListener;", "setMOnClickListener", "(Landroid/view/View$OnClickListener;)V", "tvPayFree", "Landroid/widget/TextView;", "getTvPayFree", "()Landroid/widget/TextView;", "setTvPayFree", "(Landroid/widget/TextView;)V", "tvTips2", "getTvTips2", "setTvTips2", "tvTips3", "getTvTips3", "setTvTips3", "tvTips4", "getTvTips4", "setTvTips4", "tvTips5", "getTvTips5", "setTvTips5", "tvUsdt", "getTvUsdt", "setTvUsdt", "enableBindBtn", "", "isEnable", "", "getUsdtText", "", "initId", "initListener", "initView", "initWalletTips", "setLiveConfigIncomep", "setPayFree", "num", "", "setTime", "setTips2Text", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindFlashUsdtView */
/* loaded from: classes2.dex */
public final class UnBindFlashUsdtView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private EditText etUsdt;
    private final Lazy feedBackServiceBizService$delegate;
    @Nullable
    private LiveConfigIncomep mLiveConfigIncomep;
    @Nullable
    private View.OnClickListener mOnClickListener;
    @Nullable
    private TextView tvPayFree;
    @Nullable
    private TextView tvTips2;
    @Nullable
    private TextView tvTips3;
    @Nullable
    private TextView tvTips4;
    @Nullable
    private TextView tvTips5;
    @Nullable
    private TextView tvUsdt;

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

    public final void setTime() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnBindFlashUsdtView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(UnBindFlashUsdtView$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy;
        initView();
        initId();
        initListener();
    }

    public /* synthetic */ UnBindFlashUsdtView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final EditText getEtUsdt() {
        return this.etUsdt;
    }

    public final void setEtUsdt(@Nullable EditText editText) {
        this.etUsdt = editText;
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
    public final TextView getTvUsdt() {
        return this.tvUsdt;
    }

    public final void setTvUsdt(@Nullable TextView textView) {
        this.tvUsdt = textView;
    }

    @Nullable
    public final TextView getTvPayFree() {
        return this.tvPayFree;
    }

    public final void setTvPayFree(@Nullable TextView textView) {
        this.tvPayFree = textView;
    }

    @Nullable
    public final View.OnClickListener getMOnClickListener() {
        return this.mOnClickListener;
    }

    public final void setMOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    @Nullable
    public final LiveConfigIncomep getMLiveConfigIncomep() {
        return this.mLiveConfigIncomep;
    }

    public final void setMLiveConfigIncomep(@Nullable LiveConfigIncomep liveConfigIncomep) {
        this.mLiveConfigIncomep = liveConfigIncomep;
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_unbind_flash_usdt, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
    }

    public final void initId() {
        this.etUsdt = (EditText) findViewById(C5080R.C5085id.et_usdt);
        this.tvTips2 = (TextView) findViewById(C5080R.C5085id.tv_tips2);
        this.tvTips3 = (TextView) findViewById(C5080R.C5085id.tv_tips3);
        this.tvTips4 = (TextView) findViewById(C5080R.C5085id.tv_tips4);
        this.tvTips5 = (TextView) findViewById(C5080R.C5085id.tv_tips5);
        this.tvUsdt = (TextView) findViewById(C5080R.C5085id.tv_usdt);
        this.tvPayFree = (TextView) findViewById(C5080R.C5085id.tv_pay_free);
    }

    public final void initListener() {
        EditText editText = this.etUsdt;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindFlashUsdtView$initListener$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable editable) {
                    UnBindFlashUsdtView.this.enableBindBtn(String.valueOf(editable).length() > 0);
                }
            });
        }
        TextStyleUtils.setSelectStyleText(getContext(), getResources().getString(C5080R.string.withdraw_tips_usdt_3), "联系客服", C5080R.C5083color.color_theme1, this.tvTips3, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindFlashUsdtView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackServiceBizService feedBackServiceBizService;
                feedBackServiceBizService = UnBindFlashUsdtView.this.getFeedBackServiceBizService();
                feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        TextView textView = this.tvUsdt;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindFlashUsdtView$initListener$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    View.OnClickListener mOnClickListener = UnBindFlashUsdtView.this.getMOnClickListener();
                    if (mOnClickListener != null) {
                        mOnClickListener.onClick(view);
                    }
                }
            });
        }
    }

    public final void setLiveConfigIncomep(@Nullable LiveConfigIncomep liveConfigIncomep) {
        UsdtNewConfigp usdtFlash;
        this.mLiveConfigIncomep = liveConfigIncomep;
        if (liveConfigIncomep != null && (usdtFlash = liveConfigIncomep.getUsdtFlash()) != null) {
            setPayFree(usdtFlash.getPerTaxRate());
        }
    }

    public final void setPayFree(double d) {
        setTips2Text(d);
    }

    public final void initWalletTips() {
        int i;
        boolean isShowWalletTips = BindBankAlipayInfop.isShowWalletTips();
        TextView textView = this.tvTips4;
        if (textView != null) {
            textView.setVisibility(isShowWalletTips ? 0 : 8);
        }
        if (isShowWalletTips) {
            TextStyleUtils.setSelectStyleText(getContext(), getResources().getString(C5080R.string.withdraw_tips_usdt_4), "创建钱包教程", C5080R.C5083color.color_theme1, this.tvTips4, UnBindFlashUsdtView$initWalletTips$1.INSTANCE);
            i = 7;
        } else {
            i = 6;
        }
        TextView textView2 = this.tvTips5;
        if (textView2 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = context.getResources().getString(C5080R.string.withdraw_tips_flash_usdt_5);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…thdraw_tips_flash_usdt_5)");
            Object[] objArr = {Integer.valueOf(i)};
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            textView2.setText(format);
        }
    }

    public final void enableBindBtn(boolean z) {
        TextView textView = this.tvUsdt;
        if (textView != null) {
            textView.setEnabled(z);
        }
        TextView textView2 = this.tvUsdt;
        if (textView2 != null) {
            textView2.setBackgroundResource(z ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
        }
        TextView textView3 = this.tvUsdt;
        if (textView3 != null) {
            textView3.setTextColor(ContextCompat.getColor(getContext(), z ? C5080R.C5083color.color_btn_text : C5080R.C5083color.public_white));
        }
    }

    public final void setTips2Text(double d) {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Integer[] usdtFlash = sessionUser != null ? sessionUser.getUsdtFlash() : null;
        if (usdtFlash == null) {
            return;
        }
        if (d == 0.0d) {
            TextView textView = this.tvTips2;
            if (textView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                String string = context.getResources().getString(C5080R.string.withdraw_tips_flash_usdt_free_2);
                Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…w_tips_flash_usdt_free_2)");
                Object[] objArr = {usdtFlash[0], usdtFlash[1]};
                String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
                Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                textView.setText(format);
            }
            TextView textView2 = this.tvPayFree;
            if (textView2 != null) {
                textView2.setText("USDT闪提不需要手续费");
                return;
            }
            return;
        }
        TextView textView3 = this.tvTips2;
        if (textView3 != null) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            String string2 = context2.getResources().getString(C5080R.string.withdraw_tips_flash_usdt_2);
            Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…thdraw_tips_flash_usdt_2)");
            Object[] objArr2 = {usdtFlash[0], usdtFlash[1], MoneyUtils.getRealMoney(d)};
            String format2 = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format2, "java.lang.String.format(format, *args)");
            textView3.setText(format2);
        }
        TextView textView4 = this.tvPayFree;
        if (textView4 != null) {
            textView4.setText("手续费" + MoneyUtils.getRealMoney(d) + "颗USDT");
        }
    }

    @NotNull
    public final String getUsdtText() {
        Editable text;
        String obj;
        EditText editText = this.etUsdt;
        return (editText == null || (text = editText.getText()) == null || (obj = text.toString()) == null) ? "" : obj;
    }
}
