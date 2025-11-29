package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.util.TempUtil;
import com.mh.webappStart.util.download.OkHttpDownloadUtil.DownloadListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.File;
import okhttp3.Response;

class DownloadTask$1 implements DownloadListener {
    final /* synthetic */ DownloadTask this$0;

    DownloadTask$1(DownloadTask downloadTask) {
        this.this$0 = downloadTask;
    }

    public void onResponse(Response response) {
        if (DownloadTask.access$000(this.this$0)) {
            DownloadTask.access$100(this.this$0).clear();
            response = response.headers();
            int size = response.size();
            DownloadTask.access$200(this.this$0).clear();
            for (int i = 0; i < size; i++) {
                String name = response.name(i);
                String str = response.get(name);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onResponse: headerName = ");
                stringBuilder.append(name);
                stringBuilder.append(",headerValue = ");
                stringBuilder.append(str);
                Log.e("DownloadTask", stringBuilder.toString());
                DownloadTask.access$200(this.this$0).put(name, str);
            }
            DownloadTask.access$100(this.this$0).put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, DownloadTask.access$200(this.this$0));
            DownloadTask.access$100(this.this$0).put("downloadID", DownloadTask.access$300(this.this$0).getDownloadID());
            response = DownloadTask.access$400(this.this$0);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(DownloadTask.access$300(this.this$0).getDownloadID());
            stringBuilder2.append(JsCallBackKeys.ON_HEADERS_RECEIVED);
            response.executeEvent(stringBuilder2.toString(), DownloadTask.access$100(this.this$0), null);
        }
    }

    public void onProgress(long j, long j2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onProgress: ,progress = ");
        float f = (((float) j) * 100.0f) / ((float) j2);
        stringBuilder.append(f);
        stringBuilder.append(",alreadyDownloadedSize = ");
        stringBuilder.append(j);
        stringBuilder.append(",fileTotalSize = ");
        stringBuilder.append(j2);
        stringBuilder.append(",downloadUrl = ");
        stringBuilder.append(DownloadTask.access$300(this.this$0).getUrl());
        stringBuilder.append(",downloadId = ");
        stringBuilder.append(DownloadTask.access$300(this.this$0).getDownloadID());
        Logger.i("DownloadTask", stringBuilder.toString());
        if (DownloadTask.access$500(this.this$0)) {
            DownloadTask.access$600(this.this$0).clear();
            DownloadTask.access$600(this.this$0).put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(Math.round(f)));
            DownloadTask.access$600(this.this$0).put("totalBytesWritten", Long.valueOf(j));
            DownloadTask.access$600(this.this$0).put("totalBytesExpectedToWrite", Long.valueOf(j2));
            DownloadTask.access$600(this.this$0).put("downloadID", DownloadTask.access$300(this.this$0).getDownloadID());
            j = DownloadTask.access$400(this.this$0);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(DownloadTask.access$300(this.this$0).getDownloadID());
            stringBuilder2.append(JsCallBackKeys.ON_PROGRESSUPDATE);
            j.executeEvent(stringBuilder2.toString(), DownloadTask.access$600(this.this$0), null);
        }
    }

    public void onSuccess(File file) {
        DownloadTaskObserver.getInstance().removeTask(this.this$0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onSuccess: ");
        stringBuilder.append(file.getAbsolutePath());
        Logger.i("DownloadTask", stringBuilder.toString());
        DownloadTask.access$700(this.this$0).clear();
        DownloadTask.access$700(this.this$0).put("tempFilePath", TempUtil.getWxTempPathFromLocalPath(DownloadTask.access$800(this.this$0), file.getAbsolutePath()));
        DownloadTask.access$700(this.this$0).put(TbsReaderView.KEY_FILE_PATH, DownloadTask.access$300(this.this$0).getFilePath());
        DownloadTask.access$700(this.this$0).put("statusCode", Integer.valueOf(200));
        file = DownloadTask.access$700(this.this$0);
        Boolean valueOf = Boolean.valueOf(true);
        file.put("success", valueOf);
        DownloadTask.access$700(this.this$0).put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        DownloadTask.access$700(this.this$0).put("downloadID", DownloadTask.access$300(this.this$0).getDownloadID());
        DownloadTask.access$900(this.this$0).response(DownloadTask.access$700(this.this$0));
    }

    public void onFailure(Exception exception) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onFailure: ");
        stringBuilder.append(exception.getMessage());
        Logger.i("DownloadTask", stringBuilder.toString());
        DownloadTask.access$1000(this.this$0, exception.getMessage());
    }
}
