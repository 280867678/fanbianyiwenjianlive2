package com.seven.movie.operation.app.service;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.operation.mvp.model.api.Api;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

/* loaded from: classes2.dex */
public class PlayLogEventService {
    private static final String EVENT_KEY = "p_l_et_v2";
    private static final int UPLOAD_INTERVAL_TIME = 600000;
    private static PlayLogEventService instance;
    private TimerHandler mTimerHandler;

    public static PlayLogEventService getInstance() {
        if (instance == null) {
            instance = new PlayLogEventService();
        }
        return instance;
    }

    public void startService() {
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 600000L);
        this.mTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.operation.app.service.PlayLogEventService.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                Timber.Tree tag = Timber.tag("kkk");
                tag.mo21e("intervalTime:" + i, new Object[0]);
                PlayLogEventService.this.execTask();
            }
        });
        this.mTimerHandler.startTime(UPLOAD_INTERVAL_TIME);
    }

    public void execTask() {
        List<PlayLog> searchCollectEvent = searchCollectEvent();
        if (searchCollectEvent != null && searchCollectEvent.size() != 0) {
            uploadCollectEvent(searchCollectEvent);
        }
    }

    public void addCollectEvent(PlayLog playLog) {
        long diffServerTime = SessionManager.getDefault().getDiffServerTime() * 1000;
        if (playLog.getPlayTime() != 0 && !isFilterData(playLog)) {
            SessionManager.getDefault().putCommonCache(getEventKey() + diffServerTime, GsonUtils.toJson(playLog));
        }
    }

    public boolean isFilterData(PlayLog playLog) {
        for (String str : SessionManager.getDefault().fetchCommonKey(getEventKey())) {
            String commonCache = SessionManager.getDefault().getCommonCache(str);
            if (!StringUtils.isEmpty(commonCache)) {
                PlayLog playLog2 = (PlayLog) GsonUtils.fromJson(commonCache, (Class<Object>) PlayLog.class);
                if (playLog2.getVodId() == playLog.getVodId() && playLog2.getPlayTime() == playLog.getPlayTime()) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<PlayLog> searchCollectEvent() {
        PlayLog playLog;
        ArrayList arrayList = new ArrayList();
        Set<String> fetchFiftyCommonKey = SessionManager.getDefault().fetchFiftyCommonKey(getEventKey());
        if (!(fetchFiftyCommonKey == null || fetchFiftyCommonKey.size() == 0)) {
            for (String str : fetchFiftyCommonKey) {
                if (!StringUtils.isEmpty(str)) {
                    String commonCache = SessionManager.getDefault().getCommonCache(str);
                    if (!StringUtils.isEmpty(commonCache) && (playLog = (PlayLog) GsonUtils.fromJson(commonCache, (Class<Object>) PlayLog.class)) != null) {
                        arrayList.add(playLog);
                    }
                }
            }
        }
        return arrayList;
    }

    public Set<String> getSearchCollectSet() {
        return SessionManager.getDefault().fetchFiftyCommonKey(getEventKey());
    }

    public int searchPlayLogEventCount() {
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(getEventKey());
        if (fetchCommonKey == null || fetchCommonKey.size() == 0) {
            return 0;
        }
        return fetchCommonKey.size();
    }

    public void uploadCollectEvent(List<PlayLog> list) {
        if (list != null && list.size() != 0) {
            BaseReq<List<PlayLog>> baseReq = new BaseReq<>();
            baseReq.setData(list);
            ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).uploadVodPlayLog(baseReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.operation.app.service.PlayLogEventService.2
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerMsg(@NotNull String str) {
                }

                public void onSuccessHandler(String str) throws Exception {
                    SessionManager.getDefault().clearAllCommonKey(PlayLogEventService.this.getSearchCollectSet());
                    PlayLogEventService.this.execTask();
                }
            });
        }
    }

    public String getEventKey() {
        return EVENT_KEY + SessionManager.getDefault().getUserId() + "_";
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return $$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY.INSTANCE;
    }
}
