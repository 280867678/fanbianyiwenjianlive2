package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.graphics.Typeface;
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
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundFrameLayout;
import com.flyco.roundview.RoundTextView;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.AmountInvestedView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001#B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0016\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006$"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "investListener", "Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "getInvestListener", "()Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "setInvestListener", "(Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;)V", "money", "", "getMoney", "()I", "setMoney", "(I)V", "totalMoney", "getTotalMoney", "setTotalMoney", "getValueMoney", "getWinRate", "", "initOnClickListener", "", "initView", "setFocusable", "setInvestedMoney", "setNoInvestedMoney", "setTotalInvestedMoney", "setmInvestListener", "setmMoney", "mMoney", "InvestListener", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.AmountInvestedView */
/* loaded from: classes11.dex */
public final class AmountInvestedView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private InvestListener investListener;
    private int money;
    private int totalMoney;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "", "investMoney", "", "money", "", "position", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.AmountInvestedView$InvestListener */
    /* loaded from: classes11.dex */
    public interface InvestListener {
        void investMoney(int i, int i2);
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
    public AmountInvestedView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ AmountInvestedView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final int getMoney() {
        return this.money;
    }

    public final void setMoney(int i) {
        this.money = i;
    }

    public final int getTotalMoney() {
        return this.totalMoney;
    }

    public final void setTotalMoney(int i) {
        this.totalMoney = i;
    }

    @Nullable
    public final InvestListener getInvestListener() {
        return this.investListener;
    }

    public final void setInvestListener(@Nullable InvestListener investListener) {
        this.investListener = investListener;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_amount_invested, (ViewGroup) this, true);
        initOnClickListener();
    }

    private final void initOnClickListener() {
        ((RoundFrameLayout) _$_findCachedViewById(C4334R.C4339id.rl_sub)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.AmountInvestedView$initOnClickListener$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int valueMoney;
                valueMoney = AmountInvestedView.this.getValueMoney();
                int i = valueMoney - 1;
                if (i >= 0) {
                    AmountInvestedView.this.setFocusable();
                    AmountInvestedView.this.setmMoney(i);
                }
            }
        });
        ((RoundFrameLayout) _$_findCachedViewById(C4334R.C4339id.rl_add)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.AmountInvestedView$initOnClickListener$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int valueMoney;
                AmountInvestedView.this.setFocusable();
                AmountInvestedView amountInvestedView = AmountInvestedView.this;
                valueMoney = amountInvestedView.getValueMoney();
                amountInvestedView.setmMoney(valueMoney + 1);
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.AmountInvestedView$initOnClickListener$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                int valueMoney;
                AmountInvestedView.InvestListener investListener = AmountInvestedView.this.getInvestListener();
                if (investListener != null) {
                    valueMoney = AmountInvestedView.this.getValueMoney();
                    investListener.investMoney(valueMoney, 0);
                }
            }
        });
        ((EditText) _$_findCachedViewById(C4334R.C4339id.tv_value)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.AmountInvestedView$initOnClickListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((EditText) AmountInvestedView.this._$_findCachedViewById(C4334R.C4339id.tv_value)).requestFocus();
            }
        });
        ((EditText) _$_findCachedViewById(C4334R.C4339id.tv_value)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.community.mvp.ui.widget.AmountInvestedView$initOnClickListener$5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                int valueMoney;
                String valueOf = String.valueOf(editable);
                if (valueOf == null || valueOf.length() == 0) {
                    AmountInvestedView.this.setmMoney(0);
                    return;
                }
                String valueOf2 = String.valueOf(editable);
                if (valueOf2.length() > 1 && Intrinsics.areEqual(String.valueOf(valueOf2.charAt(0)), "0")) {
                    EditText editText = (EditText) AmountInvestedView.this._$_findCachedViewById(C4334R.C4339id.tv_value);
                    int length = valueOf2.length();
                    if (valueOf2 != null) {
                        String substring = valueOf2.substring(1, length);
                        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        editText.setText(substring);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                } else if (valueOf2.length() > 5) {
                    ((EditText) AmountInvestedView.this._$_findCachedViewById(C4334R.C4339id.tv_value)).setText("99999");
                }
                EditText tv_value = (EditText) AmountInvestedView.this._$_findCachedViewById(C4334R.C4339id.tv_value);
                Intrinsics.checkNotNullExpressionValue(tv_value, "tv_value");
                ((EditText) AmountInvestedView.this._$_findCachedViewById(C4334R.C4339id.tv_value)).setSelection(tv_value.getText().length());
                valueMoney = AmountInvestedView.this.getValueMoney();
                if (valueMoney == 0) {
                    AmountInvestedView.this.setNoInvestedMoney();
                } else {
                    AmountInvestedView.this.setInvestedMoney();
                }
            }
        });
    }

    public final void setTotalInvestedMoney(int i, int i2) {
        this.totalMoney = i;
        this.money = i2;
        setmMoney(0);
        if (i2 == 0) {
            TextView tv_invested = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_invested);
            Intrinsics.checkNotNullExpressionValue(tv_invested, "tv_invested");
            tv_invested.setVisibility(8);
            TextView tv_tips = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_tips);
            Intrinsics.checkNotNullExpressionValue(tv_tips, "tv_tips");
            tv_tips.setText("投入金额立即参与本次活动！");
            return;
        }
        TextView tv_invested2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_invested);
        Intrinsics.checkNotNullExpressionValue(tv_invested2, "tv_invested");
        tv_invested2.setVisibility(0);
        TextView tv_invested3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_invested);
        Intrinsics.checkNotNullExpressionValue(tv_invested3, "tv_invested");
        tv_invested3.setText("我的本期投入：" + (i2 / 100) + (char) 20803);
        TextView tv_tips2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(tv_tips2, "tv_tips");
        tv_tips2.setText("（我的中奖概率：" + getWinRate() + "%）");
    }

    public final void setmMoney(int i) {
        ((EditText) _$_findCachedViewById(C4334R.C4339id.tv_value)).setText(String.valueOf(i));
    }

    public final void setFocusable() {
        LinearLayout ll_layout = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_layout);
        Intrinsics.checkNotNullExpressionValue(ll_layout, "ll_layout");
        ll_layout.setFocusable(true);
        LinearLayout ll_layout2 = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_layout);
        Intrinsics.checkNotNullExpressionValue(ll_layout2, "ll_layout");
        ll_layout2.setFocusableInTouchMode(true);
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_layout)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNoInvestedMoney() {
        ((RoundFrameLayout) _$_findCachedViewById(C4334R.C4339id.rl_sub)).setCornerBackgroundColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_e5e5e5));
        RoundTextView rt_btn = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(rt_btn, "rt_btn");
        RoundViewDelegate roundViewDelegate = rt_btn.getDelegate();
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_main));
        Intrinsics.checkNotNullExpressionValue(roundViewDelegate, "roundViewDelegate");
        roundViewDelegate.setStrokeColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_main));
        roundViewDelegate.setStrokeWidth(1);
        roundViewDelegate.setBackgroundColor(ContextCompat.getColor(getContext(), C4334R.C4337color.public_white));
        RoundTextView rt_btn2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(rt_btn2, "rt_btn");
        rt_btn2.setTypeface(Typeface.DEFAULT);
        RoundTextView rt_btn3 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(rt_btn3, "rt_btn");
        rt_btn3.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInvestedMoney() {
        ((RoundFrameLayout) _$_findCachedViewById(C4334R.C4339id.rl_sub)).setCornerBackgroundColor(ContextCompat.getColor(getContext(), C4334R.C4337color.theme2));
        RoundTextView rt_btn = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(rt_btn, "rt_btn");
        RoundViewDelegate roundViewDelegate = rt_btn.getDelegate();
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_btn_text));
        Intrinsics.checkNotNullExpressionValue(roundViewDelegate, "roundViewDelegate");
        roundViewDelegate.setStrokeColor(ContextCompat.getColor(getContext(), C4334R.C4337color.transparent));
        roundViewDelegate.setStrokeWidth((int) DeviceUtils.dpToPixel(getContext(), 0.0f));
        roundViewDelegate.setBackgroundColor(ContextCompat.getColor(getContext(), C4334R.C4337color.theme2));
        RoundTextView rt_btn2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(rt_btn2, "rt_btn");
        rt_btn2.setTypeface(Typeface.DEFAULT_BOLD);
        RoundTextView rt_btn3 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(rt_btn3, "rt_btn");
        rt_btn3.setEnabled(true);
    }

    private final double getWinRate() {
        int i = this.totalMoney;
        if (i == 0) {
            Double formatFourNumber = MoneyUtils.formatFourNumber(100);
            Intrinsics.checkNotNullExpressionValue(formatFourNumber, "MoneyUtils.formatFourNumber(100.toDouble())");
            return formatFourNumber.doubleValue();
        }
        double d = this.money;
        double d2 = i;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = 100;
        Double.isNaN(d3);
        Double formatFourNumber2 = MoneyUtils.formatFourNumber((d / d2) * d3);
        Intrinsics.checkNotNullExpressionValue(formatFourNumber2, "MoneyUtils.formatFourNum…ble() / totalMoney * 100)");
        return formatFourNumber2.doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getValueMoney() {
        EditText tv_value = (EditText) _$_findCachedViewById(C4334R.C4339id.tv_value);
        Intrinsics.checkNotNullExpressionValue(tv_value, "tv_value");
        return Integer.parseInt(tv_value.getText().toString());
    }

    public final void setmInvestListener(@NotNull InvestListener investListener) {
        Intrinsics.checkNotNullParameter(investListener, "investListener");
        this.investListener = investListener;
    }
}
