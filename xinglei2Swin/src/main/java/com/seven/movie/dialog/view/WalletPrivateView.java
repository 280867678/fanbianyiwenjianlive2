package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0014J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0014H\u0014J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u001c\u001a\u00020\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/seven/movie/dialog/view/WalletPrivateView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentDay", "", "currentMonth", "currentYear", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "onMClickListener", "Landroid/view/View$OnClickListener;", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "payModelService$delegate", "Lkotlin/Lazy;", "dismiss", "", "getImplLayoutId", "getText", "", "init", "initDialog", "initView", "setMOnClickListener", "updateWalletRecordInvalidTime", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WalletPrivateView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private int currentDay;
    private int currentMonth;
    private int currentYear;
    private LoadingDialog loadingNetDialog;
    private OnClickListener onMClickListener;
    private final Lazy payModelService$delegate = LazyKt.lazy(WalletPrivateView$payModelService$2.INSTANCE);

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public WalletPrivateView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    protected int getImplLayoutId() {
        return R.layout.m_wallet_private_view;
    }

    protected void init() {
        super.init();
        initDialog();
        initView();
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    private final void initView() {
        int screenWidth = (int) ((DeviceUtils.getScreenWidth(getContext()) - DeviceUtils.dpToPixel(getContext(), 48.0f)) / ((float) 3));
        ((WheelView) _$_findCachedViewById(R.id.year)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(R.id.month)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(R.id.day)).width = screenWidth;
        WheelView wheelView = (WheelView) _$_findCachedViewById(R.id.year);
        String str = "year";
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.year);
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOnWheelViewListener(new WalletPrivateView$initView$1(this));
        List years = TimesUtils.getYears();
        if (years.size() > 0) {
            Object obj = years.get(years.size() - 1);
            Intrinsics.checkNotNullExpressionValue(obj, "years[years.size-1]");
            this.currentYear = ((Number) obj).intValue();
        }
        ((WheelView) _$_findCachedViewById(R.id.year)).setItems(years);
        ((WheelView) _$_findCachedViewById(R.id.year)).setSeletion(years.size() - 1);
        wheelView = (WheelView) _$_findCachedViewById(R.id.month);
        str = "month";
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.month);
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOnWheelViewListener(new WalletPrivateView$initView$2(this));
        years = TimesUtils.getMonths(this.currentYear);
        if (years.size() > 0) {
            obj = years.get(years.size() - 1);
            Intrinsics.checkNotNullExpressionValue(obj, "months[months.size-1]");
            this.currentMonth = ((Number) obj).intValue();
        }
        ((WheelView) _$_findCachedViewById(R.id.month)).setItems(years);
        ((WheelView) _$_findCachedViewById(R.id.month)).setSeletion(years.size() - 1);
        wheelView = (WheelView) _$_findCachedViewById(R.id.day);
        str = "day";
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.day);
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOnWheelViewListener(new WalletPrivateView$initView$3(this));
        years = TimesUtils.getDays(this.currentYear, this.currentMonth);
        if (years.size() > 0) {
            obj = years.get(years.size() - 1);
            Intrinsics.checkNotNullExpressionValue(obj, "days[days.size-1]");
            this.currentDay = ((Number) obj).intValue();
        }
        ((WheelView) _$_findCachedViewById(R.id.day)).setItems(years);
        ((WheelView) _$_findCachedViewById(R.id.day)).setSeletion(years.size() - 1);
        ((RoundTextView) _$_findCachedViewById(R.id.tv_confirm)).setOnClickListener(new WalletPrivateView$initView$4(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_cancel)).setOnClickListener(new WalletPrivateView$initView$5(this));
        ((FrameLayout) _$_findCachedViewById(R.id.rl_close)).setOnClickListener(new WalletPrivateView$initView$6(this));
    }

    public void dismiss() {
        super.dismiss();
        Transformer.getInstance().unDispose();
    }

    @NotNull
    public final String getText() {
        String valueOf = String.valueOf(this.currentMonth);
        String valueOf2 = String.valueOf(this.currentDay);
        if (this.currentMonth < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append('0');
            stringBuilder.append(this.currentMonth);
            valueOf = stringBuilder.toString();
        }
        if (this.currentDay < 10) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append('0');
            stringBuilder2.append(this.currentDay);
            valueOf2 = stringBuilder2.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.currentYear);
        stringBuilder3.append('-');
        stringBuilder3.append(valueOf);
        stringBuilder3.append('-');
        stringBuilder3.append(valueOf2);
        return stringBuilder3.toString();
    }

    public final void updateWalletRecordInvalidTime() {
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        getPayModelService().updateWalletRecordInvalidTime(Transformer.getInstance().composeNoLoading(), new WalletPrivateView$updateWalletRecordInvalidTime$1(this), getText());
    }

    public final void setMOnClickListener(@NotNull OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onMClickListener");
        this.onMClickListener = onClickListener;
    }
}
