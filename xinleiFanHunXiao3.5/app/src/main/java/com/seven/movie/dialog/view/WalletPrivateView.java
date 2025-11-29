package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0014J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0014H\u0014J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u001c\u001a\u00020\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/dialog/view/WalletPrivateView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentDay", "", "currentMonth", "currentYear", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "onMClickListener", "Landroid/view/View$OnClickListener;", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "payModelService$delegate", "Lkotlin/Lazy;", "dismiss", "", "getImplLayoutId", "getText", "", "init", "initDialog", "initView", "setMOnClickListener", "updateWalletRecordInvalidTime", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class WalletPrivateView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private int currentDay;
    private int currentMonth;
    private int currentYear;
    private LoadingDialog loadingNetDialog;
    private View.OnClickListener onMClickListener;
    private final Lazy payModelService$delegate;

    private final PayModelService getPayModelService() {
        return (PayModelService) this.payModelService$delegate.getValue();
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
    public WalletPrivateView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(WalletPrivateView$payModelService$2.INSTANCE);
        this.payModelService$delegate = lazy;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_wallet_private_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initDialog();
        initView();
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    private final void initView() {
        int screenWidth = (int) ((DeviceUtils.getScreenWidth(getContext()) - DeviceUtils.dpToPixel(getContext(), 48.0f)) / 3);
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.year)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.month)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.day)).width = screenWidth;
        WheelView year = (WheelView) _$_findCachedViewById(C4417R.C4422id.year);
        Intrinsics.checkNotNullExpressionValue(year, "year");
        year.setOffset(2);
        WheelView year2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.year);
        Intrinsics.checkNotNullExpressionValue(year2, "year");
        year2.setOnWheelViewListener(new WheelView.OnWheelViewListener<Integer>() { // from class: com.seven.movie.dialog.view.WalletPrivateView$initView$1
            @Override // com.seven.movie.commonres.widget.WheelView.OnWheelViewListener
            public /* bridge */ /* synthetic */ void onSelected(int i, Integer num) {
                onSelected(i, num.intValue());
            }

            public void onSelected(int i, int i2) {
                int i3;
                int i4;
                int i5;
                WalletPrivateView.this.currentYear = i2;
                i3 = WalletPrivateView.this.currentYear;
                List<Integer> months = TimesUtils.getMonths(i3);
                if (months.size() > 0) {
                    WalletPrivateView walletPrivateView = WalletPrivateView.this;
                    Integer num = months.get(0);
                    Intrinsics.checkNotNullExpressionValue(num, "cMonth[0]");
                    walletPrivateView.currentMonth = num.intValue();
                }
                ((WheelView) WalletPrivateView.this._$_findCachedViewById(C4417R.C4422id.month)).setItems(months);
                ((WheelView) WalletPrivateView.this._$_findCachedViewById(C4417R.C4422id.month)).setSeletion(0);
                i4 = WalletPrivateView.this.currentYear;
                i5 = WalletPrivateView.this.currentMonth;
                List<Integer> days = TimesUtils.getDays(i4, i5);
                ((WheelView) WalletPrivateView.this._$_findCachedViewById(C4417R.C4422id.day)).setItems(days);
                if (days.size() > 0) {
                    WalletPrivateView walletPrivateView2 = WalletPrivateView.this;
                    Integer num2 = days.get(0);
                    Intrinsics.checkNotNullExpressionValue(num2, "cDays[0]");
                    walletPrivateView2.currentDay = num2.intValue();
                }
                ((WheelView) WalletPrivateView.this._$_findCachedViewById(C4417R.C4422id.day)).setSeletion(0);
            }

            @Nullable
            public String setText(@Nullable Integer num) {
                if (num == null) {
                    return "";
                }
                return String.valueOf(num.intValue()) + "年";
            }
        });
        List<Integer> years = TimesUtils.getYears();
        if (years.size() > 0) {
            Integer num = years.get(years.size() - 1);
            Intrinsics.checkNotNullExpressionValue(num, "years[years.size-1]");
            this.currentYear = num.intValue();
        }
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.year)).setItems(years);
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.year)).setSeletion(years.size() - 1);
        WheelView month = (WheelView) _$_findCachedViewById(C4417R.C4422id.month);
        Intrinsics.checkNotNullExpressionValue(month, "month");
        month.setOffset(2);
        WheelView month2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.month);
        Intrinsics.checkNotNullExpressionValue(month2, "month");
        month2.setOnWheelViewListener(new WheelView.OnWheelViewListener<Integer>() { // from class: com.seven.movie.dialog.view.WalletPrivateView$initView$2
            @Override // com.seven.movie.commonres.widget.WheelView.OnWheelViewListener
            public /* bridge */ /* synthetic */ void onSelected(int i, Integer num2) {
                onSelected(i, num2.intValue());
            }

            public void onSelected(int i, int i2) {
                int i3;
                int i4;
                WalletPrivateView.this.currentMonth = i2;
                i3 = WalletPrivateView.this.currentYear;
                i4 = WalletPrivateView.this.currentMonth;
                List<Integer> days = TimesUtils.getDays(i3, i4);
                ((WheelView) WalletPrivateView.this._$_findCachedViewById(C4417R.C4422id.day)).setItems(days);
                if (days.size() > 0) {
                    WalletPrivateView walletPrivateView = WalletPrivateView.this;
                    Integer num2 = days.get(0);
                    Intrinsics.checkNotNullExpressionValue(num2, "cDays[0]");
                    walletPrivateView.currentDay = num2.intValue();
                }
                ((WheelView) WalletPrivateView.this._$_findCachedViewById(C4417R.C4422id.day)).setSeletion(0);
            }

            @Nullable
            public String setText(@Nullable Integer num2) {
                if (num2 == null) {
                    return "";
                }
                return String.valueOf(num2.intValue()) + "月";
            }
        });
        List<Integer> months = TimesUtils.getMonths(this.currentYear);
        if (months.size() > 0) {
            Integer num2 = months.get(months.size() - 1);
            Intrinsics.checkNotNullExpressionValue(num2, "months[months.size-1]");
            this.currentMonth = num2.intValue();
        }
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.month)).setItems(months);
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.month)).setSeletion(months.size() - 1);
        WheelView day = (WheelView) _$_findCachedViewById(C4417R.C4422id.day);
        Intrinsics.checkNotNullExpressionValue(day, "day");
        day.setOffset(2);
        WheelView day2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.day);
        Intrinsics.checkNotNullExpressionValue(day2, "day");
        day2.setOnWheelViewListener(new WheelView.OnWheelViewListener<Integer>() { // from class: com.seven.movie.dialog.view.WalletPrivateView$initView$3
            @Override // com.seven.movie.commonres.widget.WheelView.OnWheelViewListener
            public /* bridge */ /* synthetic */ void onSelected(int i, Integer num3) {
                onSelected(i, num3.intValue());
            }

            public void onSelected(int i, int i2) {
                WalletPrivateView.this.currentDay = i2;
            }

            @Nullable
            public String setText(@Nullable Integer num3) {
                if (num3 == null) {
                    return "";
                }
                return String.valueOf(num3.intValue()) + "日";
            }
        });
        List<Integer> days = TimesUtils.getDays(this.currentYear, this.currentMonth);
        if (days.size() > 0) {
            Integer num3 = days.get(days.size() - 1);
            Intrinsics.checkNotNullExpressionValue(num3, "days[days.size-1]");
            this.currentDay = num3.intValue();
        }
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.day)).setItems(days);
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.day)).setSeletion(days.size() - 1);
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.WalletPrivateView$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletPrivateView.this.updateWalletRecordInvalidTime();
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.WalletPrivateView$initView$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletPrivateView.this.dismiss();
            }
        });
        ((FrameLayout) _$_findCachedViewById(C4417R.C4422id.rl_close)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.WalletPrivateView$initView$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WalletPrivateView.this.dismiss();
            }
        });
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        Transformer.getInstance().unDispose();
    }

    @NotNull
    public final String getText() {
        String valueOf = String.valueOf(this.currentMonth);
        String valueOf2 = String.valueOf(this.currentDay);
        if (this.currentMonth < 10) {
            StringBuilder sb = new StringBuilder();
            sb.append('0');
            sb.append(this.currentMonth);
            valueOf = sb.toString();
        }
        if (this.currentDay < 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('0');
            sb2.append(this.currentDay);
            valueOf2 = sb2.toString();
        }
        return this.currentYear + '-' + valueOf + '-' + valueOf2;
    }

    public final void updateWalletRecordInvalidTime() {
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        getPayModelService().updateWalletRecordInvalidTime(Transformer.getInstance().composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.dialog.view.WalletPrivateView$updateWalletRecordInvalidTime$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable String str) {
                LoadingDialog loadingDialog2;
                View.OnClickListener onClickListener;
                loadingDialog2 = WalletPrivateView.this.loadingNetDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
                onClickListener = WalletPrivateView.this.onMClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(new View(WalletPrivateView.this.getContext()));
                }
                ToastUtils.showShort("设置成功");
                WalletPrivateView.this.dismiss();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                LoadingDialog loadingDialog2;
                loadingDialog2 = WalletPrivateView.this.loadingNetDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
            }
        }, getText());
    }

    public final void setMOnClickListener(@NotNull View.OnClickListener onMClickListener) {
        Intrinsics.checkNotNullParameter(onMClickListener, "onMClickListener");
        this.onMClickListener = onMClickListener;
    }
}
