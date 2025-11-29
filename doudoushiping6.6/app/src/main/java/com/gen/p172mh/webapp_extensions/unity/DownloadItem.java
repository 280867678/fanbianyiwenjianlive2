package com.gen.p172mh.webapp_extensions.unity;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.NotificationCompat;
import android.util.Log;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapp_extensions.listener.DownRemove;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.hlw.movie.download.M3U8DloaderTask;
import com.hlw.movie.download.M3U8ParallelDloader;
import com.hlw.movie.download.api.M3U8DloadListener;
import com.hlw.movie.download.data.DloadTaskInfo;
import com.liulishuo.okdownload.SpeedCalculator;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;

/* renamed from: com.gen.mh.webapp_extensions.unity.DownloadItem */
/* loaded from: classes4.dex */
public class DownloadItem extends Unity {
    private DownloadData content;
    private DownRemove downRemove;
    private M3U8DloaderTask m3U8DloaderTask;
    private SpeedCalculator speedCalculator;
    private String url;
    private Unity.Method pause = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (DownloadItem.this.m3U8DloaderTask != null) {
                DownloadItem.this.m3U8DloaderTask.pause();
            }
            methodCallback.run(C16398a.f51290X);
        }
    };
    private Unity.Method remove = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (DownloadItem.this.m3U8DloaderTask != null) {
                M3U8ParallelDloader.with().deleteTaskById(DownloadItem.this.m3U8DloaderTask.getId());
            }
            if (DownloadItem.this.downRemove != null) {
                DownloadItem.this.downRemove.downItemRemove(DownloadItem.this);
            }
            methodCallback.run(C16398a.f51290X);
        }
    };
    private Unity.Method setUrl = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.3
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            DownloadItem.this.setUrl((String) ((ArrayList) objArr[0]).get(0));
            methodCallback.run(C16398a.f51290X);
        }
    };
    private Unity.Method getProgress = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.4
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(Float.valueOf(DownloadItem.this.m3U8DloaderTask.getmDloadTaskInfo().getDownPercent() / 100.0f));
        }
    };
    private Unity.Method getState = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.5
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            DownloadItem downloadItem = DownloadItem.this;
            methodCallback.run(Integer.valueOf(downloadItem.checkState(downloadItem.m3U8DloaderTask.getmDloadTaskInfo().getDownState())));
        }
    };
    private Unity.Method resume = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.6
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            DownloadItem.this.start();
            methodCallback.run(C16398a.f51290X);
        }
    };
    private Unity.Method getContent = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.7
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51440i("DDDDDD", "getContent  " + objArr[0].toString());
            methodCallback.run(DownloadItem.this.content.object2Map());
        }
    };
    private Unity.Method getUrl = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.8
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51440i("DDDDDD", "getUrl  " + objArr[0].toString());
            methodCallback.run(DownloadItem.this.url);
        }
    };
    M3U8DloadListener listener = new M3U8DloadListener() { // from class: com.gen.mh.webapp_extensions.unity.DownloadItem.9
        /* renamed from: a */
        public void m52127a(@AbstractC0208af DloadTaskInfo dloadTaskInfo, int i) {
            Log.e("DDDDD", "m state ====== " + i + "  c state ====== " + DownloadItem.this.checkState(i));
            DownloadItem downloadItem = DownloadItem.this;
            downloadItem.event(TransferTable.f7661e, null, Integer.valueOf(downloadItem.checkState(i)));
        }

        /* renamed from: a */
        public void m52126a(@AbstractC0208af DloadTaskInfo dloadTaskInfo, String str, long j) {
            DownloadItem.this.speedCalculator.downloading(j);
            Log.e("DDDDD", "m speed ====== " + str + " increaseBytes ===== " + j + "   speedCalculator ==== " + DownloadItem.this.speedCalculator.getBytesPerSecondAndFlush());
            DownloadItem downloadItem = DownloadItem.this;
            downloadItem.event(TransferTable.f7676t, null, Long.toString(downloadItem.speedCalculator.getBytesPerSecondAndFlush()));
        }

        /* renamed from: b */
        public void m52125b(@AbstractC0208af DloadTaskInfo dloadTaskInfo, int i) {
            DownloadItem.this.event(NotificationCompat.CATEGORY_PROGRESS, null, Float.valueOf(i / 100.0f));
        }
    };

    public int checkState(int i) {
        switch (i) {
            case 1:
            case 8:
            case 12:
            default:
                return 2;
            case 2:
                return 1;
            case 3:
                return 3;
            case 4:
                return 0;
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 14:
                return 5;
            case 7:
                return 4;
            case 13:
                return 6;
        }
    }

    public DownloadItem() throws NoClassDefFoundError {
        registerMethod("pause", this.pause);
        registerMethod("remove", this.remove);
        registerMethod("setUrl", this.setUrl);
        registerMethod("getProgress", this.getProgress);
        registerMethod("getState", this.getState);
        registerMethod("resume", this.resume);
        registerMethod("getContent", this.getContent);
        registerMethod("getUrl", this.getUrl);
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setContent(DownloadData downloadData) {
        this.content = downloadData;
    }

    public void setDownRemove(DownRemove downRemove) {
        this.downRemove = downRemove;
    }

    public String getUrl() {
        return this.url;
    }

    public M3U8DloaderTask getM3U8DloaderTask() {
        return this.m3U8DloaderTask;
    }

    public void start() {
        try {
            if (this.m3U8DloaderTask != null) {
                this.m3U8DloaderTask.restart();
                return;
            }
            this.m3U8DloaderTask = M3U8DloaderTask.toBuilder(this.url).setMovieInfo(this.content).setM3U8DloadListener(this.listener).builder();
            this.speedCalculator = new SpeedCalculator();
            int addTask = M3U8ParallelDloader.with().addTask(this.m3U8DloaderTask);
            if (addTask == 5) {
                this.m3U8DloaderTask = M3U8ParallelDloader.with().parallelQueueHelper().queryTaskById(this.m3U8DloaderTask.getId());
                Logger.m51441i("任务重复");
            }
            Logger.m51440i("Download", "addTaskState:" + addTask + " dloadTaskInfo:" + this.m3U8DloaderTask.getmDloadTaskInfo().toString());
        } catch (NoClassDefFoundError e) {
            e.printStackTrace();
        }
    }

    public void initWithInfo(M3U8DloaderTask m3U8DloaderTask) throws NoClassDefFoundError {
        this.m3U8DloaderTask = m3U8DloaderTask;
        this.m3U8DloaderTask.setM3U8DloadListener(this.listener);
        this.speedCalculator = new SpeedCalculator();
    }
}
