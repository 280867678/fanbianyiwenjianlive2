package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0005H\u0014J\b\u0010!\u001a\u00020\u001fH\u0014J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010\u0013\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006$"}, m104d2 = {"Lcom/seven/movie/dialog/view/CountDownView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "cancelDepositOrderSeconds", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "MAX", "getCancelDepositOrderSeconds", "()I", "setCancelDepositOrderSeconds", "(I)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "oneMinuteTimerHandler", "Lcom/common/use/util/TimerHandler;", "getOneMinuteTimerHandler", "()Lcom/common/use/util/TimerHandler;", "oneMinuteTimerHandler$delegate", "onmClickListener", "Landroid/view/View$OnClickListener;", "getOnmClickListener", "()Landroid/view/View$OnClickListener;", "setOnmClickListener", "(Landroid/view/View$OnClickListener;)V", "dismiss", "", "getImplLayoutId", "init", "initLoading", "showCancelDialog", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CountDownView extends CenterPopupView {
    private final int MAX;
    private HashMap _$_findViewCache;
    private int cancelDepositOrderSeconds;
    private final Lazy mPopupWindowService$delegate;
    private final Lazy oneMinuteTimerHandler$delegate;
    @Nullable
    private View.OnClickListener onmClickListener;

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelDepositOrderSeconds = 3;
        this.MAX = 100000;
        lazy = LazyKt__LazyJVMKt.lazy(new CountDownView$oneMinuteTimerHandler$2(this));
        this.oneMinuteTimerHandler$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(CountDownView$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy2;
    }

    public final int getCancelDepositOrderSeconds() {
        return this.cancelDepositOrderSeconds;
    }

    public final void setCancelDepositOrderSeconds(int i) {
        this.cancelDepositOrderSeconds = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelDepositOrderSeconds = i;
    }

    @Nullable
    public final View.OnClickListener getOnmClickListener() {
        return this.onmClickListener;
    }

    public final void setOnmClickListener(@Nullable View.OnClickListener onClickListener) {
        this.onmClickListener = onClickListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_count_down;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initLoading();
        oneMinuteTimerHandler();
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.iv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.CountDownView$init$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CountDownView.this.showCancelDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCancelDialog() {
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        mPopupWindowService.cancelUploadView(appManager.getTopActivity(), "确定取消充值请求？", new OnConfirm() { // from class: com.seven.movie.dialog.view.CountDownView$showCancelDialog$1
            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
            public final void onConfirm() {
                View.OnClickListener onmClickListener = CountDownView.this.getOnmClickListener();
                if (onmClickListener != null) {
                    onmClickListener.onClick((ImageView) CountDownView.this._$_findCachedViewById(C4417R.C4422id.iv_cancel));
                }
                CountDownView.this.dismiss();
            }
        }, null);
    }

    private final void oneMinuteTimerHandler() {
        final int[] iArr = {0};
        getOneMinuteTimerHandler().setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.dialog.view.CountDownView$oneMinuteTimerHandler$3
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                int i2;
                if (i == CountDownView.this.getCancelDepositOrderSeconds() + 1) {
                    ImageView iv_cancel = (ImageView) CountDownView.this._$_findCachedViewById(C4417R.C4422id.iv_cancel);
                    Intrinsics.checkNotNullExpressionValue(iv_cancel, "iv_cancel");
                    iv_cancel.setVisibility(CountDownView.this.getVisibility());
                }
                i2 = CountDownView.this.MAX;
                int i3 = ((i2 - i) % 10) + 1;
                if (i3 == 10) {
                    int[] iArr2 = iArr;
                    iArr2[0] = iArr2[0] + 1;
                }
                TextView tv_info = (TextView) CountDownView.this._$_findCachedViewById(C4417R.C4422id.tv_info);
                Intrinsics.checkNotNullExpressionValue(tv_info, "tv_info");
                tv_info.setText("通道" + iArr[0] + "请求中，请稍后…\n倒计时：" + i3 + "s)");
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                CountDownView.this.dismiss();
            }
        });
        getOneMinuteTimerHandler().startTime();
    }

    private final void initLoading() {
        ((LoadingView) _$_findCachedViewById(C4417R.C4422id.lv_loading)).startLoading();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        ((LoadingView) _$_findCachedViewById(C4417R.C4422id.lv_loading)).releaseLoading();
        getOneMinuteTimerHandler().cancelTime();
    }
}
