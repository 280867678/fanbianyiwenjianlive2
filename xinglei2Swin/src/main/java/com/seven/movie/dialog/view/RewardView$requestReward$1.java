package com.seven.movie.dialog.view;

import android.os.Handler;
import android.widget.Toast;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.listener.RewardListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/dialog/view/RewardView$requestReward$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "onSuccess", "data", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RewardView$requestReward$1 implements NetModelCallback<String> {
    final /* synthetic */ IntRef $money;
    final /* synthetic */ RewardView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    RewardView$requestReward$1(RewardView rewardView, IntRef intRef) {
        this.this$0 = rewardView;
        this.$money = intRef;
    }

    public void onSuccess(@Nullable String str) {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_BALANCE);
        str = this.this$0.rewardListener;
        if (str != null) {
            str.rewardSuccess(this.$money.element / 100);
        }
        str = this.this$0.loadingNetDialog;
        if (str != null) {
            str.hiddenDialog();
        }
        ToastUtils.showShort("打赏成功");
        this.this$0.dismiss();
    }

    public void onFail(@Nullable String str) {
        RewardListener access$getRewardListener$p = this.this$0.rewardListener;
        String str2 = "";
        if (access$getRewardListener$p != null) {
            access$getRewardListener$p.rewardFailed(str != null ? str : str2);
        }
        if (Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str != null ? str : str2)) {
            str = this.this$0.loadingNetDialog;
            if (str != null) {
                str.hiddenDialog();
            }
            this.this$0.dismiss();
            this.this$0.showVipDialog();
            return;
        }
        if (str == null) {
            str = str2;
        }
        if (Intrinsics.areEqual(ResultCode.REWARD_NO_TALK, str) != null) {
            str = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(str, "AppManager.getAppManager()");
            Toast.makeText(str.getTopActivity(), "打赏成功", 0).show();
            new Handler().postDelayed(new RewardView$requestReward$1$onFail$1(this), 1000);
            return;
        }
        str = this.this$0.loadingNetDialog;
        if (str != null) {
            str.hiddenDialog();
        }
    }
}
