package com.seven.movie.operation.app.service;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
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

/* loaded from: classes2.dex */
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
        this.mTimerHandler = new TimerHandler(Integer.MAX_VALUE, 60000L);
        this.mTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.operation.app.service.SecondEventService.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                Timber.Tree tag = Timber.tag("S_EVENT");
                tag.mo18i("intervalTime:" + i, new Object[0]);
                SecondEventService.this.execTask();
            }
        });
        this.mTimerHandler.startTime(60000);
    }

    public void execTask() {
        List<SecondCollectEvent> searchCollectEvent = searchCollectEvent();
        if (searchCollectEvent != null && searchCollectEvent.size() != 0) {
            uploadCollectEvent(searchCollectEvent);
        }
    }

    public void addCollectEvent(String str) {
        SecondCollectEvent secondCollectEvent = new SecondCollectEvent(str);
        SessionManager.getDefault().putCommonCache(EVENT_KEY + str, GsonUtils.toJson(secondCollectEvent));
    }

    public List<SecondCollectEvent> searchCollectEvent() {
        SecondCollectEvent secondCollectEvent;
        ArrayList arrayList = new ArrayList();
        Set<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(EVENT_KEY);
        if (!(fetchCommonKey == null || fetchCommonKey.size() == 0)) {
            for (String str : fetchCommonKey) {
                if (!StringUtils.isEmpty(str)) {
                    String commonCache = SessionManager.getDefault().getCommonCache(str);
                    if (!StringUtils.isEmpty(commonCache) && (secondCollectEvent = (SecondCollectEvent) GsonUtils.fromJson(commonCache, (Class<Object>) SecondCollectEvent.class)) != null) {
                        arrayList.add(secondCollectEvent);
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

    public void uploadCollectEvent(List<SecondCollectEvent> list) {
        if (list != null && list.size() != 0) {
            BaseReq<List<SecondCollectEvent>> baseReq = new BaseReq<>();
            baseReq.setData(list);
            ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).eventNumPoint(baseReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.operation.app.service.SecondEventService.2
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerMsg(@NotNull String str) {
                }

                public void onSuccessHandler(String str) throws Exception {
                    SessionManager.getDefault().clearAllCommonKey(SecondEventService.EVENT_KEY);
                }
            });
        }
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return $$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI.INSTANCE;
    }
}
