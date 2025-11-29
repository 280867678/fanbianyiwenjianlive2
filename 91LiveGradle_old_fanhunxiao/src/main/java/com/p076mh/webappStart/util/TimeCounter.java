package com.p076mh.webappStart.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.gen.p060mh.webapps.utils.Logger;

/* renamed from: com.mh.webappStart.util.TimeCounter */
public class TimeCounter {
    private long delayTime;
    private boolean isWorking;
    private int passedCount;
    private final Handler recordTimeHandler;
    private final Runnable recordTimeTask;
    private TimeCallBack timeCallBack;

    /* renamed from: com.mh.webappStart.util.TimeCounter$TimeCallBack */
    public interface TimeCallBack {
        void onTime(int i, long j);
    }

    static /* synthetic */ int access$008(TimeCounter timeCounter) {
        int i = timeCounter.passedCount;
        timeCounter.passedCount = i + 1;
        return i;
    }

    public TimeCounter() {
        this.delayTime = 1000;
        this.isWorking = false;
        this.recordTimeTask = new Runnable() {
            /* class com.p076mh.webappStart.util.TimeCounter.RunnableC23161 */

            public void run() {
                TimeCounter.access$008(TimeCounter.this);
                if (TimeCounter.this.timeCallBack != null) {
                    TimeCounter.this.timeCallBack.onTime(TimeCounter.this.passedCount, TimeCounter.this.delayTime);
                }
                if (TimeCounter.this.isWorking) {
                    TimeCounter.this.recordTimeHandler.sendEmptyMessage(0);
                }
            }
        };
        this.recordTimeHandler = new Handler(Looper.getMainLooper()) {
            /* class com.p076mh.webappStart.util.TimeCounter.HandlerC23172 */

            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    TimeCounter.this.recordTimeHandler.postDelayed(TimeCounter.this.recordTimeTask, TimeCounter.this.delayTime);
                } else if (i == 1) {
                    TimeCounter.this.recordTimeHandler.removeMessages(0);
                } else if (i == 2) {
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
        Logger.m1712i("TimeCounter", "startCount: ");
        startCount(true);
    }

    public void startCount(boolean z) {
        this.isWorking = true;
        if (z) {
            this.passedCount = 0;
        }
        this.recordTimeHandler.sendEmptyMessage(0);
    }

    public void setTimeCallBack(TimeCallBack timeCallBack2) {
        this.timeCallBack = timeCallBack2;
    }

    public void stop() {
        Logger.m1712i("TimeCounter", "stop");
        this.recordTimeHandler.removeCallbacksAndMessages(null);
        this.isWorking = false;
    }

    public void setDelayTime(long j) {
        this.delayTime = j;
    }
}
