package com.seven.movie.commonservice.operation.service;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.utils.ARouterUtils;

/* loaded from: classes10.dex */
public class OperationManager {
    private static OperationManager instance;
    private OperationBizService mOperationBizService = (OperationBizService) ARouterUtils.convertServiceForUri(RouterHub.OperationComponent.OPERATION_BIZ_SERVICE);

    public static OperationManager getInstance() {
        if (instance == null) {
            instance = new OperationManager();
        }
        return instance;
    }

    public void initOperationService() {
        this.mOperationBizService.initOperationService();
    }

    public void recordLog(int i, String str) {
        this.mOperationBizService.recordLog(i, str);
    }

    public void recordSecondLog(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.mOperationBizService.recordSecondLog(str);
        }
    }

    public void recordPlayLog(PlayLog playLog) {
        this.mOperationBizService.recordPlayLog(playLog);
    }
}
