package com.seven.movie.dialog.view;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/RewardAppendMoneyView$requestReward$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Integer;)V", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RewardAppendMoneyView$requestReward$1 implements NetModelCallback<Integer> {
    final /* synthetic */ IntRef $money;
    final /* synthetic */ RewardAppendMoneyView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    RewardAppendMoneyView$requestReward$1(RewardAppendMoneyView rewardAppendMoneyView, IntRef intRef) {
        this.this$0 = rewardAppendMoneyView;
        this.$money = intRef;
    }

    public void onSuccess(@Nullable Integer num) {
        num = this.this$0.rewardListener;
        if (num != null) {
            num.rewardSuccess(this.$money.element);
        }
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_BALANCE);
        num = this.this$0.loadingNetDialog;
        if (num != null) {
            num.hiddenDialog();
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
        LoadingDialog access$getLoadingNetDialog$p = this.this$0.loadingNetDialog;
        if (access$getLoadingNetDialog$p != null) {
            access$getLoadingNetDialog$p.hiddenDialog();
        }
        if (str == null) {
            str = str2;
        }
        if (Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str) != null) {
            this.this$0.dismiss();
            this.this$0.showVipDialog();
        }
    }
}
