package com.seven.movie.commonservice.uploadfile.bean;

import android.graphics.Bitmap;
import com.tencent.smtt.sdk.TbsReaderView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u001a\u0010\u001e\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001a\u0010!\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m104d2 = {"Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "", "()V", "coverVideoPath", "", "getCoverVideoPath", "()Ljava/lang/String;", "setCoverVideoPath", "(Ljava/lang/String;)V", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "fileId", "", "getFileId", "()I", "setFileId", "(I)V", "fileMaxSize", "getFileMaxSize", "setFileMaxSize", TbsReaderView.KEY_FILE_PATH, "getFilePath", "setFilePath", "maxDuration", "getMaxDuration", "setMaxDuration", "mediaType", "getMediaType", "setMediaType", "minDuration", "getMinDuration", "setMinDuration", "videoBitmap", "Landroid/graphics/Bitmap;", "getVideoBitmap", "()Landroid/graphics/Bitmap;", "setVideoBitmap", "(Landroid/graphics/Bitmap;)V", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PhoneMedia {
    public static final Companion Companion = new Companion(null);
    public static final int MEDIA_TYPE_IMG = 1;
    public static final int MEDIA_TYPE_VIDEO = 2;
    private long duration;
    private int fileMaxSize;
    private int maxDuration;
    private int minDuration;
    @Nullable
    private Bitmap videoBitmap;
    private int fileId = -1;
    @NotNull
    private String filePath = "";
    private int mediaType = 1;
    @NotNull
    private String coverVideoPath = "";

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia$Companion;", "", "()V", "MEDIA_TYPE_IMG", "", "MEDIA_TYPE_VIDEO", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getFileId() {
        return this.fileId;
    }

    public final void setFileId(int i) {
        this.fileId = i;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    public final void setFilePath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filePath = str;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    @Nullable
    public final Bitmap getVideoBitmap() {
        return this.videoBitmap;
    }

    public final void setVideoBitmap(@Nullable Bitmap bitmap) {
        this.videoBitmap = bitmap;
    }

    @NotNull
    public final String getCoverVideoPath() {
        return this.coverVideoPath;
    }

    public final void setCoverVideoPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverVideoPath = str;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final void setMaxDuration(int i) {
        this.maxDuration = i;
    }

    public final int getMinDuration() {
        return this.minDuration;
    }

    public final void setMinDuration(int i) {
        this.minDuration = i;
    }

    public final int getFileMaxSize() {
        return this.fileMaxSize;
    }

    public final void setFileMaxSize(int i) {
        this.fileMaxSize = i;
    }
}
