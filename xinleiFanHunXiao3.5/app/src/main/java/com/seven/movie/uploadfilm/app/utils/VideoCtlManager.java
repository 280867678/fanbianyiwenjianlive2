package com.seven.movie.uploadfilm.app.utils;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileUtils;
import com.common.use.util.ImageUtils;
import com.common.use.util.PathUtils;
import com.luck.picture.lib.config.PictureConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\u0006\u0010\u0018\u001a\u00020\u000eJ\b\u0010\u0019\u001a\u00020\u0004H\u0002J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/utils/VideoCtlManager;", "", "()V", "VIDEO_FOLDER", "", "coverVideoPath", "getCoverVideoPath", "()Ljava/lang/String;", "setCoverVideoPath", "(Ljava/lang/String;)V", PictureConfig.EXTRA_VIDEO_PATH, "getVideoPath", "setVideoPath", "changeCoverVideo", "", "coverBitmap", "Landroid/graphics/Bitmap;", "clearCache", "copyVideo2Cache", "generaFirstFrameCoverVideo", "getCoverVideoName", "getFirstBitmap", "path", "getUploadPath", "getVideoInfo", "getVideoName", "initVideo", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class VideoCtlManager {
    private static final String VIDEO_FOLDER = "upload_folder";
    public static final VideoCtlManager INSTANCE = new VideoCtlManager();
    @NotNull
    private static String videoPath = "";
    @NotNull
    private static String coverVideoPath = "";

    public final void changeCoverVideo(@NotNull String coverVideoPath2) {
        Intrinsics.checkNotNullParameter(coverVideoPath2, "coverVideoPath");
    }

    public final void getVideoInfo() {
    }

    private VideoCtlManager() {
    }

    @NotNull
    public final String getVideoPath() {
        return videoPath;
    }

    public final void setVideoPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        videoPath = str;
    }

    @NotNull
    public final String getCoverVideoPath() {
        return coverVideoPath;
    }

    public final void setCoverVideoPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        coverVideoPath = str;
    }

    public final void initVideo(@NotNull String videoPath2) {
        Intrinsics.checkNotNullParameter(videoPath2, "videoPath");
        clearCache();
        copyVideo2Cache(videoPath2);
        generaFirstFrameCoverVideo();
    }

    private final void copyVideo2Cache(String str) {
        File file = new File(getUploadPath());
        if (!FileUtils.isFileExists(file)) {
            FileUtils.createOrExistsDir(file);
        }
        String str2 = getUploadPath() + getVideoName();
        FileUtils.copyFile(str, str2);
        videoPath = str2;
    }

    private final void generaFirstFrameCoverVideo() {
        coverVideoPath = getUploadPath() + getCoverVideoName();
        ImageUtils.save(getFirstBitmap(videoPath), coverVideoPath, Bitmap.CompressFormat.JPEG);
    }

    public final void changeCoverVideo(@Nullable Bitmap bitmap) {
        coverVideoPath = getUploadPath() + getCoverVideoName();
        ImageUtils.save(bitmap, coverVideoPath, Bitmap.CompressFormat.JPEG);
    }

    private final String getUploadPath() {
        return PathUtils.getInternalAppCachePath() + File.separator + VIDEO_FOLDER + File.separator;
    }

    private final String getCoverVideoName() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        Intrinsics.checkNotNullExpressionValue(sessionUser, "MMKVSessionManager.getDefault().sessionUser!!");
        sb2.append(sessionUser.getUserId());
        sb2.append(System.currentTimeMillis());
        sb2.append(videoPath);
        sb.append(EncryptUtils.encryptMD5ToString(sb2.toString()));
        sb.append(".jpg");
        return sb.toString();
    }

    private final String getVideoName() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        Intrinsics.checkNotNullExpressionValue(sessionUser, "MMKVSessionManager.getDefault().sessionUser!!");
        sb2.append(sessionUser.getUserId());
        sb2.append(System.currentTimeMillis());
        sb2.append(videoPath);
        sb.append(EncryptUtils.encryptMD5ToString(sb2.toString()));
        sb.append(".mp4");
        return sb.toString();
    }

    private final Bitmap getFirstBitmap(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime(100000L, 2);
    }

    public final void clearCache() {
        FileUtils.deleteAllInDir(new File(getUploadPath()));
    }
}
