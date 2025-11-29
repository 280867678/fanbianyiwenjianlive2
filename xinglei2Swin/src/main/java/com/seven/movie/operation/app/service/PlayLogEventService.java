package com.seven.movie.operation.app.service;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.common.use.util.TimerHandler.ExecTimerListener.-CC;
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
import timber.log.Timber.Tree;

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
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 600000);
        this.mTimerHandler.setExecTimerListener(new ExecTimerListener() {
            public /* synthetic */ void autoFinish() {
                -CC.$default$autoFinish(this);
            }

            public void execInterval(int i) {
                Tree tag = Timber.tag("kkk");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("intervalTime:");
                stringBuilder.append(i);
                tag.e(stringBuilder.toString(), new Object[0]);
                PlayLogEventService.this.execTask();
            }
        });
        this.mTimerHandler.startTime(UPLOAD_INTERVAL_TIME);
    }

    public void execTask() {
        List searchCollectEvent = searchCollectEvent();
        if (searchCollectEvent == null) {
            return;
        }
        if (searchCollectEvent.size() != 0) {
            uploadCollectEvent(searchCollectEvent);
        }
    }

    public void addCollectEvent(PlayLog playLog) {
        long diffServerTime = SessionManager.getDefault().getDiffServerTime() * 1000;
        if (playLog.getPlayTime() != 0 && !isFilterData(playLog)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getEventKey());
            stringBuilder.append(diffServerTime);
            SessionManager.getDefault().putCommonCache(stringBuilder.toString(), GsonUtils.toJson(playLog));
        }
    }

    public boolean isFilterData(PlayLog playLog) {
        for (String commonCache : SessionManager.getDefault().fetchCommonKey(getEventKey())) {
            Object commonCache2 = SessionManager.getDefault().getCommonCache(commonCache);
            if (!StringUtils.isEmpty(commonCache2)) {
                PlayLog playLog2 = (PlayLog) GsonUtils.fromJson(commonCache2, PlayLog.class);
                if (playLog2.getVodId() == playLog.getVodId() && playLog2.getPlayTime() == playLog.getPlayTime()) {
                    return true;
                }
            }
        }
        return null;
    }

    public List<PlayLog> searchCollectEvent() {
        List<PlayLog> arrayList = new ArrayList();
        Set<String> fetchFiftyCommonKey = SessionManager.getDefault().fetchFiftyCommonKey(getEventKey());
        if (fetchFiftyCommonKey != null) {
            if (fetchFiftyCommonKey.size() != 0) {
                for (String str : fetchFiftyCommonKey) {
                    if (!StringUtils.isEmpty(str)) {
                        Object commonCache = SessionManager.getDefault().getCommonCache(str);
                        if (!StringUtils.isEmpty(commonCache)) {
                            PlayLog playLog = (PlayLog) GsonUtils.fromJson(commonCache, PlayLog.class);
                            if (playLog != null) {
                                arrayList.add(playLog);
                            }
                        }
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
        Set fetchCommonKey = SessionManager.getDefault().fetchCommonKey(getEventKey());
        if (fetchCommonKey != null) {
            if (fetchCommonKey.size() != 0) {
                return fetchCommonKey.size();
            }
        }
        return 0;
    }

    public void uploadCollectEvent(List<PlayLog> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            BaseReq baseReq = new BaseReq();
            baseReq.setData(list);
            ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).uploadVodPlayLog(baseReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() {
                public void onErrorHandlerCode(String str) {
                }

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(EVENT_KEY);
        stringBuilder.append(SessionManager.getDefault().getUserId());
        stringBuilder.append("_");
        return stringBuilder.toString();
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return -$$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY.INSTANCE;
    }
}
