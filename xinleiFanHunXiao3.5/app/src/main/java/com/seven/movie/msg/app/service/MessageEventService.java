package com.seven.movie.msg.app.service;

import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.AvatarInfoCache;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.p071im.service.RedBizService;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\u0018\u0010 \u001a\u00020\u001a2\u000e\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0002J\u0006\u0010#\u001a\u00020\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, m104d2 = {"Lcom/seven/movie/msg/app/service/MessageEventService;", "", "()V", "UPLOAD_INTERVAL_TIME", "", "mLiveBizService", "Lcom/seven/movie/commonservice/live/service/LiveBizService;", "getMLiveBizService", "()Lcom/seven/movie/commonservice/live/service/LiveBizService;", "setMLiveBizService", "(Lcom/seven/movie/commonservice/live/service/LiveBizService;)V", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "redBizService", "Lcom/seven/movie/commonservice/im/service/RedBizService;", "getRedBizService", "()Lcom/seven/movie/commonservice/im/service/RedBizService;", "setRedBizService", "(Lcom/seven/movie/commonservice/im/service/RedBizService;)V", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "setUserModelService", "(Lcom/seven/movie/commonservice/user/service/UserModelService;)V", "destoryRedPointTimer", "", "fetchChatRedPoint", "fetchFeedBackHistoryRedPoint", "fetchMessageRedPoint", "redTask", "refreshMoney", "refreshUserInfo", "compose", "Lio/reactivex/ObservableTransformer;", "startService", "module_msg_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class MessageEventService {
    public static final MessageEventService INSTANCE = new MessageEventService();
    private static final int UPLOAD_INTERVAL_TIME = 300000;
    @Nullable
    private static LiveBizService mLiveBizService;
    private static TimerHandler mTimerHandler;
    @Nullable
    private static RedBizService redBizService;
    @Nullable
    private static UserModelService userModelService;

    private MessageEventService() {
    }

    @Nullable
    public final UserModelService getUserModelService() {
        return userModelService;
    }

    public final void setUserModelService(@Nullable UserModelService userModelService2) {
        userModelService = userModelService2;
    }

    @Nullable
    public final RedBizService getRedBizService() {
        return redBizService;
    }

    public final void setRedBizService(@Nullable RedBizService redBizService2) {
        redBizService = redBizService2;
    }

    @Nullable
    public final LiveBizService getMLiveBizService() {
        return mLiveBizService;
    }

    public final void setMLiveBizService(@Nullable LiveBizService liveBizService) {
        mLiveBizService = liveBizService;
    }

    public final void startService() {
        userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        redBizService = (RedBizService) ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.RED_BIZ_SERVICE);
        mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
        mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 300000);
        TimerHandler timerHandler = mTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(MessageEventService$startService$1.INSTANCE);
        }
        TimerHandler timerHandler2 = mTimerHandler;
        if (timerHandler2 != null) {
            timerHandler2.startTime(300000);
        }
        fetchChatRedPoint();
        fetchFeedBackHistoryRedPoint();
        fetchMessageRedPoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void redTask() {
        ObservableTransformer<?, ?> composeNoLoading = Transformer.getInstance().composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading<Any>()");
        refreshUserInfo(composeNoLoading);
    }

    private final void fetchFeedBackHistoryRedPoint() {
        RedBizService redBizService2 = redBizService;
        if (redBizService2 != null) {
            redBizService2.refreshFeedbackRedPoint();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchMessageRedPoint() {
        RedBizService redBizService2 = redBizService;
        if (redBizService2 != null) {
            redBizService2.refreshMessageRedPoint();
        }
    }

    private final void fetchChatRedPoint() {
        RedBizService redBizService2 = redBizService;
        if (redBizService2 != null) {
            redBizService2.refreshChatRedPoint();
        }
    }

    private final void refreshUserInfo(ObservableTransformer<?, ?> observableTransformer) {
        UserModelService userModelService2 = userModelService;
        if (userModelService2 != null) {
            userModelService2.getUserInfo(observableTransformer, new NetModelCallback<UserInfop>() { // from class: com.seven.movie.msg.app.service.MessageEventService$refreshUserInfo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable UserInfop userInfop) {
                    SessionUser userDetail;
                    if (AvatarInfoCache.INSTANCE.isUploadAvatar()) {
                        LiveBizService mLiveBizService2 = MessageEventService.INSTANCE.getMLiveBizService();
                        if (mLiveBizService2 != null) {
                            AppManager appManager = AppManager.getAppManager();
                            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                            mLiveBizService2.onUpdateUserAvatar(appManager.getTopActivity(), (userInfop == null || (userDetail = userInfop.getUserDetail()) == null) ? null : userDetail.getAvatarPath());
                        }
                        AvatarInfoCache.INSTANCE.setUploadAvatar(false);
                    }
                    MessageEventService.INSTANCE.refreshMoney();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshMoney() {
        RedBizService redBizService2 = redBizService;
        if (redBizService2 != null) {
            redBizService2.refreshMoney(new NetModelCallback<FindMyWalletp>() { // from class: com.seven.movie.msg.app.service.MessageEventService$refreshMoney$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable FindMyWalletp findMyWalletp) {
                    MessageEventService.INSTANCE.fetchMessageRedPoint();
                }
            });
        }
    }

    public final void destoryRedPointTimer() {
        TimerHandler timerHandler = mTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }
}
