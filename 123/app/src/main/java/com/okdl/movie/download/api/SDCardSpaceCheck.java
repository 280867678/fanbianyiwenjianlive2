package com.okdl.movie.download.api;

import android.text.format.Formatter;
import android.util.Log;
import androidx.annotation.NonNull;
import com.common.use.util.FileUtils;
import com.common.use.util.SDCardUtils;
import com.common.use.util.ShellUtils;
import com.common.use.util.TimerHandler;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class SDCardSpaceCheck {
    private long availableSize;
    private boolean isStart;
    private long totalSize;
    private long usedSize;
    private long alarmSize = 1073741824;
    private Integer intervalMillisCheckDisk = 3600000;
    private boolean sdcardIsFull = false;
    private TimerHandler mTimerHandler = new TimerHandler(Integer.MAX_VALUE, this.intervalMillisCheckDisk.intValue());
    List<ICheckSDCardListener> checkSDCardListeners = new ArrayList();

    /* loaded from: classes7.dex */
    public interface ICheckSDCardListener {

        /* renamed from: com.okdl.movie.download.api.SDCardSpaceCheck$ICheckSDCardListener$-CC  reason: invalid class name */
        /* loaded from: classes7.dex */
        public final /* synthetic */ class CC {
            public static void $default$checkUsedSize(ICheckSDCardListener iCheckSDCardListener, String str, String str2) {
            }
        }

        void checkSize(long j, String str);

        void checkUsedSize(String str, String str2);

        void sdcardIsFull();
    }

    public SDCardSpaceCheck() {
        runCheck();
    }

    public void check() {
        if (!this.isStart) {
            this.isStart = true;
            this.mTimerHandler.startTime(1000);
        }
    }

    public void uncheck() {
        this.isStart = false;
        this.mTimerHandler.cancelTime();
    }

    private void runCheck() {
        this.mTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.okdl.movie.download.api.SDCardSpaceCheck.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public /* synthetic */ void autoFinish() {
                TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                new Thread() { // from class: com.okdl.movie.download.api.SDCardSpaceCheck.1.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        super.run();
                        SDCardSpaceCheck.this.checkAllTaskSpace();
                    }
                }.start();
            }
        });
    }

    public void checkAllTaskSpace() {
        long availableSize = getAvailableSize();
        if (availableSize <= this.alarmSize) {
            for (ICheckSDCardListener iCheckSDCardListener : this.checkSDCardListeners) {
                iCheckSDCardListener.sdcardIsFull();
            }
            this.sdcardIsFull = true;
            cancelAllProcessDloadTask();
            return;
        }
        String formatFileSize = Formatter.formatFileSize(OkDownloadProvider.getBaseContext(), availableSize);
        String usedSizeStr = getUsedSizeStr();
        String totalSizeStr = getTotalSizeStr();
        for (ICheckSDCardListener iCheckSDCardListener2 : this.checkSDCardListeners) {
            iCheckSDCardListener2.checkSize(this.availableSize, formatFileSize);
            iCheckSDCardListener2.checkUsedSize(usedSizeStr, totalSizeStr);
        }
        this.sdcardIsFull = false;
    }

    public void cancelAllProcessDloadTask() {
        List<M3U8DloaderTask> queryAllSortTask = M3U8ParallelDloader.with().parallelQueueHelper().queryAllSortTask();
        if (!(queryAllSortTask == null || queryAllSortTask.size() == 0)) {
            for (M3U8DloaderTask m3U8DloaderTask : queryAllSortTask) {
                int downState = m3U8DloaderTask.getmDloadTaskInfo().getDownState();
                if (downState == 3 || downState == 2) {
                    m3U8DloaderTask.pause();
                    m3U8DloaderTask.changeTaskState(11);
                }
            }
        }
    }

    public void scanUsedSpace(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = ShellUtils.execCmd("du -s " + str, false).successMsg;
        long currentTimeMillis2 = System.currentTimeMillis();
        Log.i("DDDD", "scanUsedSpace check:" + (currentTimeMillis2 - currentTimeMillis) + ", msg:" + str2);
    }

    public long getTotalSize() {
        if (this.totalSize == 0) {
            this.totalSize = SDCardUtils.getSDTotalSize();
        }
        return this.totalSize;
    }

    public String getTotalSizeStr() {
        return Formatter.formatShortFileSize(OkDownloadProvider.getBaseContext(), getAvailableSize());
    }

    public long getAvailableSize() {
        this.availableSize = SDCardUtils.getSDAvailableSize();
        return this.availableSize;
    }

    public String getAvailableSizeStr() {
        return Formatter.formatShortFileSize(OkDownloadProvider.getBaseContext(), getAvailableSize());
    }

    public long getUsedSize() {
        this.usedSize = FileUtils.getDirLength(M3U8ParallelDloader.with().getRootPath());
        if (this.usedSize < 0) {
            this.usedSize = 0L;
        }
        return this.usedSize;
    }

    public long localUseSize() {
        return this.usedSize;
    }

    public String formatSize(long j) {
        return Formatter.formatShortFileSize(OkDownloadProvider.getBaseContext(), j);
    }

    public String getUsedSizeStr() {
        return Formatter.formatShortFileSize(OkDownloadProvider.getBaseContext(), getUsedSize());
    }

    public long getAlarmSize() {
        return this.alarmSize;
    }

    public void setAlarmSize(long j) {
        this.alarmSize = j;
    }

    public boolean curSDCardFullAlarm() {
        if (getAvailableSize() <= this.alarmSize) {
            this.sdcardIsFull = true;
        } else {
            this.sdcardIsFull = false;
        }
        return this.sdcardIsFull;
    }

    public boolean isSdcardIsFull() {
        return this.sdcardIsFull;
    }

    public void setIntervalMillisCheckDisk(Integer num) {
        this.intervalMillisCheckDisk = num;
    }

    public void addCheckSDCardListener(@NonNull ICheckSDCardListener iCheckSDCardListener) {
        if (iCheckSDCardListener != null) {
            this.checkSDCardListeners.add(iCheckSDCardListener);
        }
    }

    public void removieCheckSDCardListener(@NonNull ICheckSDCardListener iCheckSDCardListener) {
        if (iCheckSDCardListener != null) {
            this.checkSDCardListeners.remove(iCheckSDCardListener);
        }
    }
}
