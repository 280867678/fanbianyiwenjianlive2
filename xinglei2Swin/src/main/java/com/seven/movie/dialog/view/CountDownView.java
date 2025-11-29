package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0005H\u0014J\b\u0010!\u001a\u00020\u001fH\u0014J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010\u0013\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002R\u000e\u0010\b\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/seven/movie/dialog/view/CountDownView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "cancelDepositOrderSeconds", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "MAX", "getCancelDepositOrderSeconds", "()I", "setCancelDepositOrderSeconds", "(I)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "oneMinuteTimerHandler", "Lcom/common/use/util/TimerHandler;", "getOneMinuteTimerHandler", "()Lcom/common/use/util/TimerHandler;", "oneMinuteTimerHandler$delegate", "onmClickListener", "Landroid/view/View$OnClickListener;", "getOnmClickListener", "()Landroid/view/View$OnClickListener;", "setOnmClickListener", "(Landroid/view/View$OnClickListener;)V", "dismiss", "", "getImplLayoutId", "init", "initLoading", "showCancelDialog", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CountDownView extends CenterPopupView {
    private final int MAX;
    private HashMap _$_findViewCache;
    private int cancelDepositOrderSeconds;
    private final Lazy mPopupWindowService$delegate;
    private final Lazy oneMinuteTimerHandler$delegate;
    @Nullable
    private OnClickListener onmClickListener;

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    private final TimerHandler getOneMinuteTimerHandler() {
        return (TimerHandler) this.oneMinuteTimerHandler$delegate.getValue();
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

    public CountDownView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.cancelDepositOrderSeconds = 3;
        this.MAX = 100000;
        this.oneMinuteTimerHandler$delegate = LazyKt.lazy(new CountDownView$oneMinuteTimerHandler$2(this));
        this.mPopupWindowService$delegate = LazyKt.lazy(CountDownView$mPopupWindowService$2.INSTANCE);
    }

    public final int getCancelDepositOrderSeconds() {
        return this.cancelDepositOrderSeconds;
    }

    public final void setCancelDepositOrderSeconds(int i) {
        this.cancelDepositOrderSeconds = i;
    }

    public CountDownView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.cancelDepositOrderSeconds = i;
    }

    @Nullable
    public final OnClickListener getOnmClickListener() {
        return this.onmClickListener;
    }

    public final void setOnmClickListener(@Nullable OnClickListener onClickListener) {
        this.onmClickListener = onClickListener;
    }

    protected int getImplLayoutId() {
        return R.layout.m_count_down;
    }

    protected void init() {
        super.init();
        initLoading();
        oneMinuteTimerHandler();
        ((ImageView) _$_findCachedViewById(R.id.iv_cancel)).setOnClickListener(new CountDownView$init$1(this));
    }

    private final void showCancelDialog() {
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        mPopupWindowService.cancelUploadView(appManager.getTopActivity(), "确定取消充值请求？", new CountDownView$showCancelDialog$1(this), null);
    }

    private final void oneMinuteTimerHandler() {
        getOneMinuteTimerHandler().setExecTimerListener(new CountDownView$oneMinuteTimerHandler$3(this, new int[]{0}));
        getOneMinuteTimerHandler().startTime();
    }

    private final void initLoading() {
        ((LoadingView) _$_findCachedViewById(R.id.lv_loading)).startLoading();
    }

    public void dismiss() {
        super.dismiss();
        ((LoadingView) _$_findCachedViewById(R.id.lv_loading)).releaseLoading();
        getOneMinuteTimerHandler().cancelTime();
    }
}
