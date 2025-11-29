package com.seven.movie.p060ad.app.service;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.service.NoticeMessageBizService;
import com.seven.movie.commonservice.p069ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "通知消息", path = RouterHub.ADComponent.FETCH_NOTICE_MESSAGE_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001eH\u0002J\u0018\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u000bH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, m104d2 = {"Lcom/seven/movie/ad/app/service/NoticeMessageBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/ad/service/NoticeMessageBizService;", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "isShowNoticeMessaging", "", "()Z", "setShowNoticeMessaging", "(Z)V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "setMHandler", "(Landroid/os/Handler;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "mRunnable", "Ljava/lang/Runnable;", "destoryNoticeMessage", "", "handlerNoticeMsg", "isOrderNotice", "noticeInfo", "Lcom/seven/movie/commonservice/im/bean/NoticeInfo;", "noticeOnclick", "popNoticeMessage", "popNoticeMsg", "showNotice", "context", "showNoticeMessaging", "show", "module_ad_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.ad.app.service.NoticeMessageBizServiceImpl */
/* loaded from: classes8.dex */
public final class NoticeMessageBizServiceImpl extends HBizService implements NoticeMessageBizService {
    @Nullable
    private Activity activity;
    private boolean isShowNoticeMessaging;
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(NoticeMessageBizServiceImpl$mPopupWindowService$2.INSTANCE);
    @NotNull
    private Handler mHandler = new Handler();
    private Runnable mRunnable = new Runnable() { // from class: com.seven.movie.ad.app.service.NoticeMessageBizServiceImpl$mRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            NoticeMessageBizServiceImpl.this.handlerNoticeMsg();
        }
    };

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

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeMessageBizService
    public void popNoticeMessage() {
        if (!this.isShowNoticeMessaging) {
            this.isShowNoticeMessaging = true;
            popNoticeMsg();
        }
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeMessageBizService
    public void destoryNoticeMessage() {
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeMessageBizService
    public void showNoticeMessaging(boolean z) {
        this.isShowNoticeMessaging = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void popNoticeMsg() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        this.activity = appManager.getTopActivity();
        LinkedList<NoticeInfo> noticeInfo = NoticeMessageCache.INSTANCE.getNoticeInfo();
        if (noticeInfo == null || noticeInfo.isEmpty()) {
            this.isShowNoticeMessaging = false;
            return;
        }
        NoticeInfo notice = noticeInfo.pop();
        NoticeMessageCache.INSTANCE.clearNoticeInfo();
        NoticeMessageCache.INSTANCE.cacheNotice(noticeInfo);
        Intrinsics.checkNotNullExpressionValue(notice, "notice");
        if (!isOrderNotice(notice)) {
            Activity activity = this.activity;
            Intrinsics.checkNotNull(activity);
            showNotice(activity, notice);
            return;
        }
        destoryNoticeMessage();
        handlerNoticeMsg();
    }

    private final void showNotice(Activity activity, final NoticeInfo noticeInfo) {
        getMPopupWindowService().noticeView(activity, noticeInfo, new View.OnClickListener() { // from class: com.seven.movie.ad.app.service.NoticeMessageBizServiceImpl$showNotice$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoticeMessageBizServiceImpl.this.destoryNoticeMessage();
                NoticeMessageBizServiceImpl.this.noticeOnclick(noticeInfo);
                NoticeMessageBizServiceImpl.this.handlerNoticeMsg();
            }
        });
        this.mHandler.postDelayed(this.mRunnable, 6000L);
    }

    public final boolean isOrderNotice(@NotNull NoticeInfo noticeInfo) {
        Intrinsics.checkNotNullParameter(noticeInfo, "noticeInfo");
        Activity activity = this.activity;
        if (activity == null || !(activity instanceof HLWBaseActivity)) {
            return false;
        }
        if (activity != null) {
            HLWBaseActivity hLWBaseActivity = (HLWBaseActivity) activity;
            if (!hLWBaseActivity.isOrderChatActivity() || noticeInfo.getStatus() != 1004) {
                return hLWBaseActivity.isChatActivity() && noticeInfo.getStatus() == 1007;
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.base.HLWBaseActivity<*>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlerNoticeMsg() {
        this.mHandler.postDelayed(new Runnable() { // from class: com.seven.movie.ad.app.service.NoticeMessageBizServiceImpl$handlerNoticeMsg$1
            @Override // java.lang.Runnable
            public final void run() {
                NoticeMessageBizServiceImpl.this.popNoticeMsg();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void noticeOnclick(NoticeInfo noticeInfo) {
        Activity activity = this.activity;
        if (activity != null && (activity instanceof HLWBaseActivity)) {
            if (activity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.base.HLWBaseActivity<*>");
            } else if (((HLWBaseActivity) activity).isWebview()) {
                return;
            }
        }
        int status = noticeInfo.getStatus();
        if (status == 3) {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            bundle.putInt(ApiConstant.FROM, 1);
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Utils.navigation(appManager.getTopActivity(), RouterHub.USER_SYSTEM_ACTIVITY, bundle);
        } else if (status == 4) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("type", 1);
            bundle2.putInt(ApiConstant.FROM, 1);
            AppManager appManager2 = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
            Utils.navigation(appManager2.getTopActivity(), RouterHub.USER_SYSTEM_ACTIVITY, bundle2);
        } else if (status == 1004) {
            String workCode = noticeInfo.getWorkCode();
            if (workCode == null) {
                workCode = "";
            }
            StartActivityUtils.startChatOrder(workCode);
        } else if (status == 1007) {
            StartActivityUtils.startChatSession((int) noticeInfo.getFromId(), true);
        }
    }
}
