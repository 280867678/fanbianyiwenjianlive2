package com.seven.movie.cachemovie.app.service;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.FileUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.api.TaskStateConvert;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.common.utils.SaveVideoUtils;
import com.seven.movie.commonres.utils.DownTaskUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.service.DownloadTaskListener;
import com.seven.movie.commonservice.cache.service.PermissionCheckInterface;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.player.PlayerManager;
import com.video.editor.MovieCallback;
import com.video.editor.VideoHandler;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Route(name = "缓存服务", path = RouterHub.CacheComponent.CACHE_SERVICE)
/* loaded from: classes9.dex */
public class CacheServiceImpl extends HBizService implements CacheService {
    private String deleteCancelFile = "";

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public void initScanMovie() {
        CacheMovieManager.getInstance().init(AppManager.getAppManager().getApp(), Values.getInstance().getMovieCachePath());
        CacheMovieManager.getInstance().loadFile();
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public int getDownStateByVideoId(int i) {
        M3U8DloaderTask downTaskByVideoId = DownTaskUtil.getDownTaskByVideoId(i);
        if (downTaskByVideoId != null) {
            return downTaskByVideoId.getmDloadTaskInfo().getDownState();
        }
        return -1;
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public boolean addDownTask(DownloadData downloadData, final DownloadTaskListener downloadTaskListener) {
        M3U8DloaderTask builder = M3U8DloaderTask.toBuilder(downloadData.getVideoUrl()).setMovieInfo(downloadData).setM3U8DloadListener(new M3U8DloadListener() { // from class: com.seven.movie.cachemovie.app.service.CacheServiceImpl.1
            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                M3U8DloadListener.CC.$default$dloadFileSize(this, dloadTaskInfo, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                M3U8DloadListener.CC.$default$progress(this, dloadTaskInfo, i);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
                M3U8DloadListener.CC.$default$speed(this, dloadTaskInfo, str, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (i == 7 || i == 13) {
                    downloadTaskListener.taskStateChange(dloadTaskInfo, i);
                }
            }
        }).builder();
        int addTask = M3U8ParallelDloader.with().addTask(builder);
        if (addTask != 1) {
            ToastUtils.showShort(TaskStateConvert.stateToAddTask(addTask));
        } else {
            CacheMovieManager.getInstance().addFServiceListener(builder);
        }
        return addTask == 1;
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public boolean addDownTask(DownloadData downloadData, String str, final DownloadTaskListener downloadTaskListener) {
        M3U8DloaderTask builder = M3U8DloaderTask.toBuilder(downloadData.getVideoUrl()).setOriginUrl(str).setMovieInfo(downloadData).setM3U8DloadListener(new M3U8DloadListener() { // from class: com.seven.movie.cachemovie.app.service.CacheServiceImpl.2
            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                M3U8DloadListener.CC.$default$dloadFileSize(this, dloadTaskInfo, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                M3U8DloadListener.CC.$default$progress(this, dloadTaskInfo, i);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str2, long j) {
                M3U8DloadListener.CC.$default$speed(this, dloadTaskInfo, str2, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (i == 7 || i == 13) {
                    downloadTaskListener.taskStateChange(dloadTaskInfo, i);
                }
            }
        }).builder();
        int addTask = M3U8ParallelDloader.with().addTask(builder);
        if (addTask != 1) {
            ToastUtils.showShort(TaskStateConvert.stateToAddTask(addTask));
        } else {
            CacheMovieManager.getInstance().addFServiceListener(builder);
        }
        return addTask == 1;
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public void addDownTaskCheck(final int i, final PermissionCheckInterface permissionCheckInterface) {
        PermissionUtil.externalStorage(AppManager.getAppManager().getTopActivity(), new PermissionUtil.RequestPermission() { // from class: com.seven.movie.cachemovie.app.service.CacheServiceImpl.3
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                if (M3U8ParallelDloader.with().getScanLocalTaskState() == 3) {
                    M3U8DloaderTask downTaskByVideoId = DownTaskUtil.getDownTaskByVideoId(i);
                    if (downTaskByVideoId != null) {
                        PlayerManager.getInstance().onRelease();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("type", downTaskByVideoId != null && downTaskByVideoId.getmDloadTaskInfo().getDownState() == 7);
                        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_MY_CACHE, bundle);
                        return;
                    }
                    permissionCheckInterface.permissionSuccess();
                    return;
                }
                ToastUtils.showShort("缓存数据加载中，请稍后重试");
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                ToastUtils.showShort("请开启存储权限");
            }
        });
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public void setWatchSize(String str, int i) {
        M3U8DloaderTask queryTaskById = M3U8ParallelDloader.with().parallelQueueHelper().queryTaskById(str);
        if (queryTaskById != null) {
            DloadTaskInfo dloadTaskInfo = queryTaskById.getmDloadTaskInfo();
            DownloadData downloadData = (DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo();
            if (((i * 100) / 1000) / downloadData.getVideoDuration() >= 99) {
                i = -1;
            }
            downloadData.setWatchSize(i);
            queryTaskById.dloadTaskHelper().writeMovieInfoSDCard(dloadTaskInfo);
        }
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public String getNextCompleteTaskId(int i, int i2) {
        List<M3U8DloaderTask> completeTasksByVideoInfoId = DownTaskUtil.getCompleteTasksByVideoInfoId(i);
        Collections.sort(completeTasksByVideoInfoId, new Comparator<M3U8DloaderTask>() { // from class: com.seven.movie.cachemovie.app.service.CacheServiceImpl.4
            public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                return ((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getSortNum() - ((DownloadData) m3U8DloaderTask2.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getSortNum();
            }
        });
        for (M3U8DloaderTask m3U8DloaderTask : completeTasksByVideoInfoId) {
            if (((DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo()).getSortNum() > i2) {
                return m3U8DloaderTask.getId();
            }
        }
        return "";
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public DownloadData getDataByTaskId(String str) {
        M3U8DloaderTask queryTaskById = M3U8ParallelDloader.with().parallelQueueHelper().queryTaskById(str);
        if (queryTaskById != null) {
            return (DownloadData) queryTaskById.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo();
        }
        return null;
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public void concatCipherMovie(String str, String str2, final EncodeVideoListener encodeVideoListener) {
        new VideoHandler().m3u8ToMp4(str, str2 + ".mp4", true, new MovieCallback() { // from class: com.seven.movie.cachemovie.app.service.CacheServiceImpl.5
            @Override // com.video.editor.MovieCallback
            public void onProgress(int i) {
            }

            @Override // com.video.editor.MovieCallback
            public void onError(int i, String str3) {
                EncodeVideoListener encodeVideoListener2;
                Log.i("HHHH", "errorCode:" + str3);
                if (i != 9 && (encodeVideoListener2 = encodeVideoListener) != null) {
                    encodeVideoListener2.onError(CacheServiceImpl.this.getM3u8ToMp4ErrorMsg(i));
                }
            }

            @Override // com.video.editor.MovieCallback
            public void onSuccess(String str3) {
                Log.i("HHHH", "moviePath:" + str3);
                CacheServiceImpl.this.save2Video(str3, encodeVideoListener);
            }
        });
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public void concatCipherNoAblumMovie(String str, final String str2, final EncodeVideoListener encodeVideoListener) {
        String str3 = VideoPathUtils.getVideoOrImageName(str2) + ".mp4";
        this.deleteCancelFile = str3;
        new VideoHandler().m3u8ToMp4(str, str3, SaveVideoUtils.getRootPath(), true, new MovieCallback() { // from class: com.seven.movie.cachemovie.app.service.CacheServiceImpl.6
            @Override // com.video.editor.MovieCallback
            public void onError(int i, String str4) {
                EncodeVideoListener encodeVideoListener2;
                if (i != 9 && (encodeVideoListener2 = encodeVideoListener) != null) {
                    encodeVideoListener2.onError(CacheServiceImpl.this.getM3u8ToMp4ErrorMsg(i));
                }
            }

            @Override // com.video.editor.MovieCallback
            public void onSuccess(String str4) {
                File file;
                String str5;
                String str6 = str2 + ".mp4";
                boolean rename = FileUtils.rename(new File(str4), str6);
                if (rename) {
                    str5 = file.getParent() + File.separator + str6;
                } else {
                    str5 = str4;
                }
                SaveVideoUtils.scanMediaFile(AppManager.getAppManager().getTopActivity(), str5);
                EncodeVideoListener encodeVideoListener2 = encodeVideoListener;
                if (encodeVideoListener2 != null) {
                    if (rename) {
                        str4 = str5;
                    }
                    encodeVideoListener2.onSuccess(str4);
                }
            }

            @Override // com.video.editor.MovieCallback
            public void onProgress(int i) {
                EncodeVideoListener encodeVideoListener2 = encodeVideoListener;
                if (encodeVideoListener2 != null) {
                    encodeVideoListener2.onProgress(i);
                }
            }
        });
    }

    public String getM3u8ToMp4ErrorMsg(int i) {
        String str = "合并错误 code = " + i;
        switch (i) {
            case 0:
                return "ffmpeg 执行错误 code = " + i;
            case 1:
                return "影片不存在 code = " + i;
            case 2:
                return "合并文件错误 code = " + i;
            case 3:
                return "剪切视频的时间输入错误 code = " + i;
            case 4:
                return "视频文件不完整 code = " + i;
            case 5:
                return "缺少m3u8文件 code = " + i;
            case 6:
                return "加密秘钥文件不正确 code = " + i;
            case 7:
                return "ts文件不完整 code = " + i;
            case 8:
                return "视频输出目录不存在 code = " + i;
            default:
                return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save2Video(String str, EncodeVideoListener encodeVideoListener) {
        ToastUtils.showShort(SaveVideoUtils.saveFileToAlbum(AppManager.getAppManager().getTopActivity(), str) ? "下载完成, 请到系统相册查看" : "文件存储失败");
        if (encodeVideoListener != null) {
            encodeVideoListener.onSuccess(str);
        }
    }

    @Override // com.seven.movie.commonservice.cache.service.CacheService
    public void deleteCancelFile() {
        if (!TextUtils.isEmpty(this.deleteCancelFile)) {
            FileUtils.delete(SaveVideoUtils.getRootPath() + File.separator + this.deleteCancelFile);
        }
    }
}
