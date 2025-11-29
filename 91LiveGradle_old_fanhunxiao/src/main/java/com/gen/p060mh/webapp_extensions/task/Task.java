package com.gen.p060mh.webapp_extensions.task;

import android.os.Handler;
import android.os.Message;

/* renamed from: com.gen.mh.webapp_extensions.task.Task */
public abstract class Task implements Runnable {
    String key;
    protected StateListener onStateListener;
    private STATE state = STATE.IDLE;

    /* renamed from: com.gen.mh.webapp_extensions.task.Task$STATE */
    public enum STATE {
        IDLE,
        PENDING,
        LOADING,
        FAILED,
        FINISHED,
        UNKNOWN
    }

    /* renamed from: com.gen.mh.webapp_extensions.task.Task$StateListener */
    public interface StateListener {
        void onComplete(int i, int i2);
    }

    public abstract void startTask();

    public Task(String str) {
        new Handler(this) {
            /* class com.gen.p060mh.webapp_extensions.task.Task.HandlerC15271 */

            public void handleMessage(Message message) {
                int i = message.what;
            }
        };
        this.key = str;
    }

    public void addEvent() {
        TaskDispatcher.getInstance().enqueue(this);
    }

    public void run() {
        start();
    }

    private void start() {
        STATE state2 = this.state;
        STATE state3 = STATE.LOADING;
        if (state2 != state3) {
            this.state = state3;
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
