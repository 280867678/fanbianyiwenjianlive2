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
import com.seven.movie.commonservice.operation.bean.SecondCollectEvent;
import com.seven.movie.operation.mvp.model.api.Api;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class SecondEventService {
    private static final String EVENT_KEY = "key_operation_s_et_";
    private static final int UPLOAD_INTERVAL_TIME = 60000;
    private static SecondEventService instance;
    private TimerHandler mTimerHandler;

    public static SecondEventService getInstance() {
        if (instance == null) {
            instance = new SecondEventService();
        }
        return instance;
    }

    public void startService() {
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 60000);
        this.mTimerHandler.setExecTimerListener(new ExecTimerListener() {
            public /* synthetic */ void autoFinish() {
                -CC.$default$autoFinish(this);
            }

            public void execInterval(int i) {
                Tree tag = Timber.tag("S_EVENT");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("intervalTime:");
                stringBuilder.append(i);
                tag.i(stringBuilder.toString(), new Object[0]);
                SecondEventService.this.execTask();
            }
        });
        this.mTimerHandler.startTime(60000);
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

    public void addCollectEvent(String str) {
        SecondCollectEvent secondCollectEvent = new SecondCollectEvent(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(EVENT_KEY);
        stringBuilder.append(str);
        SessionManager.getDefault().putCommonCache(stringBuilder.toString(), GsonUtils.toJson(secondCollectEvent));
    }

    public List<SecondCollectEvent> searchCollectEvent() {
        List<SecondCollectEvent> arrayList = new ArrayList();
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(EVENT_KEY);
        if (fetchCommonKey != null) {
            if (fetchCommonKey.size() != 0) {
                for (String str : fetchCommonKey) {
                    if (!StringUtils.isEmpty(str)) {
                        Object commonCache = SessionManager.getDefault().getCommonCache(str);
                        if (!StringUtils.isEmpty(commonCache)) {
                            SecondCollectEvent secondCollectEvent = (SecondCollectEvent) GsonUtils.fromJson(commonCache, SecondCollectEvent.class);
                            if (secondCollectEvent != null) {
                                arrayList.add(secondCollectEvent);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public int searchCollectEventCount() {
        Set fetchCommonKey = SessionManager.getDefault().fetchCommonKey(EVENT_KEY);
        if (fetchCommonKey != null) {
            if (fetchCommonKey.size() != 0) {
                return fetchCommonKey.size();
            }
        }
        return 0;
    }

    public void uploadCollectEvent(List<SecondCollectEvent> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            BaseReq baseReq = new BaseReq();
            baseReq.setData(list);
            ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).eventNumPoint(baseReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() {
                public void onErrorHandlerCode(String str) {
                }

                public void onErrorHandlerMsg(@NotNull String str) {
                }

                public void onSuccessHandler(String str) throws Exception {
                    SessionManager.getDefault().clearAllCommonKey(SecondEventService.EVENT_KEY);
                }
            });
        }
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return -$$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI.INSTANCE;
    }
}
