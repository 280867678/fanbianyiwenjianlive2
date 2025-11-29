package com.alibaba.android.alpha;

import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class ExecuteMonitor {
    private Map<String, Long> mExecuteTimeMap = new HashMap();
    private Handler mHandler;
    private long mProjectCostTime;
    private long mStartTime;

    public synchronized void record(String str, long j) {
        AlphaLog.m2511d(AlphaLog.GLOBAL_TAG, "AlphaTask-->Startup task %s cost time: %s ms, in thread: %s", str, Long.valueOf(j), Thread.currentThread().getName());
        if (j >= AlphaConfig.getWarmingTime()) {
            toastToWarn("AlphaTask %s run too long, cost time: %s", str, Long.valueOf(j));
        }
        this.mExecuteTimeMap.put(str, Long.valueOf(j));
    }

    public synchronized Map<String, Long> getExecuteTimeMap() {
        return this.mExecuteTimeMap;
    }

    public void recordProjectStart() {
        this.mStartTime = System.currentTimeMillis();
    }

    public void recordProjectFinish() {
        this.mProjectCostTime = System.currentTimeMillis() - this.mStartTime;
        AlphaLog.m2511d(AlphaLog.GLOBAL_TAG, "tm start up cost time: %s ms", Long.valueOf(this.mProjectCostTime));
    }

    public long getProjectCostTime() {
        return this.mProjectCostTime;
    }

    private void toastToWarn(final String str, final Object... objArr) {
        if (AlphaConfig.shouldShowToastToAlarm()) {
            getHandler().post(new Runnable() { // from class: com.alibaba.android.alpha.ExecuteMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    String str2;
                    Object[] objArr2 = objArr;
                    if (objArr2 == null) {
                        str2 = str;
                    } else {
                        str2 = String.format(str, objArr2);
                    }
                    Toast.makeText(AlphaConfig.getContext(), str2, 0).show();
                }
            });
        }
    }

    private Handler getHandler() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.getMainLooper());
        }
        return this.mHandler;
    }
}
