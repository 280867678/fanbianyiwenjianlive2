package com.seven.movie.lvideo.app.service;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.FileIOUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.okdl.movie.download.VideoDownTask;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.SaveVideoUtils;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.ShortVideoListener;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumBean;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumBean.MapBean;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.video.editor.VideoHandler;
import java.io.File;
import java.util.List;

@Route(name = "视频下载相册", path = "/lvideo/service/VideoDownloadServiceImpl")
public class VideoDownloadServiceImpl extends HBizService implements VideoDownloadModelService {
    public static final int ERROR = 2;
    public static final int FILE_NO_EXISTS = 101;
    public static final int PROGRESS = 3;
    public static final int SUCCESS = 1;
    private ConcatVideo concatVideo;
    public VideoDownTask dTask;
    private int fromStatus = 0;
    private Handler handler = new VideoDownloadServiceImpl$1(this);
    private String headHorizontalPath;
    private String headVerticalPath;
    private boolean isDownload = false;
    private boolean isDownloadHead = true;
    private M3U8DloadListener listener;
    private M3U8DloadListener m3U8DloadListener;
    private CacheService mCacheService;
    private MapBean mData;
    private PhotoAlbumBean mPhotoAlbumBean;
    private int mVideoType;
    private String movieName;
    private String moviePath;
    private PopupWindowService popupWindowService;
    private String shortMoviePath;
    ShortVideoListener shortVideoListener;
    private String tailHorizontalPath;
    private String tailVerticalPath;
    private long totalSize;

    public VideoDownloadServiceImpl() {
        String str = "";
        this.headHorizontalPath = str;
        this.headVerticalPath = str;
        this.tailHorizontalPath = str;
        this.tailVerticalPath = str;
        this.moviePath = str;
        this.movieName = str;
        this.shortMoviePath = str;
    }

