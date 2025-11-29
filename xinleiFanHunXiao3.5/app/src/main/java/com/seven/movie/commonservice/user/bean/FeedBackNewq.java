package com.seven.movie.commonservice.user.bean;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001a\u0010!\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001a\u0010$\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001a\u0010*\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001c\u00106\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\b¨\u00069"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/FeedBackNewq;", "", "()V", "clientFailReason", "", "getClientFailReason", "()Ljava/lang/String;", "setClientFailReason", "(Ljava/lang/String;)V", "coverPath", "getCoverPath", "setCoverPath", "dimension", "getDimension", "setDimension", "duration", "", "getDuration", "()I", "setDuration", "(I)V", "imgs", "", "getImgs", "()Ljava/util/List;", "setImgs", "(Ljava/util/List;)V", "objId", "getObjId", "setObjId", "playFlag", "getPlayFlag", "setPlayFlag", "qaCfId", "getQaCfId", "setQaCfId", "qaId", "getQaId", "setQaId", "questionDesc", "getQuestionDesc", "setQuestionDesc", "rotate", "getRotate", "setRotate", "size", "", "getSize", "()J", "setSize", "(J)V", "vodName", "getVodName", "setVodName", "vodPath", "getVodPath", "setVodPath", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class FeedBackNewq {
    @Nullable
    private String clientFailReason;
    @Nullable
    private String coverPath;
    @Nullable
    private String dimension;
    private int duration;
    @Nullable
    private List<String> imgs;
    @Nullable
    private String objId;
    private int playFlag;
    private int qaCfId;
    private int qaId;
    @Nullable
    private String questionDesc;
    private int rotate;
    private long size;
    @Nullable
    private String vodName;
    @Nullable
    private String vodPath;

    @Nullable
    public final List<String> getImgs() {
        return this.imgs;
    }

    public final void setImgs(@Nullable List<String> list) {
        this.imgs = list;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final void setRotate(int i) {
        this.rotate = i;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    @Nullable
    public final String getDimension() {
        return this.dimension;
    }

    public final void setDimension(@Nullable String str) {
        this.dimension = str;
    }

    @Nullable
    public final String getObjId() {
        return this.objId;
    }

    public final void setObjId(@Nullable String str) {
        this.objId = str;
    }

    public final int getPlayFlag() {
        return this.playFlag;
    }

    public final void setPlayFlag(int i) {
        this.playFlag = i;
    }

    public final int getQaCfId() {
        return this.qaCfId;
    }

    public final void setQaCfId(int i) {
        this.qaCfId = i;
    }

    public final int getQaId() {
        return this.qaId;
    }

    public final void setQaId(int i) {
        this.qaId = i;
    }

    @Nullable
    public final String getQuestionDesc() {
        return this.questionDesc;
    }

    public final void setQuestionDesc(@Nullable String str) {
        this.questionDesc = str;
    }

    public final long getSize() {
        return this.size;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    @Nullable
    public final String getVodName() {
        return this.vodName;
    }

    public final void setVodName(@Nullable String str) {
        this.vodName = str;
    }

    @Nullable
    public final String getVodPath() {
        return this.vodPath;
    }

    public final void setVodPath(@Nullable String str) {
        this.vodPath = str;
    }

    @Nullable
    public final String getCoverPath() {
        return this.coverPath;
    }

    public final void setCoverPath(@Nullable String str) {
        this.coverPath = str;
    }

    @Nullable
    public final String getClientFailReason() {
        return this.clientFailReason;
    }

    public final void setClientFailReason(@Nullable String str) {
        this.clientFailReason = str;
    }
}
