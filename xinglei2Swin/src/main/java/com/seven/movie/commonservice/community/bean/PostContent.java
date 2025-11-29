package com.seven.movie.commonservice.community.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010?\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000eR\u001a\u0010'\u001a\u00020(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR \u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R\u001e\u00103\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00109\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\bR\u001a\u0010<\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010\u000e¨\u0006@"}, d2 = {"Lcom/seven/movie/commonservice/community/bean/PostContent;", "", "()V", "askContent", "", "getAskContent", "()Ljava/lang/String;", "setAskContent", "(Ljava/lang/String;)V", "bounty", "", "getBounty", "()I", "setBounty", "(I)V", "coverImg", "getCoverImg", "setCoverImg", "dimension", "getDimension", "setDimension", "duration", "getDuration", "setDuration", "endDay", "getEndDay", "setEndDay", "imgs", "", "getImgs", "()Ljava/util/List;", "setImgs", "(Ljava/util/List;)V", "postsContent", "getPostsContent", "setPostsContent", "rotate", "getRotate", "setRotate", "size", "", "getSize", "()J", "setSize", "(J)V", "sn", "getSn", "setSn", "tagIds", "getTagIds", "setTagIds", "vodId", "getVodId", "()Ljava/lang/Integer;", "setVodId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "vodPath", "getVodPath", "setVodPath", "vodType", "getVodType", "setVodType", "toString", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class PostContent {
    @NotNull
    private String askContent;
    private int bounty;
    @Nullable
    private String coverImg;
    @Nullable
    private String dimension;
    private int duration;
    private int endDay;
    @Nullable
    private List<String> imgs;
    @NotNull
    private String postsContent;
    private int rotate;
    private long size;
    @NotNull
    private String sn;
    @NotNull
    private List<Integer> tagIds = new ArrayList();
    @Nullable
    private Integer vodId;
    @Nullable
    private String vodPath;
    private int vodType;

    public PostContent() {
        String str = "";
        this.postsContent = str;
        this.sn = str;
        this.askContent = str;
    }

    @Nullable
    public final String getCoverImg() {
        return this.coverImg;
    }

    public final void setCoverImg(@Nullable String str) {
        this.coverImg = str;
    }

    @Nullable
    public final String getDimension() {
        return this.dimension;
    }

    public final void setDimension(@Nullable String str) {
        this.dimension = str;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    @Nullable
    public final List<String> getImgs() {
        return this.imgs;
    }

    public final void setImgs(@Nullable List<String> list) {
        this.imgs = list;
    }

    @NotNull
    public final String getPostsContent() {
        return this.postsContent;
    }

    public final void setPostsContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postsContent = str;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final void setRotate(int i) {
        this.rotate = i;
    }

    public final long getSize() {
        return this.size;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    @NotNull
    public final String getSn() {
        return this.sn;
    }

    public final void setSn(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sn = str;
    }

    @NotNull
    public final List<Integer> getTagIds() {
        return this.tagIds;
    }

    public final void setTagIds(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tagIds = list;
    }

    @Nullable
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@Nullable String str) {
        this.vodPath = str;
    }

    @NotNull
    public final String getAskContent() {
        return this.askContent;
    }

    public final void setAskContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.askContent = str;
    }

    public final int getBounty() {
        return this.bounty;
    }

    public final void setBounty(int i) {
        this.bounty = i;
    }

    public final int getEndDay() {
        return this.endDay;
    }

    public final void setEndDay(int i) {
        this.endDay = i;
    }

    public final int getVodType() {
        return this.vodType;
    }

    public final void setVodType(int i) {
        this.vodType = i;
    }

    @Nullable
    public final Integer getVodId() {
        return this.vodId;
    }

    public final void setVodId(@Nullable Integer num) {
        this.vodId = num;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PostContent(coverImg=");
        stringBuilder.append(this.coverImg);
        stringBuilder.append(", dimension=");
        stringBuilder.append(this.dimension);
        stringBuilder.append(", duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(", imgs=");
        stringBuilder.append(this.imgs);
        stringBuilder.append(", postsContent='");
        stringBuilder.append(this.postsContent);
        stringBuilder.append("', rotate=");
        stringBuilder.append(this.rotate);
        stringBuilder.append(", size=");
        stringBuilder.append(this.size);
        stringBuilder.append(", sn='");
        stringBuilder.append(this.sn);
        stringBuilder.append("', tagIds=");
        stringBuilder.append(this.tagIds);
        stringBuilder.append(", vodPath=");
        stringBuilder.append(this.vodPath);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
