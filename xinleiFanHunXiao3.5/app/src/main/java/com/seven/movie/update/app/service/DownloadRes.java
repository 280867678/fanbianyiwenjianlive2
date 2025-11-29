package com.seven.movie.update.app.service;

import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.update.mvp.model.listener.UpdateHttpManger;
import com.vector.update_app.UpdateAppBean;
import com.vector.update_app.UpdateAppManager;
import com.vector.update_app.service.DownloadService;
import java.io.File;
import timber.log.Timber;

/* loaded from: classes5.dex */
public class DownloadRes {
    public static final int DOWNLOAD_TYPE_MAIN_APK = 4;
    public static final int DOWNLOAD_TYPE_MAIN_LIB = 3;
    public static final int DOWNLOAD_TYPE_SPLASH_APK = 2;
    public static final int DOWNLOAD_TYPE_SPLASH_LIB = 1;
    private String downloadPath;
    private int downloadType;
    private String fileName;
    private String resMd5;
    private String resUrl;
    private String resVersion;

    /* loaded from: classes5.dex */
    public interface DownloadCallback {
        void onError(String str);

        void onFinish(File file);

        void onProgress(int i);

        void onStart();
    }

    public DownloadRes(String str, String str2, String str3, String str4, String str5) {
        this.resUrl = str;
        this.downloadPath = str2;
        this.resVersion = str3;
        this.resMd5 = str4;
        this.fileName = str5;
    }

    public DownloadRes(String str, String str2, String str3, String str4, String str5, int i) {
        this.resUrl = str;
        this.downloadPath = str2;
        this.resVersion = str3;
        this.resMd5 = str4;
        this.fileName = str5;
        this.downloadType = i;
    }

    public void download(final DownloadCallback downloadCallback) {
        UpdateAppBean updateAppBean = new UpdateAppBean();
        updateAppBean.setApkFileUrl(this.resUrl);
        updateAppBean.setNewVersion(this.resVersion);
        updateAppBean.setTargetPath(this.downloadPath);
        updateAppBean.setFileName(this.fileName);
        updateAppBean.setHttpManager(new UpdateHttpManger());
        UpdateAppManager.download(AppManager.getAppManager().getTopActivity(), updateAppBean, new DownloadService.DownloadCallback() { // from class: com.seven.movie.update.app.service.DownloadRes.1
            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public boolean onInstallAppAndAppOnForeground(File file) {
                return false;
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void setMax(long j) {
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void onStart() {
                Timber.tag("ResDownload").mo18i("onStart", new Object[0]);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onStart();
                }
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void onProgress(float f, long j) {
                int i = (int) ((f * 100.0f) / ((float) j));
                Timber.Tree tag = Timber.tag("ResDownload");
                tag.mo18i("onProgress:" + i, new Object[0]);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onProgress(i);
                }
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public boolean onFinish(File file) {
                if (DownloadRes.this.checkCompleteFile(file)) {
                    Timber.Tree tag = Timber.tag("ResDownload");
                    tag.mo18i("onFinish, check file complete is ok ! path:" + file.getAbsolutePath(), new Object[0]);
                    DownloadCallback downloadCallback2 = downloadCallback;
                    if (downloadCallback2 != null) {
                        downloadCallback2.onFinish(file);
                    }
                } else {
                    Timber.Tree tag2 = Timber.tag("ResDownload");
                    tag2.mo18i("onFinish, check file not complete. server md5:" + DownloadRes.this.resMd5 + ",path:" + file.getAbsolutePath(), new Object[0]);
                    FileUtils.delete(file);
                    DownloadCallback downloadCallback3 = downloadCallback;
                    if (downloadCallback3 != null) {
                        downloadCallback3.onError("下载重试");
                    }
                }
                return false;
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void onError(String str) {
                Timber.Tree tag = Timber.tag("ResDownload");
                tag.mo18i("onError:" + str, new Object[0]);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.onError(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkCompleteFile(File file) {
        if (!FileUtils.isFileExists(file)) {
            return false;
        }
        return StringUtils.isNotEmpty(this.resMd5) && this.resMd5.trim().equalsIgnoreCase(FileUtils.getFileMD5ToString(file));
    }
}
