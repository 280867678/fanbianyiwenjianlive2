package com.seven.movie.commonservice.operation.bean;

import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR.\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u0006'"}, d2 = {"Lcom/seven/movie/commonservice/operation/bean/PlayLog;", "", "()V", "playTime", "", "getPlayTime", "()J", "setPlayTime", "(J)V", "searchKey", "", "getSearchKey", "()Ljava/lang/String;", "setSearchKey", "(Ljava/lang/String;)V", "startTime", "getStartTime", "setStartTime", "tagList", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/operation/bean/VodTagLog;", "Lkotlin/collections/ArrayList;", "getTagList", "()Ljava/util/ArrayList;", "setTagList", "(Ljava/util/ArrayList;)V", "vodDuration", "", "getVodDuration", "()I", "setVodDuration", "(I)V", "vodId", "getVodId", "setVodId", "vodType", "getVodType", "setVodType", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class PlayLog {
    private long playTime;
    @Nullable
    private String searchKey = "";
    private long startTime;
    @Nullable
    private ArrayList<VodTagLog> tagList;
    private int vodDuration;
    private int vodId;
    private int vodType;

    public final long getPlayTime() {
        return this.playTime;
    }

    public final void setPlayTime(long j) {
        this.playTime = j;
    }

    @Nullable
    public final ArrayList<VodTagLog> getTagList() {
        return this.tagList;
    }

    public final void setTagList(@Nullable ArrayList<VodTagLog> arrayList) {
        this.tagList = arrayList;
    }

    public final int getVodId() {
        return this.vodId;
    }

    public final void setVodId(int i) {
        this.vodId = i;
    }

    public final int getVodType() {
        return this.vodType;
    }

    public final void setVodType(int i) {
        this.vodType = i;
    }

    @Nullable
    public final String getSearchKey() {
        return this.searchKey;
    }

    public final void setSearchKey(@Nullable String str) {
        this.searchKey = str;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final int getVodDuration() {
        return this.vodDuration;
    }

    public final void setVodDuration(int i) {
        this.vodDuration = i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayLog(playTime=");
        stringBuilder.append(this.playTime);
        stringBuilder.append(", tagList=");
        stringBuilder.append(this.tagList);
        stringBuilder.append(", vodId=");
        stringBuilder.append(this.vodId);
        stringBuilder.append(", vodType=");
        stringBuilder.append(this.vodType);
        stringBuilder.append(", searchKey=");
        stringBuilder.append(this.searchKey);
        stringBuilder.append(", startTime=");
        stringBuilder.append(this.startTime);
        stringBuilder.append(", vodDuration=");
        stringBuilder.append(this.vodDuration);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
