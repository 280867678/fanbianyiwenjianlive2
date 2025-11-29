package com.tencent.qcloud.core.task;

import com.tencent.qcloud.core.logger.QCloudLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class TaskManager {
    static final String TASK_LOG_TAG = "QCloudTask";
    private static volatile TaskManager instance;
    private Map<String, Task> taskPool = new ConcurrentHashMap(30);

    public static TaskManager getInstance() {
        if (instance == null) {
            synchronized (TaskManager.class) {
                if (instance == null) {
                    instance = new TaskManager();
                }
            }
        }
        return instance;
    }

    private TaskManager() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(Task task) {
        this.taskPool.put(task.getIdentifier(), task);
        QCloudLogger.m5424d(TASK_LOG_TAG, "[Pool] ADD %s, %d cached", task.getIdentifier(), Integer.valueOf(this.taskPool.size()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void remove(Task task) {
        if (this.taskPool.remove(task.getIdentifier()) != null) {
            QCloudLogger.m5424d(TASK_LOG_TAG, "[Pool] REMOVE %s, %d cached", task.getIdentifier(), Integer.valueOf(this.taskPool.size()));
        }
    }

    public Task get(String str) {
        return this.taskPool.get(str);
    }

    public List<Task> snapshot() {
        return new ArrayList(this.taskPool.values());
    }

    void evict() {
        QCloudLogger.m5424d(TASK_LOG_TAG, "[Pool] CLEAR %d", Integer.valueOf(this.taskPool.size()));
        this.taskPool.clear();
    }
}
