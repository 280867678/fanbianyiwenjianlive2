package com.seven.movie.dialog.view;

import android.app.Activity;
import android.view.View;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.google.gson.internal.LinkedTreeMap;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¨\u0006\n"}, m104d2 = {"com/seven/movie/dialog/view/RecyclingView$requestTransfer$2", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/google/gson/internal/LinkedTreeMap;", "", "", "onFail", "", "code", "onSuccess", "data", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class RecyclingView$requestTransfer$2 implements NetModelCallback<LinkedTreeMap<String, Double>> {
    final /* synthetic */ int $platformId;
    final /* synthetic */ RecyclingView this$0;

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onError(Throwable th) {
        NetModelCallback.CC.$default$onError(this, th);
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onFail(String str, String str2) {
        NetModelCallback.CC.$default$onFail(this, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclingView$requestTransfer$2(RecyclingView recyclingView, int i) {
        this.this$0 = recyclingView;
        this.$platformId = i;
    }

    public void onSuccess(@NotNull LinkedTreeMap<String, Double> data) {
        int i;
        int i2;
        LoadingDialog loadingDialog;
        Intrinsics.checkNotNullParameter(data, "data");
        i = this.this$0.type;
        i2 = this.this$0.balanceInto;
        if (i == i2) {
            EventBus.getDefault().post(data, EventBusHub.QUOTA_CONVERSION_INTO);
        } else {
            EventBus.getDefault().post(data, EventBusHub.QUOTA_CONVERSION_OUT);
        }
        loadingDialog = this.this$0.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.hiddenDialog();
        }
        this.this$0.dismiss();
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public void onFail(@NotNull String code) {
        LoadingDialog loadingDialog;
        boolean contains$default;
        int i;
        int i2;
        int indexOf$default;
        Intrinsics.checkNotNullParameter(code, "code");
        loadingDialog = this.this$0.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.hiddenDialog();
        }
        ToastUtils.showShort(code);
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) code, (CharSequence) ResultCode.FREQUENT_REQUEST, false, 2, (Object) null);
        if (!contains$default) {
            LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
            linkedTreeMap.put(String.valueOf(this.$platformId), Double.valueOf(-2.0d));
            i = this.this$0.type;
            i2 = this.this$0.balanceInto;
            if (i == i2) {
                EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_INTO);
            } else {
                EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_OUT);
            }
            indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) code, ResultCode.RECYCLING_ERROR, 0, false, 6, (Object) null);
            if (indexOf$default >= 0) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                Intrinsics.checkNotNull(topActivity);
                final JumpDialog jumpDialog = new JumpDialog(topActivity);
                jumpDialog.setContent("首次转换请在直播间内点击游戏中心-" + StringUtils.emptyString(RecyclingView.access$getMQuotaConversionWalletp$p(this.this$0).getPlatformName()) + "进行充值");
                jumpDialog.show();
                jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RecyclingView$requestTransfer$2$onFail$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        jumpDialog.dismiss();
                        RecyclingView$requestTransfer$2.this.this$0.dismiss();
                        EventBus.getDefault().post("", EventBusHub.GAME.CLOSE_QUOTA);
                        EventBus.getDefault().post(9, EventBusHub.MAIN.PAGE_TO_INDEX_ID);
                    }
                });
            }
        }
    }
}
