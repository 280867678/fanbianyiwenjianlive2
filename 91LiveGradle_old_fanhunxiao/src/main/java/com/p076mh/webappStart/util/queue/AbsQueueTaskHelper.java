package com.p076mh.webappStart.util.queue;

import android.util.Log;
import com.gen.p060mh.webapps.utils.Logger;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.mh.webappStart.util.queue.AbsQueueTaskHelper */
public class AbsQueueTaskHelper<T> {
    private static AbsQueueTaskHelper instance = new AbsQueueTaskHelper();
    protected final String TAG;
    private int alreadyFinishCount;
    private boolean isFinish;
    private boolean isTaskRunning;
    private OnTaskActivateListener onTaskActivateListener;
    private LinkedBlockingQueue<T> queue;
    private long startTime;

    /* renamed from: com.mh.webappStart.util.queue.AbsQueueTaskHelper$OnTaskActivateListener */
    public interface OnTaskActivateListener<T> {
        void onTaskActivate(T t);
    }

    protected AbsQueueTaskHelper() {
        this.TAG = getClass().getSimpleName();
        this.isTaskRunning = false;
        this.alreadyFinishCount = 0;
        this.isFinish = true;
        this.queue = new LinkedBlockingQueue<>();
        this.isTaskRunning = false;
        this.alreadyFinishCount = 0;
        this.isFinish = true;
    }

    public static AbsQueueTaskHelper getInstance() {
        return instance;
    }

    public void init() {
        this.isTaskRunning = false;
        this.isFinish = false;
        this.queue.clear();
    }

    public void join(T t) {
        this.queue.offer(t);
    }

    public void activate() {
        activateTask();
    }

    public void next() {
        this.alreadyFinishCount++;
        this.isTaskRunning = false;
        activateTask();
    }

    private void activateTask() {
        if (this.isTaskRunning) {
            Logger.m1708d(this.TAG, "try to activateTask but there is a task running now");
        } else if (this.queue.size() > 0) {
            this.isFinish = false;
            T poll = this.queue.poll();
            if (this.onTaskActivateListener != null) {
                this.isTaskRunning = true;
                if (this.alreadyFinishCount == 0) {
                    this.startTime = System.currentTimeMillis();
                }
                this.onTaskActivateListener.onTaskActivate(poll);
            }
        } else {
            this.isFinish = true;
            Log.e(this.TAG, "队列为空");
        }
    }

    public void finish() {
        this.isFinish = true;
        this.queue.clear();
    }

    public void setOnTaskActivateListener(OnTaskActivateListener onTaskActivateListener2) {
        this.onTaskActivateListener = onTaskActivateListener2;
    }

    public int getQueueSize() {
        return this.queue.size();
    }

    public int getAlreadyFinishCount() {
        return this.alreadyFinishCount;
    }

    public long getUsedTimeMilliSeconds() {
        return System.currentTimeMillis() - this.startTime;
    }

    public boolean isFinish() {
        return this.isFinish;
    }
}
