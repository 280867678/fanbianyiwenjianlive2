package com.seven.movie.user.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.user.mvp.contract.ScanLoginContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, m104d2 = {"com/seven/movie/user/mvp/presenter/ScanLoginPresenter$login$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "onErrorHandlerMsg", "", "msg", "", "onSuccessHandler", "e", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class ScanLoginPresenter$login$1 extends ResultHandleSubscriber<Object> {
    final /* synthetic */ int $action;
    final /* synthetic */ ScanLoginPresenter this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScanLoginPresenter$login$1(ScanLoginPresenter scanLoginPresenter, int i) {
        this.this$0 = scanLoginPresenter;
        this.$action = i;
    }

    @Override // com.seven.movie.common.net.ResultHandleSubscriber
    public void onSuccessHandler(@Nullable Object obj) {
        ScanLoginContract.View access$getMRootView$p = ScanLoginPresenter.access$getMRootView$p(this.this$0);
        boolean z = true;
        if (this.$action != 1) {
            z = false;
        }
        access$getMRootView$p.loginSuccess(z);
    }

    @Override // com.seven.movie.common.net.ResultHandleSubscriber
    public void onErrorHandlerMsg(@NotNull String msg) {
        PopupWindowService popupWindowService;
        Intrinsics.checkNotNullParameter(msg, "msg");
        popupWindowService = this.this$0.mPopupWindowService;
        if (popupWindowService != null) {
            ScanLoginContract.View mRootView = ScanLoginPresenter.access$getMRootView$p(this.this$0);
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            popupWindowService.centerPopupOneConfirm(mRootView.getHActivity(), msg, "确定", new OnConfirm() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$login$1$onErrorHandlerMsg$1
                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                public final void onConfirm() {
                    ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter$login$1.this.this$0).clearAndRest();
                }
            }, false, false);
        }
    }
}
