package com.alibaba.android.alpha;

import java.util.HashMap;
import java.util.Map;

public final class TaskFactory {
    private ITaskCreator mTaskCreator;
    private Map<String, Task> mTasks = new HashMap();

    public TaskFactory(ITaskCreator iTaskCreator) {
        this.mTaskCreator = iTaskCreator;
    }

    public synchronized Task getTask(String str) {
        Task task = (Task) this.mTasks.get(str);
        if (task != null) {
            return task;
        }
        task = this.mTaskCreator.createTask(str);
        if (task != null) {
            this.mTasks.put(str, task);
            return task;
        }
        throw new IllegalArgumentException("Create task fail, there is no task corresponding to the task name. Make sure you have create a task instance in TaskCreator.");
    }
}
