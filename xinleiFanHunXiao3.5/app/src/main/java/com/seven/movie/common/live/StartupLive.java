package com.seven.movie.common.live;

import com.common.use.util.TimerHandler;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.live.service.LiveBizService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/common/live/StartupLive;", "", "()V", "EVENT_LIVE_INIT_MESSAGE", "", "LIVE_INIT_FINISH", "", "LIVE_INIT_START", "LIVE_STARTUP_STATUS_IS_OPEN", "LIVE_STARTUP_STATUS_NORMAL", "LIVE_STARTUP_STATUS_NOT_OPEN", "LIVE_STARTUP_STATUS_STARTING", "LIVE_STARTUP_STATUS_START_FAIL", "LIVE_STARTUP_STATUS_START_ING", "liveStartupStatus", "mLiveBizService", "Lcom/seven/movie/commonservice/live/service/LiveBizService;", "getMLiveBizService", "()Lcom/seven/movie/commonservice/live/service/LiveBizService;", "mLiveBizService$delegate", "Lkotlin/Lazy;", "timerHandler", "Lcom/common/use/util/TimerHandler;", "initLiveSDK", "", "isStartupLive", "", "restartStatus", "startLive", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class StartupLive {
    @NotNull
    public static final String EVENT_LIVE_INIT_MESSAGE = "event_live_init_message";
    public static final StartupLive INSTANCE = new StartupLive();
    public static final int LIVE_INIT_FINISH = 2;
    public static final int LIVE_INIT_START = 1;
    public static final int LIVE_STARTUP_STATUS_IS_OPEN = 1;
    public static final int LIVE_STARTUP_STATUS_NORMAL = 0;
    public static final int LIVE_STARTUP_STATUS_NOT_OPEN = 2;
    public static final int LIVE_STARTUP_STATUS_STARTING = 3;
    public static final int LIVE_STARTUP_STATUS_START_FAIL = 4;
    public static final int LIVE_STARTUP_STATUS_START_ING = 5;
    private static int liveStartupStatus;
    private static final Lazy mLiveBizService$delegate;
    private static TimerHandler timerHandler;

    private final LiveBizService getMLiveBizService() {
        return (LiveBizService) mLiveBizService$delegate.getValue();
    }

    static {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(StartupLive$mLiveBizService$2.INSTANCE);
        mLiveBizService$delegate = lazy;
    }

    private StartupLive() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initLiveSDK() {
        Timber.tag("StartupLive").mo18i("initLiveSDK", new Object[0]);
        if (!ChannelInfoMgr.getInstance().fetchChannelInfo().isOpenLive()) {
            liveStartupStatus = 2;
            TimerHandler timerHandler2 = timerHandler;
            if (timerHandler2 != null) {
                timerHandler2.cancelTime();
                return;
            }
            return;
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        if (sessionUser.getUserId() == -1) {
            liveStartupStatus = 1;
            return;
        }
        int i = liveStartupStatus;
        if (i != 5) {
            if (i == 3) {
                TimerHandler timerHandler3 = timerHandler;
                if (timerHandler3 != null) {
                    timerHandler3.cancelTime();
                    return;
                }
                return;
            }
            liveStartupStatus = 5;
            Timber.Tree tag = Timber.tag("StartupLive");
            tag.mo18i("  starting liveStartupStatus:" + liveStartupStatus + ' ', new Object[0]);
            EventBus.getDefault().post(1, EVENT_LIVE_INIT_MESSAGE);
            getMLiveBizService().initSDK(new BizCallback<Object>() { // from class: com.seven.movie.common.live.StartupLive$initLiveSDK$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(int i2) {
                    BizCallback.CC.$default$onError(this, i2);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess(T t) {
                    BizCallback.CC.$default$onSuccess(this, t);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onSuccess() {
                    StartupLive startupLive = StartupLive.INSTANCE;
                    StartupLive.liveStartupStatus = 3;
                    EventBus.getDefault().post(2, StartupLive.EVENT_LIVE_INIT_MESSAGE);
                    Timber.tag("StartupLive").mo18i(" start onSuccess ", new Object[0]);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError() {
                    StartupLive startupLive = StartupLive.INSTANCE;
                    StartupLive.liveStartupStatus = 4;
                    Timber.tag("StartupLive").mo18i(" start onError ", new Object[0]);
                }
            });
        }
    }

    public final void startLive() {
        if (timerHandler == null) {
            timerHandler = new TimerHandler(10000, 10000L);
        }
        TimerHandler timerHandler2 = timerHandler;
        if (timerHandler2 != null) {
            timerHandler2.setExecTimerListener(StartupLive$startLive$1.INSTANCE);
        }
        TimerHandler timerHandler3 = timerHandler;
        if (timerHandler3 != null) {
            timerHandler3.startTime();
        }
    }

    public final boolean isStartupLive() {
        return ChannelInfoMgr.getInstance().fetchChannelInfo().isOpenLive() && liveStartupStatus == 3;
    }

    public final void restartStatus() {
        liveStartupStatus = 0;
    }
}
