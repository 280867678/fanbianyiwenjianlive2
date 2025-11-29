package com.seven.movie.ad.app.service;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.service.NoticeMessageBizService;
import com.seven.movie.commonservice.ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.bean.NoticeInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001eH\u0002J\u0018\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u000bH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/seven/movie/ad/app/service/NoticeMessageBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/ad/service/NoticeMessageBizService;", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "isShowNoticeMessaging", "", "()Z", "setShowNoticeMessaging", "(Z)V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "setMHandler", "(Landroid/os/Handler;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "mRunnable", "Ljava/lang/Runnable;", "destoryNoticeMessage", "", "handlerNoticeMsg", "isOrderNotice", "noticeInfo", "Lcom/seven/movie/commonservice/im/bean/NoticeInfo;", "noticeOnclick", "popNoticeMessage", "popNoticeMsg", "showNotice", "context", "showNoticeMessaging", "show", "module_ad_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(name = "通知消息", path = "/ad/service/NoticeMessageBizService")
public final class NoticeMessageBizServiceImpl extends HBizService implements NoticeMessageBizService {
    @Nullable
    private Activity activity;
    private boolean isShowNoticeMessaging;
    @NotNull
    private Handler mHandler = new Handler();
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(NoticeMessageBizServiceImpl$mPopupWindowService$2.INSTANCE);
    private Runnable mRunnable = new NoticeMessageBizServiceImpl$mRunnable$1(this);

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    @NotNull
    public final Handler getMHandler() {
        return this.mHandler;
    }

    public final void setMHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.mHandler = handler;
    }

    public final boolean isShowNoticeMessaging() {
        return this.isShowNoticeMessaging;
    }

    public final void setShowNoticeMessaging(boolean z) {
        this.isShowNoticeMessaging = z;
    }

    @Nullable
    public final Activity getActivity() {
        return this.activity;
    }

    public final void setActivity(@Nullable Activity activity) {
        this.activity = activity;
    }

    public void popNoticeMessage() {
        if (!this.isShowNoticeMessaging) {
            this.isShowNoticeMessaging = true;
            popNoticeMsg();
        }
    }

    public void destoryNoticeMessage() {
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    public void showNoticeMessaging(boolean z) {
        this.isShowNoticeMessaging = z;
    }

    private final void popNoticeMsg() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        this.activity = appManager.getTopActivity();
        List noticeInfo = NoticeMessageCache.INSTANCE.getNoticeInfo();
        if (noticeInfo != null) {
            if (!noticeInfo.isEmpty()) {
                NoticeInfo noticeInfo2 = (NoticeInfo) noticeInfo.pop();
                NoticeMessageCache.INSTANCE.clearNoticeInfo();
                NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo);
                Intrinsics.checkNotNullExpressionValue(noticeInfo2, "notice");
                if (isOrderNotice(noticeInfo2)) {
                    destoryNoticeMessage();
                    handlerNoticeMsg();
                } else {
                    Activity activity = this.activity;
                    Intrinsics.checkNotNull(activity);
                    showNotice(activity, noticeInfo2);
                }
                return;
            }
        }
        this.isShowNoticeMessaging = false;
    }

    private final void showNotice(Activity activity, NoticeInfo noticeInfo) {
        getMPopupWindowService().noticeView(activity, noticeInfo, new NoticeMessageBizServiceImpl$showNotice$1(this, noticeInfo));
        this.mHandler.postDelayed(this.mRunnable, 6000);
    }

    public final boolean isOrderNotice(@NotNull NoticeInfo noticeInfo) {
        Intrinsics.checkNotNullParameter(noticeInfo, "noticeInfo");
        Activity activity = this.activity;
        if (activity != null && (activity instanceof HLWBaseActivity)) {
            if (activity != null) {
                HLWBaseActivity hLWBaseActivity = (HLWBaseActivity) activity;
                if (hLWBaseActivity.isOrderChatActivity() && noticeInfo.getStatus() == 1004) {
                    return true;
                }
                if (hLWBaseActivity.isChatActivity() && noticeInfo.getStatus() == 1007) {
                    return true;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.base.HLWBaseActivity<*>");
        }
        return null;
    }

    private final void handlerNoticeMsg() {
        this.mHandler.postDelayed(new NoticeMessageBizServiceImpl$handlerNoticeMsg$1(this), 1000);
    }

    private final void noticeOnclick(NoticeInfo noticeInfo) {
        Activity activity = this.activity;
        if (activity != null && (activity instanceof HLWBaseActivity)) {
            if (activity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.base.HLWBaseActivity<*>");
            } else if (((HLWBaseActivity) activity).isWebview()) {
                return;
            }
        }
        int status = noticeInfo.getStatus();
        String str = RouterHub.USER_SYSTEM_ACTIVITY;
        String str2 = "AppManager.getAppManager()";
        String str3 = ApiConstant.FROM;
        String str4 = "type";
        AppManager appManager;
        if (status == 3) {
            noticeInfo = new Bundle();
            noticeInfo.putInt(str4, 1);
            noticeInfo.putInt(str3, 1);
            appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, str2);
            Utils.navigation(appManager.getTopActivity(), str, noticeInfo);
        } else if (status == 4) {
            noticeInfo = new Bundle();
            noticeInfo.putInt(str4, 1);
            noticeInfo.putInt(str3, 1);
            appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, str2);
            Utils.navigation(appManager.getTopActivity(), str, noticeInfo);
        } else if (status == 1004) {
            noticeInfo = noticeInfo.getWorkCode();
            if (noticeInfo == null) {
                noticeInfo = "";
            }
            StartActivityUtils.startChatOrder(noticeInfo);
        } else if (status == 1007) {
            StartActivityUtils.startChatSession((int) noticeInfo.getFromId(), Boolean.valueOf(true));
        }
    }
}
