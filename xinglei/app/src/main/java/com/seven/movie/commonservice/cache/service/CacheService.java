package com.seven.movie.commonservice.cache.service;

import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;

/* loaded from: classes10.dex */
public interface CacheService extends BizService {
    boolean addDownTask(DownloadData downloadData, DownloadTaskListener downloadTaskListener);

    boolean addDownTask(DownloadData downloadData, String str, DownloadTaskListener downloadTaskListener);

    void addDownTaskCheck(int i, PermissionCheckInterface permissionCheckInterface);

    void concatCipherMovie(String str, String str2, EncodeVideoListener encodeVideoListener);

    void concatCipherNoAblumMovie(String str, String str2, EncodeVideoListener encodeVideoListener);

    void deleteCancelFile();

    DownloadData getDataByTaskId(String str);

    int getDownStateByVideoId(int i);

    String getNextCompleteTaskId(int i, int i2);

    void initScanMovie();

    void setWatchSize(String str, int i);
}
