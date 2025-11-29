package com.ffmpeg.util;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.common.use.util.FileUtils;
import com.common.use.util.ImageUtils;
import com.common.use.util.ResourceUtils;
import com.common.use.util.StringUtils;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.ffmpeg.util.tools.CreateImg;
import java.io.File;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class ConcatVideo implements ConcatVideoListener {
    private ConcatVideoListener mConcatVideoListener;
    private VideoSet mVideoSet;
    private Handler mainUiHandler;
    private String rootPath;
    private String videoName;

    public ConcatVideo() {
    }

    public ConcatVideo(VideoSet videoSet) {
        this.mVideoSet = videoSet;
        this.mainUiHandler = new Handler(Looper.getMainLooper());
    }

    public ConcatVideo(VideoSet videoSet, String str, String str2) {
        this.mVideoSet = videoSet;
        this.rootPath = str;
        this.videoName = str2;
        this.mainUiHandler = new Handler(Looper.getMainLooper());
    }

    private int checkFileExist(String str, int i) {
        if (!StringUtils.isEmpty(str) && !FileUtils.isFileExists(str)) {
            return i;
        }
        return 0;
    }

    private boolean checkProgress(int i) {
        if (i == 1) {
            return false;
        }
        onError(i);
        return true;
    }

    private int createTailLeader() {
        if (StringUtils.isEmpty(this.mVideoSet.getAddWaterMarkText())) {
            return 1;
        }
        try {
            CreateImg createImg = new CreateImg(this.rootPath, this.mVideoSet.getAddWaterMarkText());
            createImg.createCodeBitmap(48.0f, false);
            this.mVideoSet.setAddWaterMarkTailLeaderPath(createImg.getWaterMarkTailLeaderPath());
            this.mVideoSet.setAddTailLeaderTextWidth(createImg.getWidth());
            this.mVideoSet.setAddTailLeaderTextHeight(createImg.getHeight());
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 12;
        }
    }

    public void cancelConcatVideo() {
        new Thread() { // from class: com.ffmpeg.util.ConcatVideo.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                FFMPEGLoader.cancelConcatVideo();
            }
        }.start();
    }

    public int checkVideoSet() {
        VideoSet videoSet = this.mVideoSet;
        if (videoSet == null) {
            return 10;
        }
        if (StringUtils.isEmpty(videoSet.outputVideoPath)) {
            return 2;
        }
        if (!FileUtils.isFileExists(this.mVideoSet.mainVideoPath)) {
            return 21;
        }
        int checkFileExist = checkFileExist(this.mVideoSet.getPortraitFilmTitlePath(), 22);
        if (checkFileExist != 0) {
            return checkFileExist;
        }
        int checkFileExist2 = checkFileExist(this.mVideoSet.getPortraitTailLeaderPath(), 23);
        if (checkFileExist2 != 0) {
            return checkFileExist2;
        }
        int checkFileExist3 = checkFileExist(this.mVideoSet.getLandscapeFilmTitlePath(), 24);
        if (checkFileExist3 != 0) {
            return checkFileExist3;
        }
        int checkFileExist4 = checkFileExist(this.mVideoSet.getLandscapeFilmTitlePath(), 25);
        if (checkFileExist4 != 0) {
            return checkFileExist4;
        }
        int checkFileExist5 = checkFileExist(this.mVideoSet.getLogoPath(), 31);
        if (checkFileExist5 != 0) {
            return checkFileExist5;
        }
        return 1;
    }

    public void concat(ConcatVideoListener concatVideoListener) {
        this.mConcatVideoListener = concatVideoListener;
        this.mVideoSet.setOutputVideoPath(this.rootPath + File.separator + this.videoName);
        if (!FileUtils.isFileExists(this.rootPath)) {
            FileUtils.createOrExistsDir(this.rootPath);
        }
        if (!checkProgress(checkVideoSet()) && !checkProgress(createTailLeader()) && !checkProgress(createLogo())) {
            Timber.Tree tag = Timber.tag("VEdit");
            tag.mo18i("mVideoSet:" + this.mVideoSet.toString(), new Object[0]);
            new Thread() { // from class: com.ffmpeg.util.ConcatVideo.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    FFMPEGLoader.concatVideo(ConcatVideo.this.mVideoSet, ConcatVideo.this);
                }
            }.start();
        }
    }

    public void convertRotate(ConcatVideoListener concatVideoListener) {
        this.mConcatVideoListener = concatVideoListener;
        if (!FileUtils.isFileExists(this.mVideoSet.mainVideoPath)) {
            onError(21);
            return;
        }
        this.mVideoSet.setOutputVideoPath(this.rootPath + File.separator + this.videoName);
        new Thread() { // from class: com.ffmpeg.util.ConcatVideo.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                FFMPEGLoader.convertRotate(ConcatVideo.this.mVideoSet, ConcatVideo.this);
            }
        }.start();
    }

    public int createLogo() {
        if (StringUtils.isEmpty(this.mVideoSet.getAddWaterMarkText())) {
            return 1;
        }
        try {
            String logoPath = this.mVideoSet.getLogoPath();
            CreateImg createImg = new CreateImg(this.rootPath, this.mVideoSet.getAddWaterMarkText());
            createImg.createCodeBitmap(39.0f, true);
            Bitmap mergeBitmap = createImg.mergeBitmap(ImageUtils.getBitmap(logoPath), ImageUtils.getBitmap(createImg.getWaterMarkTailLeaderPath()));
            String str = this.rootPath + File.separator + CreateImg.WATER_MARK_LOGO_FILE_NAME;
            ImageUtils.save(mergeBitmap, str, Bitmap.CompressFormat.PNG);
            this.mVideoSet.setLogoPath(str);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 12;
        }
    }

    public void getVideoInfo(ConcatVideoListener concatVideoListener) {
        this.mConcatVideoListener = concatVideoListener;
        if (!FileUtils.isFileExists(this.mVideoSet.mainVideoPath)) {
            onError(21);
            return;
        }
        VideoInfo videoInfo = FFMPEGLoader.getVideoInfo(this.mVideoSet.mainVideoPath);
        if (videoInfo == null) {
            videoInfo = new VideoInfo();
        }
        Timber.Tree tag = Timber.tag("VEdit");
        tag.mo18i("videoInfo:" + videoInfo, new Object[0]);
        ConcatVideoListener concatVideoListener2 = this.mConcatVideoListener;
        if (concatVideoListener2 != null) {
            concatVideoListener2.onInfo(videoInfo);
        }
    }

    @Override // com.ffmpeg.util.ConcatVideoListener
    public void onError(final int i) {
        if (this.mConcatVideoListener != null) {
            this.mainUiHandler.post(new Runnable() { // from class: com.ffmpeg.util.ConcatVideo.4
                @Override // java.lang.Runnable
                public void run() {
                    ConcatVideo.this.mConcatVideoListener.onError(i);
                }
            });
        }
    }

    @Override // com.ffmpeg.util.ConcatVideoListener
    public /* synthetic */ void onInfo(VideoInfo videoInfo) {
        ConcatVideoListener.CC.$default$onInfo(this, videoInfo);
    }

    @Override // com.ffmpeg.util.ConcatVideoListener
    public void onProgress(final int i) {
        ConcatVideoListener concatVideoListener = this.mConcatVideoListener;
        if (concatVideoListener != null) {
            if (i == 200) {
                concatVideoListener.onSuccess(this.mVideoSet.getMainVideoPath());
            } else if (i == 100) {
                onSuccess("");
            } else {
                this.mainUiHandler.post(new Runnable() { // from class: com.ffmpeg.util.ConcatVideo.6
                    @Override // java.lang.Runnable
                    public void run() {
                        ConcatVideo.this.mConcatVideoListener.onProgress(i);
                    }
                });
            }
        }
    }

    @Override // com.ffmpeg.util.ConcatVideoListener
    public void onSuccess(final String str) {
        if (this.mConcatVideoListener != null) {
            this.mainUiHandler.post(new Runnable() { // from class: com.ffmpeg.util.ConcatVideo.5
                @Override // java.lang.Runnable
                public void run() {
                    ConcatVideo.this.mConcatVideoListener.onSuccess(StringUtils.isEmpty(str) ? ConcatVideo.this.mVideoSet.getOutputVideoPath() : str);
                }
            });
        }
    }

    public void setLogoFile(int i) {
        String str = this.rootPath + File.separator + "m_logo.png";
        ResourceUtils.copyFileFromRaw(i, str);
        this.mVideoSet.setLogoPath(str);
    }
}
