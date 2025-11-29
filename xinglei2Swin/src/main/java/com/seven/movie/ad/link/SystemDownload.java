package com.seven.movie.ad.link;

import android.app.DownloadManager;
import android.app.DownloadManager.Query;
import android.app.DownloadManager.Request;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Environment;
import com.common.use.util.ToastUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SystemDownload {
    public static SystemDownload systemDownload;
    public Map<String, Long> downMap = new HashMap();
    public DownloadManager downloadManager;
    public Context mContext;
    public SystemDownReceiver receiver;

    public static SystemDownload getSystemDownload() {
        if (systemDownload == null) {
            systemDownload = new SystemDownload();
        }
        return systemDownload;
    }

    public void setDownReceiver(Context context) {
        this.mContext = context;
        this.downloadManager = (DownloadManager) context.getSystemService("download");
        this.receiver = new SystemDownReceiver();
        context.registerReceiver(this.receiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
    }

    public boolean isDownloading(String str) {
        return this.downMap.containsKey(str);
    }

    public void downloadApk(String str, String str2, String str3) {
        Request request = new Request(Uri.parse(str));
        request.setTitle(str2);
        request.setDescription(str3);
        request.setMimeType("application/vnd.android.package-archive");
        request.setNotificationVisibility(1);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str.substring(str.lastIndexOf("/") + 1, str.length()));
        this.downMap.put(str, Long.valueOf(this.downloadManager.enqueue(request)));
        ToastUtils.showShort("已加入下载管理列表中");
    }

    public void download(String str, String str2, String str3) {
        String str4 = "/";
        String substring = str.substring(str.lastIndexOf(str4) + 1, str.length());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(str4);
        stringBuilder.append(Environment.DIRECTORY_DOWNLOADS);
        File file = new File(stringBuilder.toString(), substring);
        long downloadId = getDownloadId(str);
        if (downloadId != -1) {
            int downloadStatus = getDownloadStatus(downloadId);
            if (downloadStatus == 8) {
                if (getDownloadUri(downloadId) == null) {
                    downloadApk(str, str2, str3);
                    return;
                } else if (file.exists()) {
                    this.receiver.installApk(this.mContext, downloadId);
                    return;
                } else {
                    this.downloadManager.remove(new long[]{downloadId});
                    if (this.downMap.containsKey(str)) {
                        this.downMap.remove(str);
                    }
                    downloadApk(str, str2, str3);
                    return;
                }
            } else if (downloadStatus == 16) {
                downloadApk(str, str2, str3);
                return;
            } else {
                ToastUtils.showShort("已在下载管理列表中");
                return;
            }
        }
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        downloadApk(str, str2, str3);
    }

    public long getDownloadId(String str) {
        return this.downMap.containsKey(str) ? ((Long) this.downMap.get(str)).longValue() : -1;
    }

    public Uri getDownloadUri(long j) {
        return this.downloadManager.getUriForDownloadedFile(j);
    }

    public int getDownloadStatus(long j) {
        j = this.downloadManager.query(new Query().setFilterById(new long[]{j}));
        if (j != null) {
            try {
                if (j.moveToFirst()) {
                    int i = j.getInt(j.getColumnIndexOrThrow("status"));
                    return i;
                }
                j.close();
            } finally {
                j.close();
            }
        }
        return -1;
    }
}
