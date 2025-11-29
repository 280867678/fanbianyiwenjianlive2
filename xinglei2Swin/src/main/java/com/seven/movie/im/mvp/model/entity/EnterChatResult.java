package com.seven.movie.im.mvp.model.entity;

import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\b\u0010,\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001a\u0010%\u001a\u00020\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010(\u001a\u00020\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!¨\u0006-"}, d2 = {"Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "", "()V", "avatarUrl", "", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "block", "", "getBlock", "()Z", "setBlock", "(Z)V", "chatId", "getChatId", "setChatId", "lastMsgList", "", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "getLastMsgList", "()Ljava/util/List;", "setLastMsgList", "(Ljava/util/List;)V", "nickName", "getNickName", "setNickName", "otherUid", "", "getOtherUid", "()I", "setOtherUid", "(I)V", "systemTip", "getSystemTip", "setSystemTip", "watchMsgType", "getWatchMsgType", "setWatchMsgType", "watchSecond", "getWatchSecond", "setWatchSecond", "fetchMsgList", "toString", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class EnterChatResult {
    @NotNull
    private String avatarUrl;
    private boolean block;
    @NotNull
    private String chatId;
    @Nullable
    private List<MsgInfo> lastMsgList;
    @NotNull
    private String nickName;
    private int otherUid;
    @NotNull
    private String systemTip;
    private int watchMsgType = -1;
    private int watchSecond;

    public EnterChatResult() {
        String str = "";
        this.avatarUrl = str;
        this.chatId = str;
        this.nickName = str;
        this.systemTip = str;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarUrl = str;
    }

    public final boolean getBlock() {
        return this.block;
    }

    public final void setBlock(boolean z) {
        this.block = z;
    }

    @NotNull
    public final String getChatId() {
        return this.chatId;
    }

    public final void setChatId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatId = str;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    @Nullable
    public final List<MsgInfo> getLastMsgList() {
        return this.lastMsgList;
    }

    public final void setLastMsgList(@Nullable List<MsgInfo> list) {
        this.lastMsgList = list;
    }

    @Nullable
    public final List<MsgInfo> fetchMsgList() {
        Iterable<MsgInfo> iterable = this.lastMsgList;
        if (iterable != null) {
            for (MsgInfo avatarUrl : iterable) {
                avatarUrl.setAvatarUrl(this.avatarUrl);
            }
        }
        return this.lastMsgList;
    }

    public final int getOtherUid() {
        return this.otherUid;
    }

    public final void setOtherUid(int i) {
        this.otherUid = i;
    }

    @NotNull
    public final String getSystemTip() {
        return this.systemTip;
    }

    public final void setSystemTip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.systemTip = str;
    }

    public final int getWatchMsgType() {
        return this.watchMsgType;
    }

    public final void setWatchMsgType(int i) {
        this.watchMsgType = i;
    }

    public final int getWatchSecond() {
        return this.watchSecond;
    }

    public final void setWatchSecond(int i) {
        this.watchSecond = i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EnterChatResult(avatarUrl='");
        stringBuilder.append(this.avatarUrl);
        stringBuilder.append("', block=");
        stringBuilder.append(this.block);
        stringBuilder.append(", chatId='");
        stringBuilder.append(this.chatId);
        stringBuilder.append("', lastMsgList=");
        stringBuilder.append(this.lastMsgList);
        stringBuilder.append(", otherUid=");
        stringBuilder.append(this.otherUid);
        stringBuilder.append(", systemTip='");
        stringBuilder.append(this.systemTip);
        stringBuilder.append("', watchMsgType=");
        stringBuilder.append(this.watchMsgType);
        stringBuilder.append(", watchSecond=");
        stringBuilder.append(this.watchSecond);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
