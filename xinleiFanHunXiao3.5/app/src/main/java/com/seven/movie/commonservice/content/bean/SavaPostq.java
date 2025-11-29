package com.seven.movie.commonservice.content.bean;

import com.facebook.common.util.UriUtil;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001f¨\u0006$"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/SavaPostq;", "", "()V", "appendixType", "", "getAppendixType", "()I", "setAppendixType", "(I)V", "commentType", "getCommentType", "setCommentType", UriUtil.LOCAL_CONTENT_SCHEME, "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "ids", "", "getIds", "()Ljava/util/List;", "setIds", "(Ljava/util/List;)V", "imgPath", "getImgPath", "setImgPath", "objId", "getObjId", "()Ljava/lang/Integer;", "setObjId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "parentId", "getParentId", "setParentId", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SavaPostq {
    private int appendixType;
    private int commentType;
    @Nullable
    private String content;
    @Nullable
    private List<Integer> ids;
    @Nullable
    private List<String> imgPath;
    @Nullable
    private Integer objId;
    @Nullable
    private Integer parentId;

    public final int getAppendixType() {
        return this.appendixType;
    }

    public final void setAppendixType(int i) {
        this.appendixType = i;
    }

    public final int getCommentType() {
        return this.commentType;
    }

    public final void setCommentType(int i) {
        this.commentType = i;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @Nullable
    public final List<Integer> getIds() {
        return this.ids;
    }

    public final void setIds(@Nullable List<Integer> list) {
        this.ids = list;
    }

    @Nullable
    public final List<String> getImgPath() {
        return this.imgPath;
    }

    public final void setImgPath(@Nullable List<String> list) {
        this.imgPath = list;
    }

    @Nullable
    public final Integer getObjId() {
        return this.objId;
    }

    public final void setObjId(@Nullable Integer num) {
        this.objId = num;
    }

    @Nullable
    public final Integer getParentId() {
        return this.parentId;
    }

    public final void setParentId(@Nullable Integer num) {
        this.parentId = num;
    }
}
