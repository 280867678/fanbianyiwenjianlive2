package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.HideUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.BindView;
import com.seven.movie.commonres.widget.WithDrawMoneyDialog;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001WB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020@J\u0006\u0010D\u001a\u00020@J\u0006\u0010E\u001a\u00020@J\u0010\u0010F\u001a\u00020@2\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010KJ\u0010\u0010L\u001a\u00020@2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u001e\u0010M\u001a\u00020@2\u0006\u0010N\u001a\u00020H2\u0006\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020HJ\u0010\u0010Q\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010KJ\u000e\u0010R\u001a\u00020@2\u0006\u0010P\u001a\u00020HJ\u0010\u0010S\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010KJ\u000e\u0010T\u001a\u00020@2\u0006\u0010U\u001a\u00020VR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001c\u00100\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u001c\u00103\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,R\u001c\u00106\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R\u001c\u00109\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010*\"\u0004\b;\u0010,R\u001c\u0010<\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010*\"\u0004\b>\u0010,¨\u0006X"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindview", "Lcom/seven/movie/commonres/widget/BindView;", "getBindview", "()Lcom/seven/movie/commonres/widget/BindView;", "setBindview", "(Lcom/seven/movie/commonres/widget/BindView;)V", "edtMoney", "Landroid/widget/EditText;", "getEdtMoney", "()Landroid/widget/EditText;", "setEdtMoney", "(Landroid/widget/EditText;)V", "feedBackServiceBizService", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "getFeedBackServiceBizService", "()Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "feedBackServiceBizService$delegate", "Lkotlin/Lazy;", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "getMLiveConfigIncomep", "()Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setMLiveConfigIncomep", "(Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;)V", "moneyDialog", "Lcom/seven/movie/commonres/widget/WithDrawMoneyDialog;", "payOnClickListener", "Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "getPayOnClickListener", "()Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "setPayOnClickListener", "(Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;)V", "tvPay", "Landroid/widget/TextView;", "getTvPay", "()Landroid/widget/TextView;", "setTvPay", "(Landroid/widget/TextView;)V", "tvPayFree", "getTvPayFree", "setTvPayFree", "tvTips1", "getTvTips1", "setTvTips1", "tvTips2", "getTvTips2", "setTvTips2", "tvTips3", "getTvTips3", "setTvTips3", "tvTips4", "getTvTips4", "setTvTips4", "tvTips5", "getTvTips5", "setTvTips5", "enableBindBtn", "", "isEnable", "", "initId", "initListener", "initView", "payInfo", "money1", "", "setErcText", "text", "", "setLiveConfigIncomep", "setMinAndMax", "min", "max", "num", "setPayBtnText", "setPayFree", "setTextName", "setTips4Text", "time", "", "PayOnClickListener", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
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

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/BindUsdtView$PayOnClickListener;", "", "payOnClick", "", "money", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public interface PayOnClickListener {
        void payOnClick(@Nullable String str);
    }

    private final FeedBackServiceBizService getFeedBackServiceBizService() {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public BindUsdtView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.feedBackServiceBizService$delegate = LazyKt__LazyJVMKt.lazy(BindUsdtView$feedBackServiceBizService$2.INSTANCE);
        initView();
        initId();
        initListener();
    }

    public /* synthetic */ BindUsdtView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_bind_usdt, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
    }

    public final void initId() {
        this.bindview = (BindView) findViewById(R.id.bv_bank_card);
        this.edtMoney = (EditText) findViewById(R.id.edt_money);
        this.tvTips1 = (TextView) findViewById(R.id.tv_tips1);
        this.tvTips2 = (TextView) findViewById(R.id.tv_tips2);
        this.tvTips3 = (TextView) findViewById(R.id.tv_tips3);
        this.tvTips4 = (TextView) findViewById(R.id.tv_tips4);
        this.tvTips5 = (TextView) findViewById(R.id.tv_tips5);
        this.tvPay = (TextView) findViewById(R.id.tv_pay);
        this.tvPayFree = (TextView) findViewById(R.id.tv_pay_free);
    }

    public final void initListener() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        this.moneyDialog = new WithDrawMoneyDialog(appManager.getTopActivity());
        WithDrawMoneyDialog withDrawMoneyDialog = this.moneyDialog;
        Intrinsics.checkNotNull(withDrawMoneyDialog);
        withDrawMoneyDialog.setOnClickListener(new BindUsdtView$initListener$1(this));
        EditText editText = this.edtMoney;
        if (editText != null) {
            editText.addTextChangedListener(new BindUsdtView$initListener$2(this));
        }
        TextStyleUtils.setSelectStyleText(getContext(), "7.如有疑问，请联系客服", "联系客服", R.color.color_theme1, this.tvTips5, new BindUsdtView$initListener$3(this));
        TextView textView = this.tvPay;
        if (textView != null) {
            textView.setOnClickListener(new BindUsdtView$initListener$4(this));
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
        textView = this.tvPay;
        if (textView != null) {
            textView.setBackgroundResource(z ? R.drawable.btn_white_nomal : R.drawable.btn_white_enable_nomal);
        }
        textView = this.tvPay;
        if (textView != null) {
            textView.setTextColor(ContextCompat.getColor(getContext(), z ? R.color.color_btn_text : R.color.public_white));
        }
    }

    public final void setMinAndMax(int i, int i2, int i3) {
        TextView textView = this.tvTips1;
        String str = "java.lang.String.format(format, *args)";
        String str2 = "context";
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, str2);
            String string = context.getResources().getString(R.string.withdraw_tips_usdt_bind_1);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ithdraw_tips_usdt_bind_1)");
            Object[] objArr = new Object[]{String.valueOf(i), String.valueOf(i2)};
            i = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(i, str);
            textView.setText(i);
        }
        i = this.tvTips2;
        if (i != 0) {
            i2 = StringCompanionObject.INSTANCE;
            i2 = getContext();
            Intrinsics.checkNotNullExpressionValue(i2, str2);
            i2 = i2.getResources().getString(R.string.withdraw_tips_usdt_bind_2);
            Intrinsics.checkNotNullExpressionValue(i2, "context.resources.getStr…ithdraw_tips_usdt_bind_2)");
            Object[] objArr2 = new Object[]{Integer.valueOf(i3)};
            i2 = String.format(i2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(i2, str);
            i.setText(i2);
        }
    }

    public final void setTips4Text(long j) {
        TextView textView = this.tvTips3;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String string = context.getResources().getString(R.string.withdraw_tips_usdt_bind_3);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ithdraw_tips_usdt_bind_3)");
            Object[] objArr = new Object[]{TimesUtils.getWeekOfDate(j)};
            j = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(j, "java.lang.String.format(format, *args)");
            textView.setText(j);
        }
    }

    public final void setPayFree(int i) {
        if (i == 0) {
            i = this.tvPayFree;
            if (i != 0) {
                i.setText("USDT提现不需要手续费");
            }
            i = this.tvTips4;
            if (i != 0) {
                i.setText("6.USDT提现不需要手续费");
                return;
            }
            return;
        }
        TextView textView = this.tvPayFree;
        if (textView != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("手续费");
            stringBuilder.append(i);
            stringBuilder.append('%');
            textView.setText(stringBuilder.toString());
        }
        textView = this.tvTips4;
        if (textView != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("6.提现会扣除");
            stringBuilder.append(i);
            stringBuilder.append("%手续费");
            textView.setText(stringBuilder.toString());
        }
    }

    private final void payInfo(int i) {
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        String str = "提现功能正在维护中，请稍后再试";
        if (liveConfigIncomep == null) {
            ToastUtils.showShort(str);
            return;
        }
        Integer num = null;
        UsdtConfigp usdt = liveConfigIncomep != null ? liveConfigIncomep.getUsdt() : null;
        i *= 100;
        int i2 = 0;
        if (usdt == null || usdt.isMSwitch()) {
            LiveConfigIncomep liveConfigIncomep2 = this.mLiveConfigIncomep;
            Long withdrawAmount = liveConfigIncomep2 != null ? liveConfigIncomep2.getWithdrawAmount() : null;
            long j = 0;
            if (withdrawAmount != null) {
                if (withdrawAmount.longValue() == 0) {
                    str = "无可提现金额";
                }
            }
            liveConfigIncomep2 = this.mLiveConfigIncomep;
            if (liveConfigIncomep2 != null) {
                withdrawAmount = liveConfigIncomep2.getWithdrawAmount();
                if (withdrawAmount != null) {
                    j = withdrawAmount.longValue();
                }
            }
            if (j < ((long) i)) {
                str = "可提现金额不足，无法提现";
            } else {
                String str2 = "java.lang.String.format(format, *args)";
                StringCompanionObject stringCompanionObject;
                Object[] objArr;
                if (i < (usdt != null ? usdt.getPerMinAmount() : 0)) {
                    stringCompanionObject = StringCompanionObject.INSTANCE;
                    objArr = new Object[1];
                    if (usdt != null) {
                        num = Integer.valueOf(usdt.getRealMinAmount());
                    }
                    objArr[0] = num;
                    str = String.format("最低提现金额为%d", Arrays.copyOf(objArr, objArr.length));
                    Intrinsics.checkNotNullExpressionValue(str, str2);
                } else {
                    if (i % (usdt != null ? usdt.getPerCardinalNumber() : 0) != 0) {
                        stringCompanionObject = StringCompanionObject.INSTANCE;
                        objArr = new Object[1];
                        if (usdt != null) {
                            num = Integer.valueOf(usdt.getRealCardinalNumber());
                        }
                        objArr[0] = num;
                        str = String.format("提现金额至少为%d的倍数", Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkNotNullExpressionValue(str, str2);
                    } else {
                        if (i >= (usdt != null ? usdt.getPerMinAmount() : 0)) {
                            if (i <= (usdt != null ? usdt.getPerMaxAmount() : 0)) {
                                str = null;
                            }
                        }
                        stringCompanionObject = StringCompanionObject.INSTANCE;
                        objArr = new Object[2];
                        objArr[0] = usdt != null ? Integer.valueOf(usdt.getRealMinAmount()) : null;
                        if (usdt != null) {
                            num = Integer.valueOf(usdt.getRealMaxAmount());
                        }
                        objArr[1] = num;
                        str = String.format("单笔提现金额需在%d~%d元之间", Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkNotNullExpressionValue(str, str2);
                    }
                }
            }
        }
        if (str != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Context topActivity = appManager.getTopActivity();
            Intrinsics.checkNotNull(topActivity);
            i = new JumpDialog(topActivity);
            i.setTtitle("温馨提示");
            i.setContent(str);
            i.show();
            i.setStatus(1);
            return;
        }
        WithDrawMoneyDialog withDrawMoneyDialog = this.moneyDialog;
        if (withDrawMoneyDialog != null) {
            withDrawMoneyDialog.show();
        }
        int i3 = i / 100;
        if (usdt != null) {
            i2 = usdt.getPerTaxRate();
        }
        i3 *= i2;
        WithDrawMoneyDialog withDrawMoneyDialog2 = this.moneyDialog;
        if (withDrawMoneyDialog2 != null) {
            withDrawMoneyDialog2.setText(i, i3, i - i3);
        }
    }
}
