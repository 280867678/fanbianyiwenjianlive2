package com.seven.movie.dialog.view;

import android.os.Handler;
import android.widget.Toast;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.listener.RewardListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, m104d2 = {"com/seven/movie/dialog/view/RewardView$userReward$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "onSuccess", "data", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class RewardView$userReward$1 implements NetModelCallback<String> {
    final /* synthetic */ int $money;
    final /* synthetic */ RewardView this$0;

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onError(Throwable th) {
        NetModelCallback.CC.$default$onError(this, th);
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onFail(String str, String str2) {
        NetModelCallback.CC.$default$onFail(this, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RewardView$userReward$1(RewardView rewardView, int i) {
        this.this$0 = rewardView;
        this.$money = i;
    }

    public void onSuccess(@Nullable String str) {
        RewardListener rewardListener;
        LoadingDialog loadingDialog;
        EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
        rewardListener = this.this$0.rewardListener;
        if (rewardListener != null) {
            rewardListener.rewardSuccess(this.$money / 100);
        }
        loadingDialog = this.this$0.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.hiddenDialog();
        }
        ToastUtils.showShort("打赏成功");
        this.this$0.dismiss();
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public void onFail(@Nullable String str) {
        RewardListener rewardListener;
        LoadingDialog loadingDialog;
        LoadingDialog loadingDialog2;
        rewardListener = this.this$0.rewardListener;
        if (rewardListener != null) {
            rewardListener.rewardFailed(str != null ? str : "");
        }
        if (Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str != null ? str : "")) {
            loadingDialog2 = this.this$0.loadingNetDialog;
            if (loadingDialog2 != null) {
                loadingDialog2.hiddenDialog();
            }
            this.this$0.dismiss();
            this.this$0.showVipDialog();
            return;
        }
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(ResultCode.REWARD_NO_TALK, str)) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Toast.makeText(appManager.getTopActivity(), "打赏成功", 0).show();
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.dialog.view.RewardView$userReward$1$onFail$1
                @Override // java.lang.Runnable
                public final void run() {
                    RewardListener rewardListener2;
                    LoadingDialog loadingDialog3;
                    rewardListener2 = RewardView$userReward$1.this.this$0.rewardListener;
                    if (rewardListener2 != null) {
                        rewardListener2.rewardSuccess(RewardView$userReward$1.this.$money / 100);
                    }
                    loadingDialog3 = RewardView$userReward$1.this.this$0.loadingNetDialog;
                    if (loadingDialog3 != null) {
                        loadingDialog3.hiddenDialog();
                    }
                    RewardView$userReward$1.this.this$0.dismiss();
                    AppManager appManager2 = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
                    Toast.makeText(appManager2.getTopActivity(), "已禁言,无法发表评论", 0).show();
                }
            }, 1000L);
            return;
        }
        loadingDialog = this.this$0.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.hiddenDialog();
        }
    }
}
