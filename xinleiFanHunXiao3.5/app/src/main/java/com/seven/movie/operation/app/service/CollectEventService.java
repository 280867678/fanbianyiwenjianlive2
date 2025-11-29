package com.seven.movie.operation.app.service;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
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

/* loaded from: classes2.dex */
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
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 30000L);
        this.mTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.operation.app.service.CollectEventService.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                Timber.Tree tag = Timber.tag("C_EVENT");
                tag.mo18i("intervalTime:" + i, new Object[0]);
                CollectEventService.this.execTask();
            }
        });
        this.mTimerHandler.startTime(30000);
    }

    public void execTask() {
        List<CollectEvent> searchCollectEvent = searchCollectEvent();
        if (searchCollectEvent != null && searchCollectEvent.size() != 0) {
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
            SessionManager.getDefault().putCommonCache(EVENT_KEY + diffServerTime, GsonUtils.toJson(collectEvent));
        }
    }

    public List<CollectEvent> searchCollectEvent() {
        CollectEvent collectEvent;
        ArrayList arrayList = new ArrayList();
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(EVENT_KEY);
        if (!(fetchCommonKey == null || fetchCommonKey.size() == 0)) {
            for (String str : fetchCommonKey) {
                if (!StringUtils.isEmpty(str)) {
                    String commonCache = SessionManager.getDefault().getCommonCache(str);
                    if (!StringUtils.isEmpty(commonCache) && (collectEvent = (CollectEvent) GsonUtils.fromJson(commonCache, (Class<Object>) CollectEvent.class)) != null) {
                        arrayList.add(collectEvent);
                    }
                }
            }
        }
        return arrayList;
    }

    public int searchCollectEventCount() {
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(EVENT_KEY);
        if (fetchCommonKey == null || fetchCommonKey.size() == 0) {
            return 0;
        }
        return fetchCommonKey.size();
    }

    public void uploadCollectEvent(List<CollectEvent> list) {
        if (list != null && list.size() != 0) {
            BaseReq<List<CollectEvent>> baseReq = new BaseReq<>();
            baseReq.setData(list);
            ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).recordLog(baseReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.operation.app.service.CollectEventService.2
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerMsg(@NotNull String str) {
                }

                public void onSuccessHandler(String str) throws Exception {
                    SessionManager.getDefault().clearAllCommonKey(CollectEventService.EVENT_KEY);
                }
            });
        }
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return $$Lambda$CollectEventService$C5nLil8qLRg29uvJ4sLk_PpqvTg.INSTANCE;
    }
}
