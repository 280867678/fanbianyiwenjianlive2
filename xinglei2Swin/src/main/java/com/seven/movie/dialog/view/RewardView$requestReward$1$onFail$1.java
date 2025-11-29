package com.seven.movie.dialog.view;

import android.widget.Toast;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.community.listener.RewardListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class RewardView$requestReward$1$onFail$1 implements Runnable {
    final /* synthetic */ RewardView$requestReward$1 this$0;

    RewardView$requestReward$1$onFail$1(RewardView$requestReward$1 rewardView$requestReward$1) {
        this.this$0 = rewardView$requestReward$1;
    }

    public final void run() {
        RewardListener access$getRewardListener$p = RewardView.access$getRewardListener$p(this.this$0.this$0);
        if (access$getRewardListener$p != null) {
            access$getRewardListener$p.rewardSuccess(this.this$0.$money.element / 100);
        }
        LoadingDialog access$getLoadingNetDialog$p = RewardView.access$getLoadingNetDialog$p(this.this$0.this$0);
        if (access$getLoadingNetDialog$p != null) {
            access$getLoadingNetDialog$p.hiddenDialog();
        }
        this.this$0.this$0.dismiss();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Toast.makeText(appManager.getTopActivity(), "已禁言,无法发表评论", 0).show();
    }
}
