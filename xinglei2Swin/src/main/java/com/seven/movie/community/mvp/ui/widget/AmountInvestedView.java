package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundFrameLayout;
import com.flyco.roundview.RoundTextView;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001#B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0016\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006$"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "investListener", "Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "getInvestListener", "()Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "setInvestListener", "(Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;)V", "money", "", "getMoney", "()I", "setMoney", "(I)V", "totalMoney", "getTotalMoney", "setTotalMoney", "getValueMoney", "getWinRate", "", "initOnClickListener", "", "initView", "setFocusable", "setInvestedMoney", "setNoInvestedMoney", "setTotalInvestedMoney", "setmInvestListener", "setmMoney", "mMoney", "InvestListener", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AmountInvestedView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private InvestListener investListener;
    private int money;
    private int totalMoney;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "", "investMoney", "", "money", "", "position", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public AmountInvestedView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ AmountInvestedView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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
        LayoutInflater.from(getContext()).inflate(R.layout.widget_amount_invested, this, true);
        initOnClickListener();
    }

    private final void initOnClickListener() {
        ((RoundFrameLayout) _$_findCachedViewById(R.id.rl_sub)).setOnClickListener(new AmountInvestedView$initOnClickListener$1(this));
        ((RoundFrameLayout) _$_findCachedViewById(R.id.rl_add)).setOnClickListener(new AmountInvestedView$initOnClickListener$2(this));
        ((RoundTextView) _$_findCachedViewById(R.id.rt_btn)).setOnClickListener(new AmountInvestedView$initOnClickListener$3(this));
        ((EditText) _$_findCachedViewById(R.id.tv_value)).setOnClickListener(new AmountInvestedView$initOnClickListener$4(this));
        ((EditText) _$_findCachedViewById(R.id.tv_value)).addTextChangedListener(new AmountInvestedView$initOnClickListener$5(this));
    }

    public final void setTotalInvestedMoney(int i, int i2) {
        this.totalMoney = i;
        this.money = i2;
        setmMoney(0);
        String str = "tv_tips";
        String str2 = "tv_invested";
        if (i2 == 0) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_invested);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setVisibility(8);
            textView = (TextView) _$_findCachedViewById(R.id.tv_tips);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("投入金额立即参与本次活动！");
            return;
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_invested);
        Intrinsics.checkNotNullExpressionValue(textView2, str2);
        textView2.setVisibility(0);
        textView = (TextView) _$_findCachedViewById(R.id.tv_invested);
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("我的本期投入：");
        stringBuilder.append(i2 / 100);
        stringBuilder.append(20803);
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        i2 = new StringBuilder();
        i2.append("（我的中奖概率：");
        i2.append(getWinRate());
        i2.append("%）");
        textView.setText(i2.toString());
    }

    public final void setmMoney(int i) {
        ((EditText) _$_findCachedViewById(R.id.tv_value)).setText(String.valueOf(i));
    }

    public final void setFocusable() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_layout);
        String str = "ll_layout";
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        linearLayout.setFocusable(true);
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_layout);
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        linearLayout.setFocusableInTouchMode(true);
        ((LinearLayout) _$_findCachedViewById(R.id.ll_layout)).requestFocus();
    }

    private final void setNoInvestedMoney() {
        ((RoundFrameLayout) _$_findCachedViewById(R.id.rl_sub)).setCornerBackgroundColor(ContextCompat.getColor(getContext(), R.color.color_e5e5e5));
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rt_btn);
        String str = "rt_btn";
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        RoundViewDelegate delegate = roundTextView.getDelegate();
        ((RoundTextView) _$_findCachedViewById(R.id.rt_btn)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_main));
        Intrinsics.checkNotNullExpressionValue(delegate, "roundViewDelegate");
        delegate.setStrokeColor(ContextCompat.getColor(getContext(), R.color.color_main));
        delegate.setStrokeWidth(1);
        delegate.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.public_white));
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        roundTextView.setTypeface(Typeface.DEFAULT);
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        roundTextView.setEnabled(false);
    }

    private final void setInvestedMoney() {
        ((RoundFrameLayout) _$_findCachedViewById(R.id.rl_sub)).setCornerBackgroundColor(ContextCompat.getColor(getContext(), R.color.theme2));
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rt_btn);
        String str = "rt_btn";
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        RoundViewDelegate delegate = roundTextView.getDelegate();
        ((RoundTextView) _$_findCachedViewById(R.id.rt_btn)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_btn_text));
        Intrinsics.checkNotNullExpressionValue(delegate, "roundViewDelegate");
        delegate.setStrokeColor(ContextCompat.getColor(getContext(), R.color.transparent));
        delegate.setStrokeWidth((int) DeviceUtils.dpToPixel(getContext(), 0.0f));
        delegate.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.theme2));
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        roundTextView.setTypeface(Typeface.DEFAULT_BOLD);
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rt_btn);
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        roundTextView.setEnabled(true);
    }

    private final double getWinRate() {
        int i = this.totalMoney;
        if (i == 0) {
            Double formatFourNumber = MoneyUtils.formatFourNumber((double) 100);
            Intrinsics.checkNotNullExpressionValue(formatFourNumber, "MoneyUtils.formatFourNumber(100.toDouble())");
            return formatFourNumber.doubleValue();
        }
        double d = (double) this.money;
        double d2 = (double) i;
        Double.isNaN(d);
        Double.isNaN(d2);
        d /= d2;
        double d3 = (double) 100;
        Double.isNaN(d3);
        formatFourNumber = MoneyUtils.formatFourNumber(d * d3);
        Intrinsics.checkNotNullExpressionValue(formatFourNumber, "MoneyUtils.formatFourNum…ble() / totalMoney * 100)");
        return formatFourNumber.doubleValue();
    }

    private final int getValueMoney() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.tv_value);
        Intrinsics.checkNotNullExpressionValue(editText, "tv_value");
        return Integer.parseInt(editText.getText().toString());
    }

    public final void setmInvestListener(@NotNull InvestListener investListener) {
        Intrinsics.checkNotNullParameter(investListener, "investListener");
        this.investListener = investListener;
    }
}
