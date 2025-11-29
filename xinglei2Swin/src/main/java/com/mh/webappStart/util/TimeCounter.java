package com.mh.webappStart.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.gen.mh.webapps.utils.Logger;

public class TimeCounter {
    private final int MSG_TYPE_RECORD_PAUSE;
    private final int MSG_TYPE_RECORD_RESET;
    private final int MSG_TYPE_RECORD_START;
    private long delayTime;
    private boolean isWorking;
    private int passedCount;
    private final Handler recordTimeHandler;
    private final Runnable recordTimeTask;
    private TimeCallBack timeCallBack;

    public interface TimeCallBack {
        void onTime(int i, long j);
    }

    public TimeCounter() {
        this.MSG_TYPE_RECORD_START = 0;
        this.MSG_TYPE_RECORD_PAUSE = 1;
        this.MSG_TYPE_RECORD_RESET = 2;
        this.delayTime = 1000;
        this.isWorking = false;
        this.recordTimeTask = new Runnable() {
            public void run() {
                TimeCounter.this.passedCount = TimeCounter.this.passedCount + 1;
                if (TimeCounter.this.timeCallBack != null) {
                    TimeCounter.this.timeCallBack.onTime(TimeCounter.this.passedCount, TimeCounter.this.delayTime);
                }
                if (TimeCounter.this.isWorking) {
                    TimeCounter.this.recordTimeHandler.sendEmptyMessage(0);
                }
            }
        };
        this.recordTimeHandler = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message message) {
                message = message.what;
                if (message == null) {
                    TimeCounter.this.recordTimeHandler.postDelayed(TimeCounter.this.recordTimeTask, TimeCounter.this.delayTime);
                } else if (message == 1) {
                    TimeCounter.this.recordTimeHandler.removeMessages(0);
                } else if (message == 2) {
                    TimeCounter.this.passedCount = 0;
                    TimeCounter.this.recordTimeHandler.removeCallbacks(TimeCounter.this.recordTimeTask);
                    TimeCounter.this.recordTimeHandler.removeMessages(0);
                }
            }
        };
        this.passedCount = 0;
        this.isWorking = false;
    }

    public void startCount() {
        Logger.i("TimeCounter", "startCount: ");
        startCount(true);
    }

    public void startCount(boolean z) {
        this.isWorking = true;
        if (z) {
            this.passedCount = 0;
        }
        this.recordTimeHandler.sendEmptyMessage(0);
    }

    public void setTimeCallBack(TimeCallBack timeCallBack) {
        this.timeCallBack = timeCallBack;
    }

    public void stop() {
        Logger.i("TimeCounter", "stop");
        this.recordTimeHandler.removeCallbacksAndMessages(null);
        this.isWorking = false;
    }

    public void setDelayTime(long j) {
        this.delayTime = j;
    }
}
