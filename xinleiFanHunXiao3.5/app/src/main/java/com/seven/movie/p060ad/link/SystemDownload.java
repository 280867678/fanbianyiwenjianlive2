package com.seven.movie.p060ad.link;

import android.app.DownloadManager;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import com.common.use.util.ToastUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.seven.movie.ad.link.SystemDownload */
/* loaded from: classes8.dex */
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
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setTitle(str2);
        request.setDescription(str3);
        request.setMimeType("application/vnd.android.package-archive");
        request.setNotificationVisibility(1);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str.substring(str.lastIndexOf("/") + 1, str.length()));
        this.downMap.put(str, Long.valueOf(this.downloadManager.enqueue(request)));
        ToastUtils.showShort("已加入下载管理列表中");
    }

    public void download(String str, String str2, String str3) {
        String substring = str.substring(str.lastIndexOf("/") + 1, str.length());
        File file = new File(Environment.getExternalStorageDirectory() + "/" + Environment.DIRECTORY_DOWNLOADS, substring);
        long downloadId = getDownloadId(str);
        if (downloadId != -1) {
            int downloadStatus = getDownloadStatus(downloadId);
            if (downloadStatus == 8) {
                if (getDownloadUri(downloadId) == null) {
                    downloadApk(str, str2, str3);
                } else if (file.exists()) {
                    this.receiver.installApk(this.mContext, downloadId);
                } else {
                    this.downloadManager.remove(downloadId);
                    if (this.downMap.containsKey(str)) {
                        this.downMap.remove(str);
                    }
                    downloadApk(str, str2, str3);
                }
            } else if (downloadStatus == 16) {
                downloadApk(str, str2, str3);
            } else {
                ToastUtils.showShort("已在下载管理列表中");
            }
        } else {
            if (file.exists() && file.isFile()) {
                file.delete();
            }
            downloadApk(str, str2, str3);
        }
    }

    public long getDownloadId(String str) {
        if (this.downMap.containsKey(str)) {
            return this.downMap.get(str).longValue();
        }
        return -1L;
    }

    public Uri getDownloadUri(long j) {
        return this.downloadManager.getUriForDownloadedFile(j);
    }

    public int getDownloadStatus(long j) {
        Cursor query = this.downloadManager.query(new DownloadManager.Query().setFilterById(j));
        if (query == null) {
            return -1;
        }
        try {
            if (query.moveToFirst()) {
                return query.getInt(query.getColumnIndexOrThrow("status"));
            }
            return -1;
        } finally {
            query.close();
        }
    }
}
