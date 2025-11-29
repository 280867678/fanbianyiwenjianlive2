package com.seven.movie.home.mvp.presenter;

import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.home.mvp.p080ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, m104d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$buyVideo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ColumnUpPresenter$buyVideo$1 implements NetModelCallback<Object> {
    final /* synthetic */ UpFilePoster $model;
    final /* synthetic */ ColumnUpPresenter this$0;

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onError(Throwable th) {
        NetModelCallback.CC.$default$onError(this, th);
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onFail(String str, String str2) {
        NetModelCallback.CC.$default$onFail(this, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnUpPresenter$buyVideo$1(ColumnUpPresenter columnUpPresenter, UpFilePoster upFilePoster) {
        this.this$0 = columnUpPresenter;
        this.$model = upFilePoster;
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public void onSuccess(@Nullable Object obj) {
        PopupWindowService popupWindowService;
        VideoPlayerView videoPlayerView;
        VideoPlayerView videoPlayerView2;
        UpPlayerVideoView videoView;
        popupWindowService = this.this$0.popupWindowService;
        if (popupWindowService != null) {
            popupWindowService.hiddenPaymentDialog(this.this$0.getPayLongDialog());
        }
        if (obj != null) {
            ToastUtils.showShort("购买成功");
            videoPlayerView = this.this$0.mVideoView;
            if (videoPlayerView != null) {
                this.$model.setHasBuy(true);
                videoPlayerView.changeBuyStatus();
                videoPlayerView2 = this.this$0.mVideoView;
                if (!(videoPlayerView2 == null || (videoView = videoPlayerView2.getVideoView()) == null || !videoView.isFree())) {
                    videoPlayerView.changeUrl();
                }
                this.this$0.getVideoDetail(this.$model, false, true);
                return;
            }
            return;
        }
        ToastUtils.showShort("购买失败");
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public void onFail(@NotNull String code) {
        boolean contains$default;
        PopupWindowService popupWindowService;
        PopupWindowService popupWindowService2;
        PopupWindowService popupWindowService3;
        Intrinsics.checkNotNullParameter(code, "code");
        String emptyString = StringUtils.emptyString(code);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(code)");
        boolean z = false;
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) emptyString, (CharSequence) ResultCode.REWARD_NO_BALANCE, false, 2, (Object) null);
        if (!contains$default) {
            ColumnUpPresenter.access$getMRootView$p(this.this$0).showMessage(code);
        } else if (VideoBuyTipsManager.INSTANCE.getVideoBuyTips()) {
            VideoBuyTipsManager.INSTANCE.setVideoBuyTips(false);
            popupWindowService3 = this.this$0.popupWindowService;
            if (popupWindowService3 != null) {
                z = popupWindowService3.isPaymentViewShow(this.this$0.getPayLongDialog());
            }
            this.this$0.pay2Play(this.$model, !z);
        } else {
            popupWindowService = this.this$0.popupWindowService;
            if (popupWindowService != null) {
                popupWindowService.hiddenPaymentDialog(this.this$0.getPayLongDialog());
            }
            popupWindowService2 = this.this$0.popupWindowService;
            if (popupWindowService2 != null) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                popupWindowService2.centerPopupChoose(appManager.getTopActivity(), "你的钱包余额不足，请充值", "马上充值", new OnConfirm() { // from class: com.seven.movie.home.mvp.presenter.ColumnUpPresenter$buyVideo$1$onFail$2
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public final void onConfirm() {
                        VideoPlayerView videoPlayerView;
                        UpPlayerVideoView videoView;
                        VideoPlayerView videoPlayerView2;
                        UpPlayerVideoView videoView2;
                        videoPlayerView = ColumnUpPresenter$buyVideo$1.this.this$0.mVideoView;
                        if (videoPlayerView == null || (videoView = videoPlayerView.getVideoView()) == null || !videoView.isIfCurrentIsFullscreen()) {
                            StartActivityUtils.promotionWalletBuy();
                            return;
                        }
                        videoPlayerView2 = ColumnUpPresenter$buyVideo$1.this.this$0.mVideoView;
                        if (videoPlayerView2 != null && (videoView2 = videoPlayerView2.getVideoView()) != null) {
                            videoView2.goBackPortraitVip();
                        }
                    }
                }, "取消", null);
            }
        }
    }
}
