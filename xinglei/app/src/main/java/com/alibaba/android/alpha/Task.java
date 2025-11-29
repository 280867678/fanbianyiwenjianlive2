package com.alibaba.android.alpha;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class Task {
    public static final int DEFAULT_EXECUTE_PRIORITY = 0;
    public static final int STATE_FINISHED = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_RUNNING = 1;
    public static final int STATE_WAIT = 3;
    private static ExecutorService sExecutor = AlphaConfig.getExecutor();
    private static Handler sHandler = new Handler(Looper.getMainLooper());
    private volatile int mCurrentState;
    private int mExecutePriority;
    private Runnable mInternalRunnable;
    protected boolean mIsCurThread;
    private boolean mIsInUiThread;
    public String mName;
    protected Set<Task> mPredecessorSet;
    private List<Task> mSuccessorList;
    private ExecuteMonitor mTaskExecuteMonitor;
    private List<OnTaskFinishListener> mTaskFinishListeners;
    private int mThreadPriority;
    private long startTaskTime;

    /* loaded from: classes.dex */
    public interface OnTaskFinishListener {
        void onTaskFinish(String str);

        void onTaskStart(Task task);
    }

    public abstract void run();

    public Task() {
        this.mExecutePriority = 0;
        this.mTaskFinishListeners = new ArrayList();
        this.mCurrentState = 0;
        this.mSuccessorList = new ArrayList();
        this.mPredecessorSet = new HashSet();
    }

    public Task(String str) {
        this.mExecutePriority = 0;
        this.mTaskFinishListeners = new ArrayList();
        this.mCurrentState = 0;
        this.mSuccessorList = new ArrayList();
        this.mPredecessorSet = new HashSet();
        this.mName = str;
        this.mIsCurThread = true;
    }

    public Task(String str, int i) {
        this.mExecutePriority = 0;
        this.mTaskFinishListeners = new ArrayList();
        this.mCurrentState = 0;
        this.mSuccessorList = new ArrayList();
        this.mPredecessorSet = new HashSet();
        this.mName = str;
        this.mThreadPriority = i;
        this.mIsCurThread = false;
    }

    public Task(String str, boolean z) {
        this.mExecutePriority = 0;
        this.mTaskFinishListeners = new ArrayList();
        this.mCurrentState = 0;
        this.mSuccessorList = new ArrayList();
        this.mPredecessorSet = new HashSet();
        this.mName = str;
        this.mIsInUiThread = z;
        this.mIsCurThread = false;
    }

    public synchronized void start() {
        if (this.mCurrentState == 0) {
            switchState(3);
            if (this.mIsCurThread) {
                runCurThread();
            } else {
                runNewThread();
            }
        } else {
            throw new RuntimeException("You try to run task " + this.mName + " twice, is there a circular dependency?");
        }
    }

    private void runNewThread() {
        if (this.mInternalRunnable == null) {
            this.mInternalRunnable = new Runnable() { // from class: com.alibaba.android.alpha.Task.1
                @Override // java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(Task.this.mThreadPriority);
                    long currentTimeMillis = System.currentTimeMillis();
                    Task.this.switchState(1);
                    Task.this.run();
                    Task.this.switchState(2);
                    Task.this.recordTime(System.currentTimeMillis() - currentTimeMillis);
                    Task.this.notifyFinished();
                    Task.this.recycle();
                }
            };
        }
        if (this.mIsInUiThread) {
            sHandler.post(this.mInternalRunnable);
        } else {
            sExecutor.execute(this.mInternalRunnable);
        }
    }

    private void runCurThread() {
        this.startTaskTime = System.currentTimeMillis();
        switchState(1);
        run();
    }

    public void finishTask() {
        switchState(2);
        recordTime(System.currentTimeMillis() - this.startTaskTime);
        notifyFinished();
        recycle();
    }

    public void addOnTaskFinishListener(OnTaskFinishListener onTaskFinishListener) {
        if (!this.mTaskFinishListeners.contains(onTaskFinishListener)) {
            this.mTaskFinishListeners.add(onTaskFinishListener);
        }
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public boolean isRunning() {
        return this.mCurrentState == 1;
    }

    public boolean isFinished() {
        return this.mCurrentState == 2;
    }

    public void setExecutePriority(int i) {
        this.mExecutePriority = i;
    }

    public int getExecutePriority() {
        return this.mExecutePriority;
    }

    void addPredecessor(Task task) {
        this.mPredecessorSet.add(task);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removePredecessor(Task task) {
        this.mPredecessorSet.remove(task);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addSuccessor(Task task) {
        if (task != this) {
            task.addPredecessor(this);
            this.mSuccessorList.add(task);
            return;
        }
        throw new RuntimeException("A task should not after itself.");
    }

    void notifyFinished() {
        if (!this.mSuccessorList.isEmpty()) {
            AlphaUtils.sort(this.mSuccessorList);
            for (Task task : this.mSuccessorList) {
                task.onPredecessorFinished(this);
            }
        }
        if (!this.mTaskFinishListeners.isEmpty()) {
            for (OnTaskFinishListener onTaskFinishListener : this.mTaskFinishListeners) {
                onTaskFinishListener.onTaskFinish(this.mName);
            }
            this.mTaskFinishListeners.clear();
        }
    }

    synchronized void onPredecessorFinished(Task task) {
        if (!this.mPredecessorSet.isEmpty()) {
            this.mPredecessorSet.remove(task);
            if (this.mPredecessorSet.isEmpty()) {
                start();
            }
            for (OnTaskFinishListener onTaskFinishListener : this.mTaskFinishListeners) {
                onTaskFinishListener.onTaskStart(this);
            }
        }
    }

    public void setName(String str) {
        this.mName = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setThreadPriority(int i) {
        this.mThreadPriority = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setExecuteMonitor(ExecuteMonitor executeMonitor) {
        this.mTaskExecuteMonitor = executeMonitor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recycle() {
        this.mSuccessorList.clear();
        this.mTaskFinishListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void recordTime(long j) {
        ExecuteMonitor executeMonitor = this.mTaskExecuteMonitor;
        if (executeMonitor != null) {
            executeMonitor.record(this.mName, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchState(int i) {
        this.mCurrentState = i;
    }
}
