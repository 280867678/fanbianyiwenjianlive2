package com.seven.movie.commonres.entity;

import android.graphics.Bitmap;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\u0010H\u0016J\u0006\u0010\"\u001a\u00020\u0004J\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000$J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020%J\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00000$2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020%0$R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006,"}, m104d2 = {"Lcom/seven/movie/commonres/entity/PostFile;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "coverVideoPath", "", "getCoverVideoPath", "()Ljava/lang/String;", "setCoverVideoPath", "(Ljava/lang/String;)V", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "fileId", "", "getFileId", "()I", "setFileId", "(I)V", TbsReaderView.KEY_FILE_PATH, "getFilePath", "setFilePath", "videoBitmap", "Landroid/graphics/Bitmap;", "getVideoBitmap", "()Landroid/graphics/Bitmap;", "setVideoBitmap", "(Landroid/graphics/Bitmap;)V", "viewType", "getViewType", "setViewType", "getItemType", "getVideoDuration", "toPhoneMedias", "", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "postFiles", "toPostFile", "phoneMedia", "toPostFiles", "phoneMedias", "Companion", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PostFile implements MultiItemEntity {
    public static final Companion Companion = new Companion(null);
    public static final int VIEW_TYPE_ADD = 0;
    public static final int VIEW_TYPE_EXAMPLE = 3;
    public static final int VIEW_TYPE_IMG = 1;
    public static final int VIEW_TYPE_VIDEO = 2;
    private long duration;
    @Nullable
    private Bitmap videoBitmap;
    private int viewType;
    private int fileId = -1;
    @NotNull
    private String filePath = "";
    @NotNull
    private String coverVideoPath = "";

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/commonres/entity/PostFile$Companion;", "", "()V", "VIEW_TYPE_ADD", "", "VIEW_TYPE_EXAMPLE", "VIEW_TYPE_IMG", "VIEW_TYPE_VIDEO", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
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

    public final int getViewType() {
        return this.viewType;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    public final void setFilePath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filePath = str;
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

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.viewType;
    }

    @NotNull
    public final List<PhoneMedia> toPhoneMedias(@NotNull List<PostFile> postFiles) {
        Intrinsics.checkNotNullParameter(postFiles, "postFiles");
        ArrayList arrayList = new ArrayList();
        if (postFiles.isEmpty()) {
            return arrayList;
        }
        for (PostFile postFile : postFiles) {
            if (postFile.viewType != 0) {
                PhoneMedia phoneMedia = new PhoneMedia();
                phoneMedia.setFileId(postFile.fileId);
                phoneMedia.setFilePath(postFile.filePath);
                phoneMedia.setDuration(postFile.duration);
                phoneMedia.setVideoBitmap(postFile.videoBitmap);
                phoneMedia.setCoverVideoPath(postFile.coverVideoPath);
                arrayList.add(phoneMedia);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<PostFile> toPostFiles(@NotNull List<PhoneMedia> phoneMedias) {
        Intrinsics.checkNotNullParameter(phoneMedias, "phoneMedias");
        ArrayList arrayList = new ArrayList();
        if (phoneMedias.isEmpty()) {
            return arrayList;
        }
        for (PhoneMedia phoneMedia : phoneMedias) {
            arrayList.add(toPostFile(phoneMedia));
        }
        return arrayList;
    }

    @NotNull
    public final PostFile toPostFile(@NotNull PhoneMedia phoneMedia) {
        Intrinsics.checkNotNullParameter(phoneMedia, "phoneMedia");
        PostFile postFile = new PostFile();
        postFile.fileId = phoneMedia.getFileId();
        postFile.filePath = phoneMedia.getFilePath();
        postFile.viewType = phoneMedia.getMediaType();
        postFile.duration = phoneMedia.getDuration();
        postFile.videoBitmap = phoneMedia.getVideoBitmap();
        postFile.coverVideoPath = phoneMedia.getCoverVideoPath();
        return postFile;
    }

    @NotNull
    public final String getVideoDuration() {
        String stringForTime = TimeUtils.stringForTime((int) this.duration);
        Intrinsics.checkNotNullExpressionValue(stringForTime, "TimeUtils.stringForTime(duration.toInt())");
        return stringForTime;
    }
}
