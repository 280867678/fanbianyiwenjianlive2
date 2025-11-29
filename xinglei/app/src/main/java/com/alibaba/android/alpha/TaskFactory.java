package com.alibaba.android.alpha;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class TaskFactory {
    private ITaskCreator mTaskCreator;
    private Map<String, Task> mTasks = new HashMap();

    public TaskFactory(ITaskCreator iTaskCreator) {
        this.mTaskCreator = iTaskCreator;
    }

    public synchronized Task getTask(String str) {
        Task task = this.mTasks.get(str);
        if (task != null) {
            return task;
        }
        Task createTask = this.mTaskCreator.createTask(str);
        if (createTask != null) {
            this.mTasks.put(str, createTask);
            return createTask;
        }
        throw new IllegalArgumentException("Create task fail, there is no task corresponding to the task name. Make sure you have create a task instance in TaskCreator.");
    }
}
