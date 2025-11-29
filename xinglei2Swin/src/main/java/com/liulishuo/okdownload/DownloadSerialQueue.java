package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.DownloadListener2;
import com.liulishuo.okdownload.core.listener.DownloadListenerBunch;
import com.liulishuo.okdownload.core.listener.DownloadListenerBunch$Builder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DownloadSerialQueue extends DownloadListener2 implements Runnable {
    static final int ID_INVALID = 0;
    private static final Executor SERIAL_EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload DynamicSerial", false));
    private static final String TAG = "DownloadSerialQueue";
    @NonNull
    DownloadListenerBunch listenerBunch;
    volatile boolean looping;
    volatile boolean paused;
    volatile DownloadTask runningTask;
    volatile boolean shutedDown;
    private final ArrayList<DownloadTask> taskList;

    public DownloadSerialQueue() {
        this(null);
    }

    DownloadSerialQueue(DownloadListener downloadListener, ArrayList<DownloadTask> arrayList) {
        this.shutedDown = false;
        this.looping = false;
        this.paused = false;
        this.listenerBunch = new DownloadListenerBunch$Builder().append(this).append(downloadListener).build();
        this.taskList = arrayList;
    }

    public DownloadSerialQueue(DownloadListener downloadListener) {
        this(downloadListener, new ArrayList());
    }

    public void setListener(DownloadListener downloadListener) {
        this.listenerBunch = new DownloadListenerBunch$Builder().append(this).append(downloadListener).build();
    }

    public synchronized void enqueue(DownloadTask downloadTask) {
        this.taskList.add(downloadTask);
        Collections.sort(this.taskList);
        if (this.paused == null && this.looping == null) {
            this.looping = true;
            startNewLooper();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void pause() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.paused;	 Catch:{ all -> 0x0041 }
        if (r0 == 0) goto L_0x0028;
    L_0x0005:
        r0 = "DownloadSerialQueue";
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0041 }
        r1.<init>();	 Catch:{ all -> 0x0041 }
        r2 = "require pause this queue(remain ";
        r1.append(r2);	 Catch:{ all -> 0x0041 }
        r2 = r3.taskList;	 Catch:{ all -> 0x0041 }
        r2 = r2.size();	 Catch:{ all -> 0x0041 }
        r1.append(r2);	 Catch:{ all -> 0x0041 }
        r2 = "), butit has already been paused";
        r1.append(r2);	 Catch:{ all -> 0x0041 }
        r1 = r1.toString();	 Catch:{ all -> 0x0041 }
        com.liulishuo.okdownload.core.Util.w(r0, r1);	 Catch:{ all -> 0x0041 }
        monitor-exit(r3);
        return;
    L_0x0028:
        r0 = 1;
        r3.paused = r0;	 Catch:{ all -> 0x0041 }
        r0 = r3.runningTask;	 Catch:{ all -> 0x0041 }
        if (r0 == 0) goto L_0x003f;
    L_0x002f:
        r0 = r3.runningTask;	 Catch:{ all -> 0x0041 }
        r0.cancel();	 Catch:{ all -> 0x0041 }
        r0 = r3.taskList;	 Catch:{ all -> 0x0041 }
        r1 = 0;
        r2 = r3.runningTask;	 Catch:{ all -> 0x0041 }
        r0.add(r1, r2);	 Catch:{ all -> 0x0041 }
        r0 = 0;
        r3.runningTask = r0;	 Catch:{ all -> 0x0041 }
    L_0x003f:
        monitor-exit(r3);
        return;
    L_0x0041:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.DownloadSerialQueue.pause():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void resume() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.paused;	 Catch:{ all -> 0x003f }
        if (r0 != 0) goto L_0x0028;
    L_0x0005:
        r0 = "DownloadSerialQueue";
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x003f }
        r1.<init>();	 Catch:{ all -> 0x003f }
        r2 = "require resume this queue(remain ";
        r1.append(r2);	 Catch:{ all -> 0x003f }
        r2 = r3.taskList;	 Catch:{ all -> 0x003f }
        r2 = r2.size();	 Catch:{ all -> 0x003f }
        r1.append(r2);	 Catch:{ all -> 0x003f }
        r2 = "), but it is still running";
        r1.append(r2);	 Catch:{ all -> 0x003f }
        r1 = r1.toString();	 Catch:{ all -> 0x003f }
        com.liulishuo.okdownload.core.Util.w(r0, r1);	 Catch:{ all -> 0x003f }
        monitor-exit(r3);
        return;
    L_0x0028:
        r0 = 0;
        r3.paused = r0;	 Catch:{ all -> 0x003f }
        r0 = r3.taskList;	 Catch:{ all -> 0x003f }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x003f }
        if (r0 != 0) goto L_0x003d;
    L_0x0033:
        r0 = r3.looping;	 Catch:{ all -> 0x003f }
        if (r0 != 0) goto L_0x003d;
    L_0x0037:
        r0 = 1;
        r3.looping = r0;	 Catch:{ all -> 0x003f }
        r3.startNewLooper();	 Catch:{ all -> 0x003f }
    L_0x003d:
        monitor-exit(r3);
        return;
    L_0x003f:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.DownloadSerialQueue.resume():void");
    }

    public int getWorkingTaskId() {
        return this.runningTask != null ? this.runningTask.getId() : 0;
    }

    public int getWaitingTaskCount() {
        return this.taskList.size();
    }

    public synchronized DownloadTask[] shutdown() {
        DownloadTask[] downloadTaskArr;
        this.shutedDown = true;
        if (this.runningTask != null) {
            this.runningTask.cancel();
        }
        downloadTaskArr = new DownloadTask[this.taskList.size()];
        this.taskList.toArray(downloadTaskArr);
        this.taskList.clear();
        return downloadTaskArr;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
        r2 = this;
    L_0x0000:
        r0 = r2.shutedDown;
        if (r0 != 0) goto L_0x002c;
    L_0x0004:
        monitor-enter(r2);
        r0 = r2.taskList;	 Catch:{ all -> 0x0029 }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x0029 }
        r1 = 0;
        if (r0 != 0) goto L_0x0022;
    L_0x000e:
        r0 = r2.paused;	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x0013;
    L_0x0012:
        goto L_0x0022;
    L_0x0013:
        r0 = r2.taskList;	 Catch:{ all -> 0x0029 }
        r0 = r0.remove(r1);	 Catch:{ all -> 0x0029 }
        r0 = (com.liulishuo.okdownload.DownloadTask) r0;	 Catch:{ all -> 0x0029 }
        monitor-exit(r2);	 Catch:{ all -> 0x0029 }
        r1 = r2.listenerBunch;
        r0.execute(r1);
        goto L_0x0000;
    L_0x0022:
        r0 = 0;
        r2.runningTask = r0;	 Catch:{ all -> 0x0029 }
        r2.looping = r1;	 Catch:{ all -> 0x0029 }
        monitor-exit(r2);	 Catch:{ all -> 0x0029 }
        goto L_0x002c;
    L_0x0029:
        r0 = move-exception;
        monitor-exit(r2);	 Catch:{ all -> 0x0029 }
        throw r0;
    L_0x002c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.DownloadSerialQueue.run():void");
    }

    void startNewLooper() {
        SERIAL_EXECUTOR.execute(this);
    }

    public void taskStart(@NonNull DownloadTask downloadTask) {
        this.runningTask = downloadTask;
    }

    public synchronized void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception) {
        if (endCause != EndCause.CANCELED && downloadTask == this.runningTask) {
            this.runningTask = null;
        }
    }
}
