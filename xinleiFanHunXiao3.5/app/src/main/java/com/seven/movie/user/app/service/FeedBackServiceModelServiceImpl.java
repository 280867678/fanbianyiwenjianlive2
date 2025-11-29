package com.seven.movie.user.app.service;

import android.app.Activity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.redpoint.Badge;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.player.mvp.p099ui.widget.log.RecordPlayerLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "意见反馈", path = RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016JH\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006 "}, m104d2 = {"Lcom/seven/movie/user/app/service/FeedBackServiceModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "()V", "mUserModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getMUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "mUserModelService$delegate", "Lkotlin/Lazy;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "isNoReadMessage", "", "isFirstIn", "isShowFeedBackDialog", "showFeedBackDialog", "", "validateWorkOrder", "type", "", "title", "", "isOtherInto", "videoId", "filmName", "orderId", "rechargeId", "clientFailReason", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackServiceModelServiceImpl extends HBizService implements FeedBackServiceBizService {
    @NotNull
    private final Lazy mUserModelService$delegate;
    @NotNull
    private final Lazy popupWindowService$delegate;

    @NotNull
    public final UserModelService getMUserModelService() {
        return (UserModelService) this.mUserModelService$delegate.getValue();
    }

    @NotNull
    public final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

    public FeedBackServiceModelServiceImpl() {
        Lazy lazy;
        Lazy lazy2;
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackServiceModelServiceImpl$popupWindowService$2.INSTANCE);
        this.popupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(FeedBackServiceModelServiceImpl$mUserModelService$2.INSTANCE);
        this.mUserModelService$delegate = lazy2;
    }

    public final boolean isNoReadMessage(boolean z) {
        Badge countByGroup = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8);
        Intrinsics.checkNotNullExpressionValue(countByGroup, "Singleton.getSingleton(B…ge.GROUP_ID_NEW_FEEDBACK)");
        return countByGroup.getCount() > 0 && z;
    }

    @Override // com.seven.movie.commonservice.user.service.FeedBackServiceBizService
    public void showFeedBackDialog() {
        PopupWindowService popupWindowService = getPopupWindowService();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        popupWindowService.centerPopupOneConfirm(appManager.getTopActivity(), "您尚有未读的回覆，\n请先前往\"历史工单\"查看", "查看", FeedBackServiceModelServiceImpl$showFeedBackDialog$1.INSTANCE, false, false);
    }

    @Override // com.seven.movie.commonservice.user.service.FeedBackServiceBizService
    public boolean isShowFeedBackDialog(boolean z) {
        if (!isNoReadMessage(z)) {
            return false;
        }
        showFeedBackDialog();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.seven.movie.commonres.widget.dialog.LoadingDialog] */
    @Override // com.seven.movie.commonservice.user.service.FeedBackServiceBizService
    public void validateWorkOrder(final int i, @NotNull final String title, final boolean z, final int i2, @NotNull final String filmName, @NotNull final String orderId, final int i3, @NotNull String clientFailReason) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(filmName, "filmName");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(clientFailReason, "clientFailReason");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        objectRef.element = new LoadingDialog(topActivity);
        ((LoadingDialog) objectRef.element).showDialog();
        getMUserModelService().validateWorkOrder(Transformer.getInstance().composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.app.service.FeedBackServiceModelServiceImpl$validateWorkOrder$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable String str) {
                StartActivityUtils.startFeedBackDetail(i, title, z, i2, filmName, orderId, i3, RecordPlayerLog.INSTANCE.fetchPlayerLog());
                ((LoadingDialog) objectRef.element).dismiss();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                if (str == null) {
                    str = "";
                }
                ToastUtils.showShort(str);
                LoadingDialog loadingDialog = (LoadingDialog) objectRef.element;
                if (loadingDialog != null) {
                    loadingDialog.dismiss();
                }
            }
        }, i);
    }
}
