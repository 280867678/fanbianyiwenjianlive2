package com.seven.movie.operation.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.service.OperationBizService;

@Route(name = "运营业务服务", path = "/operation/service/OperationBizServiceImpl")
public class OperationBizServiceImpl extends HBizService implements OperationBizService {
    public void initOperationService() {
        CollectEventService.getInstance().startService();
        SecondEventService.getInstance().startService();
        PlayLogEventService.getInstance().startService();
    }

    public void recordLog(int i, String str) {
        CollectEventService.getInstance().addCollectEvent(i, str);
    }

    public void recordPlayLog(PlayLog playLog) {
        PlayLogEventService.getInstance().addCollectEvent(playLog);
    }

    public void recordSecondLog(String str) {
        SecondEventService.getInstance().addCollectEvent(str);
    }
}
