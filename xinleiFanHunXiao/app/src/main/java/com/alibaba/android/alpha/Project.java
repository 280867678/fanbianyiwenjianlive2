package com.alibaba.android.alpha;

import com.alibaba.android.alpha.Task;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Project extends Task implements OnProjectExecuteListener {
    private static final String DEFAULT_NAME = "AlphaProject";
    private List<OnProjectExecuteListener> mExecuteListeners = new ArrayList();
    private AnchorTask mFinishTask;
    private OnGetMonitorRecordCallback mOnGetMonitorRecordCallback;
    private ExecuteMonitor mProjectExecuteMonitor;
    private Task mStartTask;

    public Project() {
        super(DEFAULT_NAME);
    }

    public Project(String str) {
        super(str);
    }

    @Override // com.alibaba.android.alpha.Task
    public void run() {
        finishTask();
    }

    @Override // com.alibaba.android.alpha.Task
    public void start() {
        this.mStartTask.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.alibaba.android.alpha.Task
    public synchronized void addSuccessor(Task task) {
        this.mFinishTask.addSuccessor(task);
    }

    @Override // com.alibaba.android.alpha.Task
    public int getCurrentState() {
        if (this.mStartTask.getCurrentState() == 0) {
            return 0;
        }
        return this.mFinishTask.getCurrentState() == 2 ? 2 : 1;
    }

    @Override // com.alibaba.android.alpha.Task
    public boolean isRunning() {
        return getCurrentState() == 1;
    }

    @Override // com.alibaba.android.alpha.Task
    public boolean isFinished() {
        return getCurrentState() == 2;
    }

    @Override // com.alibaba.android.alpha.Task
    public void addOnTaskFinishListener(final Task.OnTaskFinishListener onTaskFinishListener) {
        this.mFinishTask.addOnTaskFinishListener(new Task.OnTaskFinishListener() { // from class: com.alibaba.android.alpha.Project.1
            @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
            public void onTaskStart(Task task) {
                onTaskFinishListener.onTaskStart(task);
            }

            @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
            public void onTaskFinish(String str) {
                onTaskFinishListener.onTaskFinish(Project.this.mName);
            }
        });
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onProjectStart() {
        this.mProjectExecuteMonitor.recordProjectStart();
        List<OnProjectExecuteListener> list = this.mExecuteListeners;
        if (!(list == null || list.isEmpty())) {
            for (OnProjectExecuteListener onProjectExecuteListener : this.mExecuteListeners) {
                onProjectExecuteListener.onProjectStart();
            }
        }
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onTaskStart(Task task) {
        List<OnProjectExecuteListener> list = this.mExecuteListeners;
        if (!(list == null || list.isEmpty())) {
            for (OnProjectExecuteListener onProjectExecuteListener : this.mExecuteListeners) {
                onProjectExecuteListener.onTaskStart(task);
            }
        }
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onTaskFinish(String str) {
        List<OnProjectExecuteListener> list = this.mExecuteListeners;
        if (!(list == null || list.isEmpty())) {
            for (OnProjectExecuteListener onProjectExecuteListener : this.mExecuteListeners) {
                onProjectExecuteListener.onTaskFinish(str);
            }
        }
    }

    @Override // com.alibaba.android.alpha.OnProjectExecuteListener
    public void onProjectFinish() {
        this.mProjectExecuteMonitor.recordProjectFinish();
        recordTime(this.mProjectExecuteMonitor.getProjectCostTime());
        List<OnProjectExecuteListener> list = this.mExecuteListeners;
        if (list != null && !list.isEmpty()) {
            for (OnProjectExecuteListener onProjectExecuteListener : this.mExecuteListeners) {
                onProjectExecuteListener.onProjectFinish();
            }
        }
        OnGetMonitorRecordCallback onGetMonitorRecordCallback = this.mOnGetMonitorRecordCallback;
        if (onGetMonitorRecordCallback != null) {
            onGetMonitorRecordCallback.onGetProjectExecuteTime(this.mProjectExecuteMonitor.getProjectCostTime());
            this.mOnGetMonitorRecordCallback.onGetTaskExecuteRecord(this.mProjectExecuteMonitor.getExecuteTimeMap());
        }
    }

    public void addOnProjectExecuteListener(OnProjectExecuteListener onProjectExecuteListener) {
        this.mExecuteListeners.add(onProjectExecuteListener);
    }

    public void setOnGetMonitorRecordCallback(OnGetMonitorRecordCallback onGetMonitorRecordCallback) {
        this.mOnGetMonitorRecordCallback = onGetMonitorRecordCallback;
    }

    void setStartTask(Task task) {
        this.mStartTask = task;
    }

    void setFinishTask(AnchorTask anchorTask) {
        this.mFinishTask = anchorTask;
    }

    void setProjectExecuteMonitor(ExecuteMonitor executeMonitor) {
        this.mProjectExecuteMonitor = executeMonitor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.alibaba.android.alpha.Task
    public void recycle() {
        super.recycle();
        this.mExecuteListeners.clear();
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private Task mCacheTask;
        private AnchorTask mFinishTask;
        private boolean mIsSetPosition;
        private ExecuteMonitor mMonitor;
        private Project mProject;
        private AnchorTask mStartTask;
        private TaskFactory mTaskFactory;

        public Builder() {
            init();
        }

        public Project create() {
            addToRootIfNeed();
            Project project = this.mProject;
            init();
            return project;
        }

        public Builder withTaskCreator(ITaskCreator iTaskCreator) {
            this.mTaskFactory = new TaskFactory(iTaskCreator);
            return this;
        }

        public Builder setOnProjectExecuteListener(OnProjectExecuteListener onProjectExecuteListener) {
            this.mProject.addOnProjectExecuteListener(onProjectExecuteListener);
            return this;
        }

        public Builder setOnGetMonitorRecordCallback(OnGetMonitorRecordCallback onGetMonitorRecordCallback) {
            this.mProject.setOnGetMonitorRecordCallback(onGetMonitorRecordCallback);
            return this;
        }

        public Builder setProjectName(String str) {
            this.mProject.setName(str);
            return this;
        }

        public Builder add(String str) {
            TaskFactory taskFactory = this.mTaskFactory;
            if (taskFactory != null) {
                add(taskFactory.getTask(str));
                return this;
            }
            throw new IllegalAccessError("You should set a ITaskCreator with withTaskCreator(), and then you can call add() and after() with task name.");
        }

        public Builder after(String str) {
            TaskFactory taskFactory = this.mTaskFactory;
            if (taskFactory != null) {
                after(taskFactory.getTask(str));
                return this;
            }
            throw new IllegalAccessError("You should set a ITaskCreator with withTaskCreator(), and then you can call add() and after() with task name.");
        }

        public Builder after(String... strArr) {
            if (this.mTaskFactory != null) {
                Task[] taskArr = new Task[strArr.length];
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    taskArr[i] = this.mTaskFactory.getTask(strArr[i]);
                }
                after(taskArr);
                return this;
            }
            throw new IllegalAccessError("You should set a ITaskCreator with withTaskCreator(), and then you can call add() and after() with task name.");
        }

        public Builder add(Task task) {
            addToRootIfNeed();
            this.mCacheTask = task;
            this.mCacheTask.setExecuteMonitor(this.mMonitor);
            this.mIsSetPosition = false;
            this.mCacheTask.addOnTaskFinishListener(new InnerOnTaskFinishListener(this.mProject));
            this.mCacheTask.addSuccessor(this.mFinishTask);
            return this;
        }

        public Builder after(Task task) {
            task.addSuccessor(this.mCacheTask);
            this.mFinishTask.removePredecessor(task);
            this.mIsSetPosition = true;
            return this;
        }

        public Builder after(Task... taskArr) {
            for (Task task : taskArr) {
                task.addSuccessor(this.mCacheTask);
                this.mFinishTask.removePredecessor(task);
            }
            this.mIsSetPosition = true;
            return this;
        }

        private void addToRootIfNeed() {
            Task task;
            if (!this.mIsSetPosition && (task = this.mCacheTask) != null) {
                this.mStartTask.addSuccessor(task);
            }
        }

        private void init() {
            this.mCacheTask = null;
            this.mIsSetPosition = true;
            this.mProject = new Project();
            this.mFinishTask = new AnchorTask(false, "==AlphaDefaultFinishTask==");
            this.mFinishTask.setProjectLifecycleCallbacks(this.mProject);
            this.mStartTask = new AnchorTask(true, "==AlphaDefaultStartTask==");
            this.mStartTask.setProjectLifecycleCallbacks(this.mProject);
            this.mProject.setStartTask(this.mStartTask);
            this.mProject.setFinishTask(this.mFinishTask);
            this.mMonitor = new ExecuteMonitor();
            this.mProject.setProjectExecuteMonitor(this.mMonitor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class InnerOnTaskFinishListener implements Task.OnTaskFinishListener {
        private Project mProject;

        InnerOnTaskFinishListener(Project project) {
            this.mProject = project;
        }

        @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
        public void onTaskStart(Task task) {
            this.mProject.onTaskStart(task);
        }

        @Override // com.alibaba.android.alpha.Task.OnTaskFinishListener
        public void onTaskFinish(String str) {
            this.mProject.onTaskFinish(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnchorTask extends Task {
        private OnProjectExecuteListener mExecuteListener;
        private boolean mIsStartTask;

        public AnchorTask(boolean z, String str) {
            super(str);
            this.mIsStartTask = true;
            this.mIsStartTask = z;
        }

        public void setProjectLifecycleCallbacks(OnProjectExecuteListener onProjectExecuteListener) {
            this.mExecuteListener = onProjectExecuteListener;
        }

        @Override // com.alibaba.android.alpha.Task
        public void run() {
            OnProjectExecuteListener onProjectExecuteListener = this.mExecuteListener;
            if (onProjectExecuteListener != null) {
                if (this.mIsStartTask) {
                    onProjectExecuteListener.onProjectStart();
                } else {
                    onProjectExecuteListener.onProjectFinish();
                }
            }
            finishTask();
        }
    }
}
