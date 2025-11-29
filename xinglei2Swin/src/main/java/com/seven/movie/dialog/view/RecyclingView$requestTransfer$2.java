package com.seven.movie.dialog.view;

import android.content.Context;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.google.gson.internal.LinkedTreeMap;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/RecyclingView$requestTransfer$2", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/google/gson/internal/LinkedTreeMap;", "", "", "onFail", "", "code", "onSuccess", "data", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RecyclingView$requestTransfer$2 implements NetModelCallback<LinkedTreeMap<String, Double>> {
    final /* synthetic */ int $platformId;
    final /* synthetic */ RecyclingView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    RecyclingView$requestTransfer$2(RecyclingView recyclingView, int i) {
        this.this$0 = recyclingView;
        this.$platformId = i;
    }

    public void onSuccess(@NotNull LinkedTreeMap<String, Double> linkedTreeMap) {
        Intrinsics.checkNotNullParameter(linkedTreeMap, "data");
        if (this.this$0.type == this.this$0.balanceInto) {
            EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_INTO);
        } else {
            EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_OUT);
        }
        linkedTreeMap = this.this$0.loadingNetDialog;
        if (linkedTreeMap != null) {
            linkedTreeMap.hiddenDialog();
        }
        this.this$0.dismiss();
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        LoadingDialog access$getLoadingNetDialog$p = this.this$0.loadingNetDialog;
        if (access$getLoadingNetDialog$p != null) {
            access$getLoadingNetDialog$p.hiddenDialog();
        }
        ToastUtils.showShort(str);
        if (!StringsKt.contains$default(str, ResultCode.FREQUENT_REQUEST, false, 2, null)) {
            Map linkedTreeMap = new LinkedTreeMap();
            linkedTreeMap.put(String.valueOf(this.$platformId), Double.valueOf(-2.0d));
            if (this.this$0.type == this.this$0.balanceInto) {
                EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_INTO);
            } else {
                EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_OUT);
            }
            if (StringsKt.indexOf$default(str, ResultCode.RECYCLING_ERROR, 0, false, 6, null) >= null) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Context topActivity = appManager.getTopActivity();
                Intrinsics.checkNotNull(topActivity);
                str = new JumpDialog(topActivity);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("首次转换请在直播间内点击游戏中心-");
                stringBuilder.append(StringUtils.emptyString(RecyclingView.access$getMQuotaConversionWalletp$p(this.this$0).getPlatformName()));
                stringBuilder.append("进行充值");
                str.setContent(stringBuilder.toString());
                str.show();
                str.onConfirmClickListener(new RecyclingView$requestTransfer$2$onFail$1(this, str));
            }
        }
    }
}
