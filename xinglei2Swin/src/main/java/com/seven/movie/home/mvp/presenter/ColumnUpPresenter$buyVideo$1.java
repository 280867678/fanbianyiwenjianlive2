package com.seven.movie.home.mvp.presenter;

import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$buyVideo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$buyVideo$1 implements NetModelCallback<Object> {
    final /* synthetic */ UpFilePoster $model;
    final /* synthetic */ ColumnUpPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ColumnUpPresenter$buyVideo$1(ColumnUpPresenter columnUpPresenter, UpFilePoster upFilePoster) {
        this.this$0 = columnUpPresenter;
        this.$model = upFilePoster;
    }

    public void onSuccess(@Nullable Object obj) {
        PopupWindowService access$getPopupWindowService$p = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
        if (access$getPopupWindowService$p != null) {
            access$getPopupWindowService$p.hiddenPaymentDialog(this.this$0.getPayLongDialog());
        }
        if (obj != null) {
            ToastUtils.showShort("购买成功");
            obj = ColumnUpPresenter.access$getMVideoView$p(this.this$0);
            if (obj != null) {
                this.$model.setHasBuy(true);
                obj.changeBuyStatus();
                VideoPlayerView access$getMVideoView$p = ColumnUpPresenter.access$getMVideoView$p(this.this$0);
                if (access$getMVideoView$p != null) {
                    UpPlayerVideoView videoView = access$getMVideoView$p.getVideoView();
                    if (videoView != null && videoView.isFree()) {
                        obj.changeUrl();
                    }
                }
                ColumnUpPresenter.access$getVideoDetail(this.this$0, this.$model, false, true);
            }
            return;
        }
        ToastUtils.showShort("购买失败");
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        CharSequence emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(code)");
        int i = 0;
        if (!StringsKt.contains$default(emptyString, ResultCode.REWARD_NO_BALANCE, false, 2, null)) {
            ColumnUpPresenter.access$getMRootView$p(this.this$0).showMessage(str);
        } else if (VideoBuyTipsManager.INSTANCE.getVideoBuyTips() != null) {
            VideoBuyTipsManager.INSTANCE.setVideoBuyTips(false);
            str = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
            if (str != null) {
                i = str.isPaymentViewShow(this.this$0.getPayLongDialog());
            }
            ColumnUpPresenter.access$pay2Play(this.this$0, this.$model, i ^ 1);
        } else {
            str = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
            if (str != null) {
                str.hiddenPaymentDialog(this.this$0.getPayLongDialog());
            }
            PopupWindowService access$getPopupWindowService$p = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
            if (access$getPopupWindowService$p != null) {
                str = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(str, "AppManager.getAppManager()");
                access$getPopupWindowService$p.centerPopupChoose(str.getTopActivity(), "你的钱包余额不足，请充值", "马上充值", new ColumnUpPresenter$buyVideo$1$onFail$2(this), "取消", null);
            }
        }
    }
}