    public void downloadCachePhoneAlbum(String str, String str2, PhotoAlbumq photoAlbumq, long j, int i, ShortVideoListener shortVideoListener) {
        initUrl();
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
        if (TextUtils.isEmpty(str2) == null) {
            this.movieName = VideoPathUtils.removeSpecialStr15(str2);
        }
        LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(CacheComponent.CACHE_SERVICE);
        lVideoModelService.queryPhotoAlbum(Transformer.getInstance().composeNoLoading(), photoAlbumq, new NetModelCallback<PhotoAlbumBean>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(PhotoAlbumBean photoAlbumBean) {
                if (!VideoHandler.isCancel) {
                    if (photoAlbumBean == null) {
                        VideoDownloadServiceImpl.this.sendErrorMessage("数据错误");
                        return;
                    }
                    VideoDownloadServiceImpl.this.mPhotoAlbumBean = photoAlbumBean;
                    VideoDownloadServiceImpl.this.mData = photoAlbumBean.getMap();
                    if (VideoDownloadServiceImpl.this.mData != null && VideoDownloadServiceImpl.this.mData.getHead() == null && VideoDownloadServiceImpl.this.mData.getTail() == null) {
                        VideoDownloadServiceImpl.this.setNoHeadData();
                        return;
                    }
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.setShortVideo(photoAlbumBean);
                    } else {
                        VideoDownloadServiceImpl.this.setLongVideo(photoAlbumBean);
                    }
                    VideoDownloadServiceImpl.this.sendMessage(1);
                }
            }

            public void onFail(String str) {
                VideoDownloadServiceImpl.this.sendErrorMessage("");
            }
        });
    }

    public void setNoHeadData() {
        if (this.isDownload) {
            downloadHead(this.moviePath, this.movieName);
        } else {
            mergeCompleteNoHeadVideo(this.moviePath, this.movieName);
        }
    }

    public void initUrl() {
        String str = "";
        this.headHorizontalPath = str;
        this.headVerticalPath = str;
        this.tailHorizontalPath = str;
        this.tailVerticalPath = str;
    }

    public void setLongVideo(PhotoAlbumBean photoAlbumBean) {
        if (photoAlbumBean != null) {
            photoAlbumBean = photoAlbumBean.getMap();
            if (photoAlbumBean != null && photoAlbumBean.getHead() != null && photoAlbumBean.getHead().getHorizontalVod() != null && !TextUtils.isEmpty(photoAlbumBean.getHead().getHorizontalVod().getUrl()) && !TextUtils.isEmpty(photoAlbumBean.getHead().getHorizontalVod().getHostUrl())) {
                downloadUrl(photoAlbumBean.getHead().getHorizontalVod().getHostUrl(), getMovieHeadOrTailName(photoAlbumBean.getHead().getHorizontalVod().getUrl()));
            } else if (this.isDownload != null) {
                this.isDownloadHead = null;
                download(this.moviePath, this.movieName);
            } else {
                mergeCompleteVideo(this.moviePath, this.movieName);
            }
        }
    }

    public void setShortVideo(PhotoAlbumBean photoAlbumBean) {
        if (photoAlbumBean != null) {
            photoAlbumBean = photoAlbumBean.getMap();
            if (photoAlbumBean != null && photoAlbumBean.getTail() != null && photoAlbumBean.getTail().getHorizontalVod() != null && !TextUtils.isEmpty(photoAlbumBean.getTail().getHorizontalVod().getUrl()) && !TextUtils.isEmpty(photoAlbumBean.getTail().getHorizontalVod().getHostUrl())) {
                downloadUrl(photoAlbumBean.getTail().getHorizontalVod().getHostUrl(), getMovieHeadOrTailName(photoAlbumBean.getTail().getHorizontalVod().getUrl()));
            } else if (this.isDownload != null) {
                this.isDownloadHead = null;
                download(this.moviePath, this.movieName);
            } else {
                mergeCompleteVideo(this.moviePath, this.movieName);
            }
        }
    }

    public void downloadUrl(String str, String str2) {
        getPermission(str, str2);
    }

    private void getPermission(final String str, final String str2) {
        final Context topActivity = AppManager.getAppManager().getTopActivity();
        PermissionUtil.externalStorage(topActivity, new RequestPermission() {
            public void onRequestPermissionSuccess() {
                VideoDownloadServiceImpl.this.download(str, str2);
            }

            public void onRequestPermissionFailure(List<String> list) {
                PermissionUtil.showPmsExternalStorage(topActivity);
            }
        });
    }

    public void download(String str, String str2) {
        initCacheListener(str2);
        this.dTask = VideoDownTask.toBuilder(str).setDownListener(this.listener).builder();
        new Thread(new -$$Lambda$VideoDownloadServiceImpl$dTuyXC2txcD-gS4rrBUIdNKYKKI(this)).start();
    }

    public /* synthetic */ void lambda$download$0$VideoDownloadServiceImpl() {
        this.dTask.start();
    }

    public void downloadHead(String str, String str2) {
        initNoHeadCacheListener(str2);
        this.dTask = VideoDownTask.toBuilder(str).setDownListener(this.m3U8DloadListener).builder();
        new Thread(new -$$Lambda$VideoDownloadServiceImpl$uLUf6oWZ35otnb7tl4Mz1gS4Uk4(this)).start();
    }

    public /* synthetic */ void lambda$downloadHead$1$VideoDownloadServiceImpl() {
        this.dTask.start();
    }

    public void initCacheListener(final String str) {
        this.listener = new M3U8DloadListener() {
            public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                M3U8DloadListener.-CC.$default$dloadFileSize(this, dloadTaskInfo, j);
            }

            public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            }

            public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
                M3U8DloadListener.-CC.$default$speed(this, dloadTaskInfo, str, j);
            }

            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (!(i == 6 || i == 9 || i == 10 || i == 11)) {
                    if (i != 12) {
                        if (i == 7) {
                            dloadTaskInfo = VideoDownloadServiceImpl.this;
                            dloadTaskInfo.mergeVideo(dloadTaskInfo.dTask.getM3U8Path(), str);
                        }
                        return;
                    }
                }
                VideoDownloadServiceImpl.this.dTask.delete();
                dloadTaskInfo = VideoDownloadServiceImpl.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("下载失败 code:");
                stringBuilder.append(i);
                dloadTaskInfo.sendErrorMessage(stringBuilder.toString());
            }
        };
    }

    public void initNoHeadCacheListener(final String str) {
        this.m3U8DloadListener = new M3U8DloadListener() {
            public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
                M3U8DloadListener.-CC.$default$dloadFileSize(this, dloadTaskInfo, j);
            }

            public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
                M3U8DloadListener.-CC.$default$speed(this, dloadTaskInfo, str, j);
            }

            public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                if (!(i == 6 || i == 9 || i == 10 || i == 11)) {
                    if (i != 12) {
                        if (i == 7) {
                            dloadTaskInfo = VideoDownloadServiceImpl.this;
                            dloadTaskInfo.mergeCompleteNoHeadVideo(dloadTaskInfo.dTask.getM3U8Path(), str);
                        }
                        return;
                    }
                }
                VideoDownloadServiceImpl.this.dTask.delete();
                dloadTaskInfo = VideoDownloadServiceImpl.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("下载失败 code:");
                stringBuilder.append(i);
                dloadTaskInfo.sendErrorMessage(stringBuilder.toString());
            }

            public void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
                VideoDownloadServiceImpl.this.sendMessage((i * 90) / 100);
            }
        };
    }

    public void mergeVideo(String str, String str2) {
        this.mCacheService.concatCipherNoAblumMovie(str, str2, new EncodeVideoListener() {
            public void onProgress(int i) {
            }

            public void onSuccess(String str) {
                if (VideoDownloadServiceImpl.this.isDownloadHead) {
                    VideoDownloadServiceImpl.this.isDownloadHead = false;
                    String hostUrl;
                    VideoDownloadServiceImpl videoDownloadServiceImpl;
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.tailHorizontalPath = str;
                        if (VideoDownloadServiceImpl.this.mData == null || VideoDownloadServiceImpl.this.mData.getTail() == null || VideoDownloadServiceImpl.this.mData.getTail().getVerticalVod() == null || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getTail().getVerticalVod().getHostUrl()) != null || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getTail().getVerticalVod().getUrl()) != null) {
                            VideoDownloadServiceImpl.this.sendErrorMessage("短视频竖版片头或者片尾不存在");
                        } else {
                            str = VideoDownloadServiceImpl.this;
                            hostUrl = str.mData.getTail().getVerticalVod().getHostUrl();
                            videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                            str.download(hostUrl, videoDownloadServiceImpl.getMovieHeadOrTailName(videoDownloadServiceImpl.mData.getTail().getVerticalVod().getUrl()));
                        }
                    } else {
                        VideoDownloadServiceImpl.this.headHorizontalPath = str;
                        if (VideoDownloadServiceImpl.this.mData == null || VideoDownloadServiceImpl.this.mData.getHead() == null || VideoDownloadServiceImpl.this.mData.getHead().getVerticalVod() == null || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getHead().getVerticalVod().getHostUrl()) != null || TextUtils.isEmpty(VideoDownloadServiceImpl.this.mData.getHead().getVerticalVod().getUrl()) != null) {
                            VideoDownloadServiceImpl.this.sendErrorMessage("长视频竖版片头或者片尾不存在");
                        } else {
                            str = VideoDownloadServiceImpl.this;
                            hostUrl = str.mData.getHead().getVerticalVod().getHostUrl();
                            videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                            str.download(hostUrl, videoDownloadServiceImpl.getMovieHeadOrTailName(videoDownloadServiceImpl.mData.getHead().getVerticalVod().getUrl()));
                        }
                    }
                    VideoDownloadServiceImpl.this.sendMessage(4);
                } else if (VideoDownloadServiceImpl.this.isDownload) {
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.tailVerticalPath = str;
                    } else {
                        VideoDownloadServiceImpl.this.headVerticalPath = str;
                    }
                    VideoDownloadServiceImpl.this.isDownload = false;
                    str = VideoDownloadServiceImpl.this;
                    str.download(str.moviePath, VideoDownloadServiceImpl.this.movieName);
                    VideoDownloadServiceImpl.this.sendMessage(8);
                } else if (VideoDownloadServiceImpl.this.fromStatus == 1) {
                    if (VideoDownloadServiceImpl.this.mVideoType == 2) {
                        VideoDownloadServiceImpl.this.tailVerticalPath = str;
                    } else {
                        VideoDownloadServiceImpl.this.headVerticalPath = str;
                    }
                    str = VideoDownloadServiceImpl.this;
                    str.mergeCompleteVideo(str.moviePath, VideoDownloadServiceImpl.this.movieName);
                } else {
                    VideoDownloadServiceImpl.this.shortMoviePath = str;
                    VideoDownloadServiceImpl.this.mergeFinally();
                }
            }

            public void onError(String str) {
                VideoDownloadServiceImpl.this.sendErrorMessage(str);
            }
        });
    }

    public void mergeCompleteVideo(String str, String str2) {
        this.mCacheService.concatCipherNoAblumMovie(str, str2, new EncodeVideoListener() {
            public void onProgress(int i) {
            }

            public void onSuccess(String str) {
                if (FileUtils.isFileExists(str)) {
                    VideoDownloadServiceImpl.this.shortMoviePath = str;
                    VideoDownloadServiceImpl.this.mergeFinally();
                    return;
                }
                VideoDownloadServiceImpl.this.sendErrorMessage("转码失败 code:101");
            }

            public void onError(String str) {
                VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("转码失败 :");
                stringBuilder.append(str);
                videoDownloadServiceImpl.sendErrorMessage(stringBuilder.toString());
            }
        });
    }

    public void mergeCompleteNoHeadVideo(String str, String str2) {
        this.mCacheService.concatCipherNoAblumMovie(str, str2, new EncodeVideoListener() {
            public void onSuccess(String str) {
                if (FileUtils.isFileExists(str)) {
                    VideoDownloadServiceImpl.this.sendSuccessMessage(str);
                } else {
                    VideoDownloadServiceImpl.this.sendErrorMessage("转码失败 code:101");
                }
            }

            public void onError(String str) {
                VideoDownloadServiceImpl videoDownloadServiceImpl = VideoDownloadServiceImpl.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("转码失败 :");
                stringBuilder.append(str);
                videoDownloadServiceImpl.sendErrorMessage(stringBuilder.toString());
            }

            public void onProgress(int i) {
                VideoDownloadServiceImpl.this.sendMessage(i);
            }
        });
    }

    public void mergeFinally() {
        sendMessage(10);
        onConcatVideo();
    }

    public String getMovieHeadOrTailName(String str) {
        str = str.split("/");
        for (String split : str) {
            String[] split2 = split.split("\\.");
            if (split2.length == 2 && split2[1].equals("mp4")) {
                return split2[0];
            }
        }
        return "headName";
    }

    public void onConcatVideo() {
        VideoSet videoSet = new VideoSet();
        videoSet.setOutputHeight(AppManager.getAppManager().getTopActivity().getResources().getIntArray(R.array.video_resolution_value)[SessionManager.getDefault().getCommonIntegerCache(ApiConstant.VIDEO_RESOLUTION, 1)]);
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
            videoSet.setlTailLeaderTxtX(((Integer) this.mData.getTail().getHorizontalVod().getPos().get(0)).intValue());
            videoSet.setlTailLeaderTxtY(((Integer) this.mData.getTail().getHorizontalVod().getPos().get(1)).intValue());
        }
        if (!(this.mData.getTail() == null || this.mData.getTail().getVerticalVod() == null || this.mData.getTail().getVerticalVod().getPos() == null || this.mData.getTail().getVerticalVod().getPos().size() < 2)) {
            videoSet.setpTailLeaderTxtX(((Integer) this.mData.getTail().getVerticalVod().getPos().get(0)).intValue());
            videoSet.setpTailLeaderTxtY(((Integer) this.mData.getTail().getVerticalVod().getPos().get(1)).intValue());
        }
        if (this.mVideoType == 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(AppManager.getAppManager().getTopActivity().getResources().getString(R.string.invitation_code_name));
            stringBuilder.append(StringUtils.emptyString(this.mPhotoAlbumBean.getInvitationCode()));
            videoSet.setAddWaterMarkText(stringBuilder.toString());
        }
        String tempFile = FileUtil.getTempFile();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.movieName);
        stringBuilder2.append(".mp4");
        this.concatVideo = new ConcatVideo(videoSet, tempFile, stringBuilder2.toString());
        this.concatVideo.setLogoFile(R.mipmap.player_logo);
        this.concatVideo.concat(new ConcatVideoListener() {
            public /* synthetic */ void onInfo(VideoInfo videoInfo) {
                ConcatVideoListener.-CC.$default$onInfo(this, videoInfo);
            }

            public void onError(int i) {
                VideoDownloadServiceImpl.this.sendErrorMessage("文件存储失败");
                i = new StringBuilder();
                i.append(VideoDownloadServiceImpl.this.movieName);
                i.append(".mp4");
                FileIOUtils.deleteFileByPath(FileUtil.getTempFile(i.toString()));
            }

            public void onSuccess(String str) {
                if (VideoDownloadServiceImpl.this.fromStatus == 2) {
                    FileUtil.deleteFile(new File(VideoDownloadServiceImpl.this.shortMoviePath).getParent());
                } else {
                    FileIOUtils.deleteFileByPath(VideoDownloadServiceImpl.this.shortMoviePath);
                }
                VideoDownloadServiceImpl.this.sendSuccessMessage(str);
                str = AppManager.getAppManager().getTopActivity();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(VideoDownloadServiceImpl.this.movieName);
                String str2 = ".mp4";
                stringBuilder.append(str2);
                SaveVideoUtils.saveFileToAlbum(str, FileUtil.getTempFile(stringBuilder.toString()));
                str = new StringBuilder();
                str.append(VideoDownloadServiceImpl.this.movieName);
                str.append(str2);
                FileIOUtils.deleteFileByPath(FileUtil.getTempFile(str.toString()));
            }

            public void onProgress(int i) {
                i = ((i * 90) / 100) + 10;
                if (i >= 100) {
                    i = 100;
                }
                VideoDownloadServiceImpl.this.sendMessage(i);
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
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        this.popupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "导出成功，若在相册看不到视频，请到文件管理-Movies-video查看", "确定", null);
    }
}
