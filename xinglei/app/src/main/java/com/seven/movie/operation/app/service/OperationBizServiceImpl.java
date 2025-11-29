package com.seven.movie.operation.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.service.OperationBizService;

@Route(name = "运营业务服务", path = RouterHub.OperationComponent.OPERATION_BIZ_SERVICE)
/* loaded from: classes10.dex */
public class OperationBizServiceImpl extends HBizService implements OperationBizService {
    @Override // com.seven.movie.commonservice.operation.service.OperationBizService
    public void initOperationService() {
        CollectEventService.getInstance().startService();
        SecondEventService.getInstance().startService();
        PlayLogEventService.getInstance().startService();
    }

    @Override // com.seven.movie.commonservice.operation.service.OperationBizService
    public void recordLog(int i, String str) {
        CollectEventService.getInstance().addCollectEvent(i, str);
    }

    @Override // com.seven.movie.commonservice.operation.service.OperationBizService
    public void recordPlayLog(PlayLog playLog) {
        PlayLogEventService.getInstance().addCollectEvent(playLog);
    }

    @Override // com.seven.movie.commonservice.operation.service.OperationBizService
    public void recordSecondLog(String str) {
        SecondEventService.getInstance().addCollectEvent(str);
    }
}
