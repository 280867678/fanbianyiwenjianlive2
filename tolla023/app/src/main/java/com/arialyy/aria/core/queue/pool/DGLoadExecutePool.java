package com.arialyy.aria.core.queue.pool;

import com.arialyy.aria.core.AriaConfig;
import com.arialyy.aria.core.task.AbsTask;
import com.arialyy.aria.util.CommonUtil;

/* loaded from: classes.dex */
public class DGLoadExecutePool<TASK extends AbsTask> extends DLoadExecutePool<TASK> {
    private final String TAG = CommonUtil.getClassName(this);

    @Override // com.arialyy.aria.core.queue.pool.DLoadExecutePool, com.arialyy.aria.core.queue.pool.BaseExecutePool
    protected int getMaxSize() {
        return AriaConfig.getInstance().getDGConfig().getMaxTaskNum();
    }
}
