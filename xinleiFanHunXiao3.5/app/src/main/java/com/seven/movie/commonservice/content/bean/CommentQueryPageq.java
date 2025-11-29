package com.seven.movie.commonservice.content.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/CommentQueryPageq;", "", "commentType", "", "objId", "parentId", "(IILjava/lang/Integer;)V", "getCommentType", "()I", "setCommentType", "(I)V", "getObjId", "setObjId", "getParentId", "()Ljava/lang/Integer;", "setParentId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CommentQueryPageq {
    public static final int COMMENTTYPE_COMMENT = 11;
    public static final int COMMENTTYPE_PUSH_MOVIE = 10;
    public static final Companion Companion = new Companion(null);
    private int commentType;
    private int objId;
    @Nullable
    private Integer parentId;

    public CommentQueryPageq(int i, int i2, @Nullable Integer num) {
        this.commentType = i;
        this.objId = i2;
        this.parentId = num;
    }

    public final int getCommentType() {
        return this.commentType;
    }

    public final void setCommentType(int i) {
        this.commentType = i;
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    public /* synthetic */ CommentQueryPageq(int i, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : num);
    }

    @Nullable
    public final Integer getParentId() {
        return this.parentId;
    }

    public final void setParentId(@Nullable Integer num) {
        this.parentId = num;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/CommentQueryPageq$Companion;", "", "()V", "COMMENTTYPE_COMMENT", "", "COMMENTTYPE_PUSH_MOVIE", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
