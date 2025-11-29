package com.seven.movie.uploadfilm.app.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadCommunityService;
import com.seven.movie.commonservice.lvideo.service.UploadManagerService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.lvideo.service.UploadVideoNewService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.uploadfilm.mvp.model.data.UploadDataHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class UploadVideoService extends Service implements DownloadCallBack {
    public static boolean isRunning = true;
    UploadCommunityService mUploadCommunityService;
    UploadManagerService mUploadManagerService;
    UploadVideoNewService mUploadService;
    private UploadBind mUploadBind = new UploadBind();
    List<DownloadCallBack> mDownloadCallBackList = new ArrayList();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.mUploadBind;
    }

    public static void bindService(Context context, ServiceConnection serviceConnection) {
        Intent intent = new Intent(context, UploadVideoService.class);
        context.startService(intent);
        context.bindService(intent, serviceConnection, 1);
        isRunning = true;
    }

    public void setListener(DownloadCallBack downloadCallBack) {
        this.mDownloadCallBackList.clear();
        this.mDownloadCallBackList.add(downloadCallBack);
        if (UploadDataHelper.getUploadData().size() != 0) {
            int fromType = UploadDataHelper.getUploadData().get(0).getFromType();
            if (fromType == 101) {
                this.mUploadService.setListener(this);
            } else if (fromType == 102 || fromType == 104 || fromType == 105 || fromType == 106) {
                this.mUploadCommunityService.setListener(this);
            }
        }
    }

    public void stop() {
        this.mDownloadCallBackList.clear();
        stopSelf();
        isRunning = false;
    }

    public void uploadVideo(UploadTask uploadTask) {
        if (uploadTask.getFromType() == 101) {
            if (this.mUploadService == null) {
                this.mUploadService = (UploadVideoNewService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_VIDEO_SERVICE);
            }
            this.mUploadService.uploadVideo(uploadTask);
        } else if (uploadTask.getFromType() == 102 || uploadTask.getFromType() == 104 || uploadTask.getFromType() == 105 || uploadTask.getFromType() == 106) {
            if (this.mUploadCommunityService == null) {
                this.mUploadCommunityService = (UploadCommunityService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_COMMUNITY_SERVICE);
            }
            this.mUploadCommunityService.uploadVideo(uploadTask);
        }
    }

    public void cancelUploadTask() {
        if (UploadDataHelper.getUploadData().size() == 0) {
            if (this.mUploadManagerService == null) {
                this.mUploadManagerService = (UploadManagerService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_MANAGER_SERVICE);
            }
            this.mUploadManagerService.cancelUpload();
            stop();
            return;
        }
        int fromType = UploadDataHelper.getUploadData().get(0).getFromType();
        if (fromType == 101) {
            this.mUploadService.cancelUploadTask();
        } else if (fromType == 102 || fromType == 104 || fromType == 105 || fromType == 106) {
            this.mUploadCommunityService.cancelUploadTask();
        }
        stop();
    }

    public void removeCallBack() {
        if (UploadDataHelper.getUploadData().size() != 0) {
            int fromType = UploadDataHelper.getUploadData().get(0).getFromType();
            if (fromType == 101) {
                this.mUploadService.removeCallBack();
            } else if (fromType == 102 || fromType == 104 || fromType == 105 || fromType == 106) {
                this.mUploadCommunityService.removeCallBack();
            }
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void success(String str) {
        if (isDownloadCallBack()) {
            getDownloadCallBack().success(str);
        }
        stop();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void onProgress(int i) {
        if (isDownloadCallBack()) {
            getDownloadCallBack().onProgress(i);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void onFail(String str) {
        if (isDownloadCallBack()) {
            getDownloadCallBack().onFail(str);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
    public void workOrdersuccess(UploadTask uploadTask) {
        if (isDownloadCallBack()) {
            getDownloadCallBack().workOrdersuccess(uploadTask);
        }
    }

    private boolean isDownloadCallBack() {
        return this.mDownloadCallBackList.size() > 0;
    }

    private DownloadCallBack getDownloadCallBack() {
        return this.mDownloadCallBackList.get(0);
    }

    /* loaded from: classes5.dex */
    public class UploadBind extends Binder {
        public UploadBind() {
        }

        public UploadVideoService getService() {
            return UploadVideoService.this;
        }
    }
}
