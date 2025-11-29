package com.niming.weipa.model;

import androidx.annotation.Keep;
import com.alipay.sdk.util.C1708j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoAuthResult.kt */
@Keep
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u001d\u001a\u00020\u001aJ\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/model/VideoAuthResult;", "", "code", "", "message", "", C1708j.f11548c, "Lcom/niming/weipa/model/VideoInfo;", "(ILjava/lang/String;Lcom/niming/weipa/model/VideoInfo;)V", "getCode", "()I", "setCode", "(I)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getResult", "()Lcom/niming/weipa/model/VideoInfo;", "setResult", "(Lcom/niming/weipa/model/VideoInfo;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "isOk", "toString", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class VideoAuthResult {
    private int code;
    @NotNull
    private String message;
    @Nullable
    private VideoInfo result;

    @NotNull
    public static /* synthetic */ VideoAuthResult copy$default(VideoAuthResult videoAuthResult, int i, String str, VideoInfo videoInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = videoAuthResult.code;
        }
        if ((i2 & 2) != 0) {
            str = videoAuthResult.message;
        }
        if ((i2 & 4) != 0) {
            videoInfo = videoAuthResult.result;
        }
        return videoAuthResult.copy(i, str, videoInfo);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final VideoInfo component3() {
        return this.result;
    }

    @NotNull
    public final VideoAuthResult copy(int i, @NotNull String message, @Nullable VideoInfo videoInfo) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        return new VideoAuthResult(i, message, videoInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof VideoAuthResult) {
                VideoAuthResult videoAuthResult = (VideoAuthResult) obj;
                if (!(this.code == videoAuthResult.code) || !Intrinsics.areEqual(this.message, videoAuthResult.message) || !Intrinsics.areEqual(this.result, videoAuthResult.result)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.code * 31;
        String str = this.message;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        VideoInfo videoInfo = this.result;
        if (videoInfo != null) {
            i2 = videoInfo.hashCode();
        }
        return hashCode + i2;
    }

    @NotNull
    public String toString() {
        return "VideoAuthResult(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }

    public VideoAuthResult(int i, @NotNull String message, @Nullable VideoInfo videoInfo) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        this.code = i;
        this.message = message;
        this.result = videoInfo;
    }

    public final int getCode() {
        return this.code;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.message = str;
    }

    @Nullable
    public final VideoInfo getResult() {
        return this.result;
    }

    public final void setResult(@Nullable VideoInfo videoInfo) {
        this.result = videoInfo;
    }

    public final boolean isOk() {
        return this.code == 0;
    }
}
