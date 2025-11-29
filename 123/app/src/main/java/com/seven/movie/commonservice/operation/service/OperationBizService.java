package com.seven.movie.commonservice.operation.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.operation.bean.PlayLog;

/* loaded from: classes10.dex */
public interface OperationBizService extends BizService {
    void initOperationService();

    void recordLog(int i, String str);

    void recordPlayLog(PlayLog playLog);

    void recordSecondLog(String str);
}
