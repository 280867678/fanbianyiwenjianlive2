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
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.pay.C5080R;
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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020,J\u0006\u00102\u001a\u00020,J\u0006\u00103\u001a\u00020,J\u0006\u00104\u001a\u00020,J\u0010\u00105\u001a\u00020,2\b\u00106\u001a\u0004\u0018\u000100J\u000e\u00107\u001a\u00020,2\u0006\u00108\u001a\u000209R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001c\u0010%\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\u001c\u0010(\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001e¨\u0006:"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/UnBindUsdtView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "etUsdt", "Landroid/widget/EditText;", "getEtUsdt", "()Landroid/widget/EditText;", "setEtUsdt", "(Landroid/widget/EditText;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "getMOnClickListener", "()Landroid/view/View$OnClickListener;", "setMOnClickListener", "(Landroid/view/View$OnClickListener;)V", "tvPayFree", "Landroid/widget/TextView;", "getTvPayFree", "()Landroid/widget/TextView;", "setTvPayFree", "(Landroid/widget/TextView;)V", "tvTips2", "getTvTips2", "setTvTips2", "tvTips3", "getTvTips3", "setTvTips3", "tvTips4", "getTvTips4", "setTvTips4", "tvUsdt", "getTvUsdt", "setTvUsdt", "enableBindBtn", "", "isEnable", "", "getUsdtText", "", "initId", "initListener", "initView", "initWalletTips", "setPayFree", "text", "setTips2Text", AopConstants.TIME_KEY, "", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.UnBindUsdtView */
/* loaded from: classes2.dex */
public final class UnBindUsdtView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private EditText etUsdt;
    private final Lazy feedBackServiceBizService$delegate;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnBindUsdtView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(UnBindUsdtView$feedBackServiceBizService$2.INSTANCE);
        this.feedBackServiceBizService$delegate = lazy;
        initView();
        initId();
        initListener();
    }

    public /* synthetic */ UnBindUsdtView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_unbind_usdt, (ViewGroup) null, false);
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
        this.tvUsdt = (TextView) findViewById(C5080R.C5085id.tv_usdt);
        this.tvPayFree = (TextView) findViewById(C5080R.C5085id.tv_pay_free);
    }

    public final void initListener() {
        EditText editText = this.etUsdt;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindUsdtView$initListener$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable editable) {
                    UnBindUsdtView.this.enableBindBtn(String.valueOf(editable).length() > 0);
                }
            });
        }
        TextStyleUtils.setSelectStyleText(getContext(), getResources().getString(C5080R.string.withdraw_tips_usdt_3), "联系客服", C5080R.C5083color.color_theme1, this.tvTips3, new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindUsdtView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackServiceBizService feedBackServiceBizService;
                feedBackServiceBizService = UnBindUsdtView.this.getFeedBackServiceBizService();
                feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
            }
        });
        TextView textView = this.tvUsdt;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.UnBindUsdtView$initListener$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    View.OnClickListener mOnClickListener = UnBindUsdtView.this.getMOnClickListener();
                    if (mOnClickListener != null) {
                        mOnClickListener.onClick(view);
                    }
                }
            });
        }
    }

    public final void initWalletTips() {
        boolean isShowWalletTips = BindBankAlipayInfop.isShowWalletTips();
        TextView textView = this.tvTips4;
        if (textView != null) {
            textView.setVisibility(isShowWalletTips ? 0 : 8);
        }
        if (isShowWalletTips) {
            TextStyleUtils.setSelectStyleText(getContext(), getResources().getString(C5080R.string.withdraw_tips_usdt_4), "创建钱包教程", C5080R.C5083color.color_theme1, this.tvTips4, UnBindUsdtView$initWalletTips$1.INSTANCE);
        }
    }

    public final void setPayFree(@Nullable String str) {
        TextView textView = this.tvPayFree;
        if (textView != null) {
            if (str == null) {
                str = "手续费";
            }
            textView.setText(str);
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

    public final void setTips2Text(long j) {
        TextView textView = this.tvTips2;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = context.getResources().getString(C5080R.string.withdraw_tips_usdt_2);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ing.withdraw_tips_usdt_2)");
            Object[] objArr = {TimesUtils.getWeekOfDate(j)};
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            textView.setText(format);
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
