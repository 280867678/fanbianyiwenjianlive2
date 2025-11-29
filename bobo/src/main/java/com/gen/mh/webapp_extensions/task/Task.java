package com.gen.mh.webapp_extensions.task;

import android.os.Handler;
import android.os.Message;
import java.io.File;

public abstract class Task implements Runnable {
    private File downloadFile = null;
    private Handler handler = new Handler() {
        /* class com.gen.mh.webapp_extensions.task.Task.AnonymousClass1 */

        public void handleMessage(Message message) {
            int i = message.what;
        }
    };
    String key;
    protected StateListener onStateListener;
    private STATE state;

    public enum STATE {
        IDLE,
        PENDING,
        LOADING,
        FAILED,
        FINISHED,
        UNKNOWN
    }

    public interface StateListener {
        void onComplete(int i, int i2);
    }

    public abstract void startTask();

    public Task(String str) {
        this.key = str;
        this.state = STATE.IDLE;
    }

    public void addEvent() {
        TaskDispatcher.getInstance().enqueue(this);
    }

    public void run() {
        start();
    }

    private void start() {
        if (this.state != STATE.LOADING) {
            this.state = STATE.LOADING;
            startTask();
        }
    }

    public void finish() {
        this.state = STATE.FINISHED;
        TaskDispatcher.getInstance().finished(this);
    }

    public void setState(STATE state2) {
        this.state = state2;
    }

    public STATE getState() {
        return this.state;
    }

    public void setStateListener(StateListener stateListener) {
        this.onStateListener = stateListener;
    }

    public String toString() {
        return "Task{key=" + this.key + '}';
    }
}
