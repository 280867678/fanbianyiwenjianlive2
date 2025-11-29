package com.gen.mh.webapp_extensions.unity;

import android.support.annotation.NonNull;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.listener.DownRemove;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.hlw.movie.download.M3U8DloaderTask;
import com.hlw.movie.download.M3U8ParallelDloader;
import com.hlw.movie.download.api.M3U8DloadListener;
import com.hlw.movie.download.data.DloadTaskInfo;
import com.liulishuo.okdownload.SpeedCalculator;
import java.util.ArrayList;

public class DownloadItem extends Unity {
    private DownloadData content;
    private DownRemove downRemove;
    private Unity.Method getContent = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass7 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i("DDDDDD", "getContent  " + objArr[0].toString());
            methodCallback.run(DownloadItem.this.content.object2Map());
        }
    };
    private Unity.Method getProgress = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass4 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(Float.valueOf(((float) DownloadItem.this.m3U8DloaderTask.getmDloadTaskInfo().getDownPercent()) / 100.0f));
        }
    };
    private Unity.Method getState = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass5 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            DownloadItem downloadItem = DownloadItem.this;
            methodCallback.run(Integer.valueOf(downloadItem.checkState(downloadItem.m3U8DloaderTask.getmDloadTaskInfo().getDownState())));
        }
    };
    private Unity.Method getUrl = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass8 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i("DDDDDD", "getUrl  " + objArr[0].toString());
            methodCallback.run(DownloadItem.this.url);
        }
    };
    M3U8DloadListener listener = new M3U8DloadListener() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass9 */

        public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            Log.e("DDDDD", "m state ====== " + i + "  c state ====== " + DownloadItem.this.checkState(i));
            DownloadItem downloadItem = DownloadItem.this;
            downloadItem.event(TransferTable.COLUMN_STATE, null, Integer.valueOf(downloadItem.checkState(i)));
        }

        public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
            DownloadItem.this.speedCalculator.downloading(j);
            Log.e("DDDDD", "m speed ====== " + str + " increaseBytes ===== " + j + "   speedCalculator ==== " + DownloadItem.this.speedCalculator.getBytesPerSecondAndFlush());
            DownloadItem downloadItem = DownloadItem.this;
            downloadItem.event(TransferTable.COLUMN_SPEED, null, Long.toString(downloadItem.speedCalculator.getBytesPerSecondAndFlush()));
        }

        public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            DownloadItem.this.event(NotificationCompat.CATEGORY_PROGRESS, null, Float.valueOf(((float) i) / 100.0f));
        }
    };
    private M3U8DloaderTask m3U8DloaderTask;
    private Unity.Method pause = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (DownloadItem.this.m3U8DloaderTask != null) {
                DownloadItem.this.m3U8DloaderTask.pause();
            }
            methodCallback.run("success");
        }
    };
    private Unity.Method remove = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            if (DownloadItem.this.m3U8DloaderTask != null) {
                M3U8ParallelDloader.with().deleteTaskById(DownloadItem.this.m3U8DloaderTask.getId());
            }
            if (DownloadItem.this.downRemove != null) {
                DownloadItem.this.downRemove.downItemRemove(DownloadItem.this);
            }
            methodCallback.run("success");
        }
    };
    private Unity.Method resume = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass6 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            DownloadItem.this.start();
            methodCallback.run("success");
        }
    };
    private Unity.Method setUrl = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.DownloadItem.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            DownloadItem.this.setUrl((String) ((ArrayList) objArr[0]).get(0));
            methodCallback.run("success");
        }
    };
    private SpeedCalculator speedCalculator;
    private String url;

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
        registerMethod(ProductAction.ACTION_REMOVE, this.remove);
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

    public void setDownRemove(DownRemove downRemove2) {
        this.downRemove = downRemove2;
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
                Logger.i("任务重复");
            }
            Logger.i("Download", "addTaskState:" + addTask + " dloadTaskInfo:" + this.m3U8DloaderTask.getmDloadTaskInfo().toString());
        } catch (NoClassDefFoundError e) {
            e.printStackTrace();
        }
    }

    public void initWithInfo(M3U8DloaderTask m3U8DloaderTask2) throws NoClassDefFoundError {
        this.m3U8DloaderTask = m3U8DloaderTask2;
        this.m3U8DloaderTask.setM3U8DloadListener(this.listener);
        this.speedCalculator = new SpeedCalculator();
    }
}
