package com.seven.movie.uploadfilm.app.service;

import android.net.Uri;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.UploadCommunityUtils;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonres.utils.data.UploadTokenInfoUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadManagerService;
import com.seven.movie.uploadfilm.mvp.model.data.UploadDataUtils;
import com.seven.movie.uploadfilm.mvp.model.data.UploadManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;

@Route(name = "视频上传", path = RouterHub.UploadComponent.UPLOAD_MANAGER_SERVICE)
/* loaded from: classes5.dex */
public class UploadManagerServiceImpl extends HBizService implements UploadManagerService {
    @Override // com.seven.movie.commonservice.lvideo.service.UploadManagerService
    public void uploadVideo(String str, int i, int i2, DownloadCallBack downloadCallBack) {
        if (VideoPathUtils.isContent(str)) {
            str = FileUtil.getRealPathFromURI(AppManager.getAppManager().getTopActivity(), Uri.parse(str));
        }
        uploadVideo(str, UploadDataUtils.getUploadPath(str, i), i2, downloadCallBack);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadManagerService
    public void uploadVideo(final String str, final String str2, int i, final DownloadCallBack downloadCallBack) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (i == 101) {
            str7 = UploadTokenInfoUtils.getUploadConfig().getAccessKey();
            str6 = UploadTokenInfoUtils.getUploadConfig().getSecretKey();
            str5 = UploadTokenInfoUtils.getUploadConfig().getEndpoint();
            str4 = UploadTokenInfoUtils.getUploadConfig().getToken();
            str3 = UploadTokenInfoUtils.getUploadConfig().getBucket();
        } else if (i == 102 || i == 103) {
            str7 = UploadCommunityUtils.INSTANCE.getUploadConfig().getAccessKey();
            str6 = UploadCommunityUtils.INSTANCE.getUploadConfig().getSecretKey();
            str5 = UploadCommunityUtils.INSTANCE.getUploadConfig().getEndpoint();
            str4 = UploadCommunityUtils.INSTANCE.getUploadConfig().getToken();
            str3 = UploadCommunityUtils.INSTANCE.getUploadConfig().getBucket();
        } else if (i == 104 || i == 105 || i == 106) {
            str7 = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getAccessKey();
            str6 = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getSecretKey();
            str5 = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getEndpoint();
            str4 = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getToken();
            str3 = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig().getBucket();
        } else {
            str7 = "";
            str6 = str7;
            str5 = str6;
            str4 = str5;
            str3 = str4;
            UploadManager.INSTANCE.initUpLoad(str7, str6, str5, str4, str3);
            Observable.create(new ObservableOnSubscribe() { // from class: com.seven.movie.uploadfilm.app.service.-$$Lambda$UploadManagerServiceImpl$JRs2ovYy3QhqlSoR39pxCQRiZcs
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter observableEmitter) {
                    UploadManager.INSTANCE.exeUploadFile(str, str2, downloadCallBack);
                }
            }).subscribeOn(Schedulers.m107io()).subscribe();
        }
        UploadManager.INSTANCE.initUpLoad(str7, str6, str5, str4, str3);
        Observable.create(new ObservableOnSubscribe() { // from class: com.seven.movie.uploadfilm.app.service.-$$Lambda$UploadManagerServiceImpl$JRs2ovYy3QhqlSoR39pxCQRiZcs
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                UploadManager.INSTANCE.exeUploadFile(str, str2, downloadCallBack);
            }
        }).subscribeOn(Schedulers.m107io()).subscribe();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadManagerService
    public void cancelUpload() {
        UploadManager.INSTANCE.abort();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.UploadManagerService
    public void clearData() {
        UploadManager.INSTANCE.clearCacheUpload();
    }
}
