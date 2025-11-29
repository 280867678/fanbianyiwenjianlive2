package com.seven.movie.commonservice.operation.bean;

import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.operation.service.OperationManager;

/* loaded from: classes10.dex */
public abstract class BaseCollectEvent {
    protected abstract int fetchCEventType();

    public String toJson(Object obj) {
        return GsonUtils.toJson(obj, false);
    }

    public void record() {
        OperationManager.getInstance().recordLog(fetchCEventType(), toJson(this));
    }
}
