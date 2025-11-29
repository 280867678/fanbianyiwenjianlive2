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
import com.seven.movie.commonservice.operation.bean.CollectEvent;
import com.seven.movie.operation.mvp.model.api.Api;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class CollectEventService {
    private static final String EVENT_KEY = "c_et_";
    private static final int UPLOAD_INTERVAL_TIME = 30000;
    private static CollectEventService instance;
    private TimerHandler mTimerHandler;

    public static CollectEventService getInstance() {
        if (instance == null) {
            instance = new CollectEventService();
        }
        return instance;
    }

    public void startService() {
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 30000);
        this.mTimerHandler.setExecTimerListener(new ExecTimerListener() {
            public /* synthetic */ void autoFinish() {
                -CC.$default$autoFinish(this);
            }

            public void execInterval(int i) {
                Tree tag = Timber.tag("C_EVENT");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("intervalTime:");
                stringBuilder.append(i);
                tag.i(stringBuilder.toString(), new Object[0]);
                CollectEventService.this.execTask();
            }
        });
        this.mTimerHandler.startTime(30000);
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

    public void addCollectEvent(int i, String str) {
        if (!StringUtils.isEmpty(str)) {
            long diffServerTime = SessionManager.getDefault().getDiffServerTime() * 1000;
            CollectEvent collectEvent = new CollectEvent();
            collectEvent.setLogType(i);
            collectEvent.setGmtCreate(diffServerTime);
            collectEvent.setData(str);
            i = new StringBuilder();
            i.append(EVENT_KEY);
            i.append(diffServerTime);
            SessionManager.getDefault().putCommonCache(i.toString(), GsonUtils.toJson(collectEvent));
        }
    }

    public List<CollectEvent> searchCollectEvent() {
        List<CollectEvent> arrayList = new ArrayList();
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(EVENT_KEY);
        if (fetchCommonKey != null) {
            if (fetchCommonKey.size() != 0) {
                for (String str : fetchCommonKey) {
                    if (!StringUtils.isEmpty(str)) {
                        Object commonCache = SessionManager.getDefault().getCommonCache(str);
                        if (!StringUtils.isEmpty(commonCache)) {
                            CollectEvent collectEvent = (CollectEvent) GsonUtils.fromJson(commonCache, CollectEvent.class);
                            if (collectEvent != null) {
                                arrayList.add(collectEvent);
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

    public void uploadCollectEvent(List<CollectEvent> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            BaseReq baseReq = new BaseReq();
            baseReq.setData(list);
            ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).recordLog(baseReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() {
                public void onErrorHandlerCode(String str) {
                }

                public void onErrorHandlerMsg(@NotNull String str) {
                }

                public void onSuccessHandler(String str) throws Exception {
                    SessionManager.getDefault().clearAllCommonKey(CollectEventService.EVENT_KEY);
                }
            });
        }
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return -$$Lambda$CollectEventService$C5nLil8qLRg29uvJ4sLk_PpqvTg.INSTANCE;
    }
}
