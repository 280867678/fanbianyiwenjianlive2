package com.seven.movie.uploadfilm.app.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadManagerService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.uploadfilm.app.service.UploadVideoService;
import com.seven.movie.uploadfilm.mvp.model.data.UploadDataHelper;
import java.util.List;

@Route(name = "上传", path = RouterHub.UploadComponent.UPLOAD_SERVICE)
/* loaded from: classes6.dex */
public class UploadServiceImpl extends HBizService implements UploadService {
    UploadManagerService mUploadManagerService;
    private UploadVideoService mUploadVideoService;

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void startUploadVideo(final UploadTask uploadTask) {
        UploadVideoService.bindService(AppManager.getAppManager().getTopActivity().getApplicationContext(), new ServiceConnection() { // from class: com.seven.movie.uploadfilm.app.service.UploadServiceImpl.1
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                UploadServiceImpl.this.clearData();
                UploadServiceImpl.this.mUploadVideoService = ((UploadVideoService.UploadBind) iBinder).getService();
                UploadServiceImpl.this.mUploadVideoService.uploadVideo(uploadTask);
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void resetUpload(UploadTask uploadTask) {
        UploadVideoService uploadVideoService = this.mUploadVideoService;
        if (uploadVideoService != null) {
            uploadVideoService.uploadVideo(uploadTask);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void setListener(DownloadCallBack downloadCallBack) {
        UploadVideoService uploadVideoService = this.mUploadVideoService;
        if (uploadVideoService != null) {
            uploadVideoService.setListener(downloadCallBack);
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void setUploadTask(UploadTask uploadTask) {
        UploadDataHelper.setUploadData(uploadTask);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void deleteAllTask() {
        UploadDataHelper.deleteAllData();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public boolean isUploadTask() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        return uploadData == null || uploadData.size() == 0;
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public List<UploadTask> getUploadTask() {
        return UploadDataHelper.getUploadData();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public int getUploadTaskCount() {
        List<UploadTask> uploadData = UploadDataHelper.getUploadData();
        if (uploadData == null || uploadData.size() == 0) {
            return 0;
        }
        return uploadData.size();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void cancelUploadTask() {
        UploadVideoService uploadVideoService = this.mUploadVideoService;
        if (uploadVideoService != null) {
            uploadVideoService.cancelUploadTask();
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void removeCallBack() {
        UploadVideoService uploadVideoService = this.mUploadVideoService;
        if (uploadVideoService != null) {
            uploadVideoService.removeCallBack();
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadService
    public void clearData() {
        if (this.mUploadManagerService == null) {
            this.mUploadManagerService = (UploadManagerService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_MANAGER_SERVICE);
            this.mUploadManagerService.clearData();
        }
    }
}
