package com.seven.movie.lvideo.app.service;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.FileIOUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.okdl.movie.download.VideoDownTask;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.SaveVideoUtils;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.ShortVideoListener;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumBean;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.video.editor.VideoHandler;
import java.io.File;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@Route(name = "视频下载相册", path = RouterHub.LittleVideoComponent.LVIDEO_DOWNLOAD_MODEL_SERVICE)
/* loaded from: classes14.dex */
public class VideoDownloadServiceImpl extends HBizService implements VideoDownloadModelService {
    public static final int ERROR = 2;
    public static final int FILE_NO_EXISTS = 101;
    public static final int PROGRESS = 3;
    public static final int SUCCESS = 1;
    private ConcatVideo concatVideo;
    public VideoDownTask dTask;
    private M3U8DloadListener listener;
    private M3U8DloadListener m3U8DloadListener;
    private CacheService mCacheService;
    private PhotoAlbumBean.MapBean mData;
    private PhotoAlbumBean mPhotoAlbumBean;
    private int mVideoType;
    private PopupWindowService popupWindowService;
    ShortVideoListener shortVideoListener;
    private long totalSize;
    private String headHorizontalPath = "";
    private String headVerticalPath = "";
    private String tailHorizontalPath = "";
    private String tailVerticalPath = "";
    private String moviePath = "";
    private String movieName = "";
    private String shortMoviePath = "";
    private boolean isDownload = false;
    private boolean isDownloadHead = true;
    private int fromStatus = 0;
    private String videoId = "";
    private Handler handler = new Handler() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull @NotNull Message message) {
            VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
            ShortVideoListener shortVideoListener = videoDownloadServiceImpl.shortVideoListener;
            if (shortVideoListener != null) {
                int i = message.what;
                if (i == 1) {
                    if (videoDownloadServiceImpl.isDownload) {
                        ToastUtils.showShort("下载完成, 请到系统相册查看");
                    } else {
                        VideoDownloadServiceImpl.this.showSuccessDialog();
                    }
                    VideoDownloadServiceImpl.this.shortVideoListener.onSuccess((String) message.obj);
                } else if (i == 2) {
                    shortVideoListener.onError((String) message.obj);
                } else if (i == 3) {
                    shortVideoListener.onProgress(((Integer) message.obj).intValue());
                }
            }
        }
    };

    @Override // com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService
    public void downloadCachePhoneAlbum(String str, String str2, PhotoAlbumq photoAlbumq, long j, int i, ShortVideoListener shortVideoListener) {
        initUrl();
        this.videoId = NumberUtils.getMd5MovieId6(photoAlbumq.getVodId() + "");
        this.totalSize = j;
        this.isDownload = i == 2;
        this.isDownloadHead = true;
        this.fromStatus = i;
        if (photoAlbumq.getSourceType() == PhotoAlbumq.SHORT_VIDEO) {
            this.mVideoType = 2;
        } else {
            this.mVideoType = 1;
        }
        this.shortVideoListener = shortVideoListener;
        this.moviePath = str;
        if (!TextUtils.isEmpty(str2)) {
            this.movieName = VideoPathUtils.removeSpecialStr15(str2);
        }
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);
        ((LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE)).queryPhotoAlbum(Transformer.getInstance().composeNoLoading(), photoAlbumq, new NetModelCallback<PhotoAlbumBean>() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str3, String str4) {
                NetModelCallback.CC.$default$onFail(this, str3, str4);
            }

            public void onSuccess(PhotoAlbumBean photoAlbumBean) {
                if (!VideoHandler.isCancel) {
                    if (photoAlbumBean == null) {
                        VideoDownloadServiceImpl.this.sendErrorMessage("数据错误");
                        return;
                    }
                    VideoDownloadServiceImpl.this.mPhotoAlbumBean = photoAlbumBean;
                    VideoDownloadServiceImpl.this.mData = photoAlbumBean.getMap();
                    VideoDownloadServiceImpl.this.sendMessage(1);
                    if (VideoDownloadServiceImpl.this.mData != null && VideoDownloadServiceImpl.this.mData.getHead() == null && VideoDownloadServiceImpl.this.mData.getTail() == null) {
                        VideoDownloadServiceImpl.this.setNoHeadData();
                    } else if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.setShortVideo(photoAlbumBean);
                    } else {
                        VideoDownloadServiceImpl.this.setLongVideo(photoAlbumBean);
                    }
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str3) {
                VideoDownloadServiceImpl.this.sendErrorMessage("");
            }
        });
    }

    public void setNoHeadData() {
        if (this.isDownload) {
            downloadHead(this.moviePath, this.movieName);
            return;
        }
        String str = this.moviePath;
        mergeCompleteNoHeadVideo(str, this.movieName + this.videoId);
    }

    public void initUrl() {
        this.headHorizontalPath = "";
        this.headVerticalPath = "";
        this.tailHorizontalPath = "";
        this.tailVerticalPath = "";
    }

    public void setLongVideo(PhotoAlbumBean photoAlbumBean) {
        if (photoAlbumBean != null) {
            PhotoAlbumBean.MapBean map = photoAlbumBean.getMap();
            if (map != null && map.getHead() != null && map.getHead().getHorizontalVod() != null && !TextUtils.isEmpty(map.getHead().getHorizontalVod().getUrl()) && !TextUtils.isEmpty(map.getHead().getHorizontalVod().getHostUrl())) {
                downloadUrl(map.getHead().getHorizontalVod().getHostUrl(), getMovieHeadOrTailName(map.getHead().getHorizontalVod().getUrl()));
            } else if (this.isDownload) {
                this.isDownloadHead = false;
                download(this.moviePath, this.movieName);
            } else {
                mergeCompleteVideo(this.moviePath, this.movieName);
            }
        }
    }

    public void setShortVideo(PhotoAlbumBean photoAlbumBean) {
        if (photoAlbumBean != null) {
            PhotoAlbumBean.MapBean map = photoAlbumBean.getMap();
            if (map != null && map.getTail() != null && map.getTail().getHorizontalVod() != null && !TextUtils.isEmpty(map.getTail().getHorizontalVod().getUrl()) && !TextUtils.isEmpty(map.getTail().getHorizontalVod().getHostUrl())) {
                downloadUrl(map.getTail().getHorizontalVod().getHostUrl(), getMovieHeadOrTailName(map.getTail().getHorizontalVod().getUrl()));
            } else if (this.isDownload) {
                this.isDownloadHead = false;
                download(this.moviePath, this.movieName);
            } else {
                mergeCompleteVideo(this.moviePath, this.movieName);
            }
        }
    }

    @Override // com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService
    public void downloadUrl(String str, String str2) {
        getPermission(str, str2);
    }

    private void getPermission(final String str, final String str2) {
        final Activity topActivity = AppManager.getAppManager().getTopActivity();
        PermissionUtil.externalStorage(topActivity, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.3
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                VideoDownloadServiceImpl.this.download(str, str2);
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                PermissionUtil.showPmsExternalStorage(topActivity);
            }
        });
    }

    public void download(String str, String str2) {
        initCacheListener(str2);
        this.dTask = VideoDownTask.toBuilder(str).setDownListener(this.listener).builder();
        new Thread(new Runnable() { // from class: com.seven.movie.lvideo.app.service.-$$Lambda$VideoDownloadServiceImpl$dTuyXC2txcD-gS4rrBUIdNKYKKI
            @Override // java.lang.Runnable
            public final void run() {
                VideoDownloadServiceImpl.this.lambda$download$0$VideoDownloadServiceImpl();
            }
        }).start();
    }

    public /* synthetic */ void lambda$download$0$VideoDownloadServiceImpl() {
        this.dTask.start();
    }

    public void downloadHead(String str, String str2) {
        initNoHeadCacheListener(str2);
        this.dTask = VideoDownTask.toBuilder(str).setDownListener(this.m3U8DloadListener).builder();
        new Thread(new Runnable() { // from class: com.seven.movie.lvideo.app.service.-$$Lambda$VideoDownloadServiceImpl$uLUf6oWZ35otnb7tl4Mz1gS4Uk4
            @Override // java.lang.Runnable
            public final void run() {
                VideoDownloadServiceImpl.this.lambda$downloadHead$1$VideoDownloadServiceImpl();
            }
        }).start();
    }

    public /* synthetic */ void lambda$downloadHead$1$VideoDownloadServiceImpl() {
        this.dTask.start();
    }

    public void initCacheListener(final String str) {
        this.listener = new M3U8DloadListener() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.4
            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                M3U8DloadListener.CC.$default$dloadFileSize(this, dloadTaskInfo, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str2, long j) {
                M3U8DloadListener.CC.$default$speed(this, dloadTaskInfo, str2, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (i == 6 || i == 9 || i == 10 || i == 11 || i == 12) {
                    VideoDownloadServiceImpl.this.dTask.delete();
                    VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                    videoDownloadServiceImpl.sendErrorMessage("下载失败 code:" + i);
                } else if (i == 7) {
                    VideoDownloadServiceImpl videoDownloadServiceImpl2 = VideoDownloadServiceImpl.this;
                    videoDownloadServiceImpl2.mergeVideo(videoDownloadServiceImpl2.dTask.getM3U8Path(), str);
                }
            }
        };
    }

    public void initNoHeadCacheListener(final String str) {
        this.m3U8DloadListener = new M3U8DloadListener() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.5
            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                M3U8DloadListener.CC.$default$dloadFileSize(this, dloadTaskInfo, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str2, long j) {
                M3U8DloadListener.CC.$default$speed(this, dloadTaskInfo, str2, j);
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (i == 6 || i == 9 || i == 10 || i == 11 || i == 12) {
                    VideoDownloadServiceImpl.this.dTask.delete();
                    VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                    videoDownloadServiceImpl.sendErrorMessage("下载失败 code:" + i);
                } else if (i == 7) {
                    VideoDownloadServiceImpl videoDownloadServiceImpl2 = VideoDownloadServiceImpl.this;
                    String m3U8Path = videoDownloadServiceImpl2.dTask.getM3U8Path();
                    videoDownloadServiceImpl2.mergeCompleteNoHeadVideo(m3U8Path, str + VideoDownloadServiceImpl.this.videoId);
                }
            }

            @Override // com.okdl.movie.download.api.M3U8DloadListener
            public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                VideoDownloadServiceImpl.this.sendMessage(((i * 89) / 100) + 1);
            }
        };
    }

    public void mergeVideo(String str, String str2) {
        this.mCacheService.concatCipherNoAblumMovie(str, str2, new EncodeVideoListener() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.6
            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onProgress(int i) {
            }

            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onSuccess(String str3) {
                if (VideoDownloadServiceImpl.this.isDownloadHead) {
                    VideoDownloadServiceImpl.this.isDownloadHead = false;
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.tailHorizontalPath = str3;
                        if (VideoDownloadServiceImpl.this.mData == null || VideoDownloadServiceImpl.this.mData.getTail() == null || VideoDownloadServiceImpl.this.mData.getTail().getVerticalVod() == null || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getTail().getVerticalVod().getHostUrl()) || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getTail().getVerticalVod().getUrl())) {
                            VideoDownloadServiceImpl.this.sendErrorMessage("短视频竖版片头或者片尾不存在");
                        } else {
                            VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                            String hostUrl = videoDownloadServiceImpl.mData.getTail().getVerticalVod().getHostUrl();
                            VideoDownloadServiceImpl videoDownloadServiceImpl2 = VideoDownloadServiceImpl.this;
                            videoDownloadServiceImpl.download(hostUrl, videoDownloadServiceImpl2.getMovieHeadOrTailName(videoDownloadServiceImpl2.mData.getTail().getVerticalVod().getUrl()));
                        }
                    } else {
                        VideoDownloadServiceImpl.this.headHorizontalPath = str3;
                        if (VideoDownloadServiceImpl.this.mData == null || VideoDownloadServiceImpl.this.mData.getHead() == null || VideoDownloadServiceImpl.this.mData.getHead().getVerticalVod() == null || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getHead().getVerticalVod().getHostUrl()) || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getHead().getVerticalVod().getUrl())) {
                            VideoDownloadServiceImpl.this.sendErrorMessage("长视频竖版片头或者片尾不存在");
                        } else {
                            VideoDownloadServiceImpl videoDownloadServiceImpl3 = VideoDownloadServiceImpl.this;
                            String hostUrl2 = videoDownloadServiceImpl3.mData.getHead().getVerticalVod().getHostUrl();
                            VideoDownloadServiceImpl videoDownloadServiceImpl4 = VideoDownloadServiceImpl.this;
                            videoDownloadServiceImpl3.download(hostUrl2, videoDownloadServiceImpl4.getMovieHeadOrTailName(videoDownloadServiceImpl4.mData.getHead().getVerticalVod().getUrl()));
                        }
                    }
                    VideoDownloadServiceImpl.this.sendMessage(4);
                } else if (VideoDownloadServiceImpl.this.isDownload) {
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.tailVerticalPath = str3;
                    } else {
                        VideoDownloadServiceImpl.this.headVerticalPath = str3;
                    }
                    VideoDownloadServiceImpl.this.isDownload = false;
                    VideoDownloadServiceImpl videoDownloadServiceImpl5 = VideoDownloadServiceImpl.this;
                    videoDownloadServiceImpl5.download(videoDownloadServiceImpl5.moviePath, VideoDownloadServiceImpl.this.movieName);
                    VideoDownloadServiceImpl.this.sendMessage(8);
                } else if (VideoDownloadServiceImpl.this.fromStatus == 1) {
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.tailVerticalPath = str3;
                    } else {
                        VideoDownloadServiceImpl.this.headVerticalPath = str3;
                    }
                    VideoDownloadServiceImpl videoDownloadServiceImpl6 = VideoDownloadServiceImpl.this;
                    videoDownloadServiceImpl6.mergeCompleteVideo(videoDownloadServiceImpl6.moviePath, VideoDownloadServiceImpl.this.movieName);
                } else {
                    VideoDownloadServiceImpl.this.shortMoviePath = str3;
                    VideoDownloadServiceImpl.this.mergeFinally();
                }
            }

            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onError(String str3) {
                VideoDownloadServiceImpl.this.sendErrorMessage(str3);
            }
        });
    }

    public void mergeCompleteVideo(String str, String str2) {
        this.mCacheService.concatCipherNoAblumMovie(str, str2, new EncodeVideoListener() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.7
            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onProgress(int i) {
            }

            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onSuccess(String str3) {
                if (FileUtils.isFileExists(str3)) {
                    VideoDownloadServiceImpl.this.shortMoviePath = str3;
                    VideoDownloadServiceImpl.this.mergeFinally();
                    return;
                }
                VideoDownloadServiceImpl.this.sendErrorMessage("转码失败 code:101");
            }

            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onError(String str3) {
                VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                videoDownloadServiceImpl.sendErrorMessage("转码失败 :" + str3);
            }
        });
    }

    public void mergeCompleteNoHeadVideo(String str, String str2) {
        this.mCacheService.concatCipherNoAblumMovie(str, str2, new EncodeVideoListener() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.8
            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onSuccess(String str3) {
                if (FileUtils.isFileExists(str3)) {
                    VideoDownloadServiceImpl.this.sendSuccessMessage(str3);
                } else {
                    VideoDownloadServiceImpl.this.sendErrorMessage("转码失败 code:101");
                }
            }

            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onError(String str3) {
                VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                videoDownloadServiceImpl.sendErrorMessage("转码失败 :" + str3);
            }

            @Override // com.seven.movie.commonservice.dialog.service.EncodeVideoListener
            public void onProgress(int i) {
                VideoDownloadServiceImpl.this.sendMessage(((i * 99) / 100) + 1);
            }
        });
    }

    public void mergeFinally() {
        sendMessage(10);
        onConcatVideo();
    }

    public String getMovieHeadOrTailName(String str) {
        for (String str2 : str.split("/")) {
            String[] split = str2.split("\\.");
            if (split.length == 2 && split[1].equals("mp4")) {
                return split[0];
            }
        }
        return "headName";
    }

    public void onConcatVideo() {
        VideoSet videoSet = new VideoSet();
        videoSet.setOutputHeight(AppManager.getAppManager().getTopActivity().getResources().getIntArray(C4717R.array.video_resolution_value)[SessionManager.getDefault().getCommonIntegerCache(ApiConstant.VIDEO_RESOLUTION, 1)]);
        videoSet.setMainVideoPath(this.shortMoviePath);
        if (this.mVideoType == 2) {
            videoSet.setLandscapeTailLeaderPath(this.tailHorizontalPath);
            videoSet.setPortraitTailLeaderPath(this.tailVerticalPath);
        } else {
            videoSet.setLandscapeFilmTitlePath(this.headHorizontalPath);
            videoSet.setPortraitFilmTitlePath(this.headVerticalPath);
            videoSet.setFixedLogo(true);
        }
        if (!(this.mData.getTail() == null || this.mData.getTail().getHorizontalVod() == null || this.mData.getTail().getHorizontalVod().getPos() == null || this.mData.getTail().getHorizontalVod().getPos().size() < 2)) {
            videoSet.setlTailLeaderTxtX(this.mData.getTail().getHorizontalVod().getPos().get(0).intValue());
            videoSet.setlTailLeaderTxtY(this.mData.getTail().getHorizontalVod().getPos().get(1).intValue());
        }
        if (!(this.mData.getTail() == null || this.mData.getTail().getVerticalVod() == null || this.mData.getTail().getVerticalVod().getPos() == null || this.mData.getTail().getVerticalVod().getPos().size() < 2)) {
            videoSet.setpTailLeaderTxtX(this.mData.getTail().getVerticalVod().getPos().get(0).intValue());
            videoSet.setpTailLeaderTxtY(this.mData.getTail().getVerticalVod().getPos().get(1).intValue());
        }
        if (this.mVideoType == 2) {
            videoSet.setAddWaterMarkText(AppManager.getAppManager().getTopActivity().getResources().getString(C4717R.string.invitation_code_name) + StringUtils.emptyString(this.mPhotoAlbumBean.getInvitationCode()));
        }
        String tempFile = FileUtil.getTempFile();
        this.concatVideo = new ConcatVideo(videoSet, tempFile, this.movieName + ".mp4");
        this.concatVideo.setLogoFile(C4717R.mipmap.player_logo);
        this.concatVideo.concat(new ConcatVideoListener() { // from class: com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl.9
            @Override // com.ffmpeg.util.ConcatVideoListener
            public /* synthetic */ void onInfo(VideoInfo videoInfo) {
                ConcatVideoListener.CC.$default$onInfo(this, videoInfo);
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onError(int i) {
                VideoDownloadServiceImpl.this.sendErrorMessage("文件存储失败");
                FileIOUtils.deleteFileByPath(FileUtil.getTempFile(VideoDownloadServiceImpl.this.movieName + ".mp4"));
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onSuccess(String str) {
                if (VideoDownloadServiceImpl.this.fromStatus == 2) {
                    FileUtil.deleteFile(new File(VideoDownloadServiceImpl.this.shortMoviePath).getParent());
                } else {
                    FileIOUtils.deleteFileByPath(VideoDownloadServiceImpl.this.shortMoviePath);
                }
                VideoDownloadServiceImpl.this.sendSuccessMessage(str);
                Activity topActivity = AppManager.getAppManager().getTopActivity();
                SaveVideoUtils.saveFileToAlbum(topActivity, FileUtil.getTempFile(VideoDownloadServiceImpl.this.movieName + ".mp4"));
                FileIOUtils.deleteFileByPath(FileUtil.getTempFile(VideoDownloadServiceImpl.this.movieName + ".mp4"));
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onProgress(int i) {
                int i2 = ((i * 90) / 100) + 10;
                if (i2 >= 100) {
                    i2 = 100;
                }
                VideoDownloadServiceImpl.this.sendMessage(i2);
            }
        });
    }

    public void sendMessage(int i) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = Integer.valueOf(i);
        this.handler.sendMessage(obtain);
    }

    public void sendSuccessMessage(String str) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = str;
        this.handler.sendMessage(obtain);
    }

    public void sendErrorMessage(String str) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = str;
        this.handler.sendMessage(obtain);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService
    public void onCancelConcat() {
        VideoDownTask videoDownTask = this.dTask;
        if (videoDownTask != null) {
            videoDownTask.pause();
        }
        VideoHandler.exit();
        ConcatVideo concatVideo = this.concatVideo;
        if (concatVideo != null) {
            concatVideo.cancelConcatVideo();
        }
        CacheService cacheService = this.mCacheService;
        if (cacheService != null) {
            cacheService.deleteCancelFile();
        }
    }

    public void showSuccessDialog() {
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        this.popupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "导出成功，若在相册看不到视频，请到文件管理-Movies-video查看", "确定", null);
    }
}
