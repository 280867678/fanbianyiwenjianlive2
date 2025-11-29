package com.seven.movie.commonservice.lvideo.bean;

import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.content.bean.VideoSize;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u00100\u001a\u0002012\u0006\u0010\r\u001a\u00020\u000eR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u001c\u0010-\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 ¨\u00062"}, d2 = {"Lcom/seven/movie/commonservice/lvideo/bean/LongVideoReview;", "", "()V", "auditState", "", "getAuditState", "()Ljava/lang/Integer;", "setAuditState", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "id", "getId", "setId", "isUseVideoHost", "", "()Z", "setUseVideoHost", "(Z)V", "limitTime", "getLimitTime", "setLimitTime", "m3u8FormatMap", "Lcom/seven/movie/commonservice/ad/bean/VideoType;", "getM3u8FormatMap", "()Lcom/seven/movie/commonservice/ad/bean/VideoType;", "setM3u8FormatMap", "(Lcom/seven/movie/commonservice/ad/bean/VideoType;)V", "reviewName", "", "getReviewName", "()Ljava/lang/String;", "setReviewName", "(Ljava/lang/String;)V", "rotate", "getRotate", "setRotate", "sizeMap", "Lcom/seven/movie/commonservice/content/bean/VideoSize;", "getSizeMap", "()Lcom/seven/movie/commonservice/content/bean/VideoSize;", "setSizeMap", "(Lcom/seven/movie/commonservice/content/bean/VideoSize;)V", "upName", "getUpName", "setUpName", "vodName", "getVodName", "setVodName", "changeUseVideoHost", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class LongVideoReview {
    @Nullable
    private Integer auditState;
    @Nullable
    private Integer id;
    private boolean isUseVideoHost;
    @Nullable
    private Integer limitTime;
    @Nullable
    private VideoType m3u8FormatMap;
    @Nullable
    private String reviewName;
    @Nullable
    private Integer rotate;
    @Nullable
    private VideoSize sizeMap;
    @Nullable
    private String upName;
    @Nullable
    private String vodName = "";

    public LongVideoReview() {
        Integer valueOf = Integer.valueOf(0);
        this.id = valueOf;
        this.rotate = valueOf;
        this.auditState = valueOf;
        this.limitTime = valueOf;
        this.isUseVideoHost = true;
    }

    @Nullable
    public final VideoType getM3u8FormatMap() {
        return this.m3u8FormatMap;
    }

    public final void setM3u8FormatMap(@Nullable VideoType videoType) {
        this.m3u8FormatMap = videoType;
    }

    @Nullable
    public final VideoSize getSizeMap() {
        return this.sizeMap;
    }

    public final void setSizeMap(@Nullable VideoSize videoSize) {
        this.sizeMap = videoSize;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    public final void setId(@Nullable Integer num) {
        this.id = num;
    }

    @Nullable
    public final String getVodName() {
        return this.vodName;
    }

    public final void setVodName(@Nullable String str) {
        this.vodName = str;
    }

    @Nullable
    public final Integer getRotate() {
        return this.rotate;
    }

    public final void setRotate(@Nullable Integer num) {
        this.rotate = num;
    }

    @Nullable
    public final Integer getAuditState() {
        return this.auditState;
    }

    public final void setAuditState(@Nullable Integer num) {
        this.auditState = num;
    }

    @Nullable
    public final String getReviewName() {
        return this.reviewName;
    }

    public final void setReviewName(@Nullable String str) {
        this.reviewName = str;
    }

    @Nullable
    public final String getUpName() {
        return this.upName;
    }

    public final void setUpName(@Nullable String str) {
        this.upName = str;
    }

    @Nullable
    public final Integer getLimitTime() {
        return this.limitTime;
    }

    public final void setLimitTime(@Nullable Integer num) {
        this.limitTime = num;
    }

    public final boolean isUseVideoHost() {
        return this.isUseVideoHost;
    }

    public final void setUseVideoHost(boolean z) {
        this.isUseVideoHost = z;
    }

    public final void changeUseVideoHost(boolean z) {
        this.isUseVideoHost = z;
        VideoType videoType = this.m3u8FormatMap;
        if (videoType != null) {
            videoType.setUseVideoHost(z);
        }
    }
}
