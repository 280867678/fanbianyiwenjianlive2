package com.gen.mh.webapp_extensions.unity;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.listener.DownRemove;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.liulishuo.okdownload.SpeedCalculator;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.api.M3U8DloadListener.-CC;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.ArrayList;

public class DownloadItem extends Unity {
    private DownloadData content;
    private DownRemove downRemove;
    private Method getContent = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getContent  ");
            stringBuilder.append(objArr[0].toString());
            Logger.i("DDDDDD", stringBuilder.toString());
            methodCallback.run(DownloadItem.this.content.object2Map());
        }
    };
    private Method getProgress = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(Float.valueOf(((float) DownloadItem.this.m3U8DloaderTask.getmDloadTaskInfo().getDownPercent()) / 100.0f));
        }
    };
    private Method getState = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = DownloadItem.this;
            methodCallback.run(Integer.valueOf(objArr.checkState(objArr.m3U8DloaderTask.getmDloadTaskInfo().getDownState())));
        }
    };
    private Method getUrl = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getUrl  ");
            stringBuilder.append(objArr[0].toString());
            Logger.i("DDDDDD", stringBuilder.toString());
            methodCallback.run(DownloadItem.this.url);
        }
    };
    M3U8DloadListener listener = new M3U8DloadListener() {
        public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
            -CC.$default$dloadFileSize(this, dloadTaskInfo, j);
        }

        public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            dloadTaskInfo = new StringBuilder();
            dloadTaskInfo.append("m state ====== ");
            dloadTaskInfo.append(i);
            dloadTaskInfo.append("  c state ====== ");
            dloadTaskInfo.append(DownloadItem.this.checkState(i));
            Log.e("DDDDD", dloadTaskInfo.toString());
            DownloadItem.this.event(TransferTable.COLUMN_STATE, null, new Object[]{Integer.valueOf(DownloadItem.this.checkState(i))});
        }

        public void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
            DownloadItem.this.speedCalculator.downloading(j);
            dloadTaskInfo = new StringBuilder();
            dloadTaskInfo.append("m speed ====== ");
            dloadTaskInfo.append(str);
            dloadTaskInfo.append(" increaseBytes ===== ");
            dloadTaskInfo.append(j);
            dloadTaskInfo.append("   speedCalculator ==== ");
            dloadTaskInfo.append(DownloadItem.this.speedCalculator.getBytesPerSecondAndFlush());
            Log.e("DDDDD", dloadTaskInfo.toString());
            DownloadItem.this.event(TransferTable.COLUMN_SPEED, null, new Object[]{Long.toString(DownloadItem.this.speedCalculator.getBytesPerSecondAndFlush())});
        }

        public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            DownloadItem.this.event(NotificationCompat.CATEGORY_PROGRESS, null, new Object[]{Float.valueOf(((float) i) / 1120403456)});
        }
    };
    private M3U8DloaderTask m3U8DloaderTask;
    private Method pause = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            if (DownloadItem.this.m3U8DloaderTask != null) {
                DownloadItem.this.m3U8DloaderTask.pause();
            }
            methodCallback.run("success");
        }
    };
    private Method remove = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            if (DownloadItem.this.m3U8DloaderTask != null) {
                M3U8ParallelDloader.with().deleteTaskById(DownloadItem.this.m3U8DloaderTask.getId());
            }
            if (DownloadItem.this.downRemove != null) {
                DownloadItem.this.downRemove.downItemRemove(DownloadItem.this);
            }
            methodCallback.run("success");
        }
    };
    private Method resume = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            DownloadItem.this.start();
            methodCallback.run("success");
        }
    };
    private Method setUrl = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            DownloadItem.this.setUrl((String) ((ArrayList) objArr[0]).get(0));
            methodCallback.run("success");
        }
    };
    private SpeedCalculator speedCalculator;
    private String url;

    public int checkState(int i) {
        switch (i) {
            case 1:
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
            default:
                return 2;
        }
    }

    public DownloadItem() throws NoClassDefFoundError {
        registerMethod(PlayRecord.FLOW_TAG_PAUSE, this.pause);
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
                Logger.i("任务重复");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("addTaskState:");
            stringBuilder.append(addTask);
            stringBuilder.append(" dloadTaskInfo:");
            stringBuilder.append(this.m3U8DloaderTask.getmDloadTaskInfo().toString());
            Logger.i("Download", stringBuilder.toString());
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
