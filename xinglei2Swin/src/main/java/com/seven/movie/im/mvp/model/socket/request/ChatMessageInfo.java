package com.seven.movie.im.mvp.model.socket.request;

import com.facebook.common.util.UriUtil;
import defpackage.C$r8$java8methods$utility$Long$hashCode$IJ;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/request/ChatMessageInfo;", "", "toUid", "", "content", "", "(JLjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getToUid", "()J", "setToUid", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMessageInfo {
    @NotNull
    private String content;
    private long toUid;

    public static /* synthetic */ ChatMessageInfo copy$default(ChatMessageInfo chatMessageInfo, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = chatMessageInfo.toUid;
        }
        if ((i & 2) != 0) {
            str = chatMessageInfo.content;
        }
        return chatMessageInfo.copy(j, str);
    }

    public final long component1() {
        return this.toUid;
    }

    @NotNull
    public final String component2() {
        return this.content;
    }

    @NotNull
    public final ChatMessageInfo copy(long j, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        return new ChatMessageInfo(j, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof ChatMessageInfo) {
                ChatMessageInfo chatMessageInfo = (ChatMessageInfo) obj;
                if (this.toUid == chatMessageInfo.toUid && Intrinsics.areEqual(this.content, chatMessageInfo.content)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = C$r8$java8methods$utility$Long$hashCode$IJ.hashCode(this.toUid) * 31;
        String str = this.content;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChatMessageInfo(toUid=");
        stringBuilder.append(this.toUid);
        stringBuilder.append(", content=");
        stringBuilder.append(this.content);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public ChatMessageInfo(long j, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        this.toUid = j;
        this.content = str;
    }

    public final long getToUid() {
        return this.toUid;
    }

    public final void setToUid(long j) {
        this.toUid = j;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }
}
