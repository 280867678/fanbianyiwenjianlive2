package com.seven.movie.comment.view.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.seven.movie.comment.C3932R;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.comment.bean.QQueryComment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004J\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0004J\u0006\u0010$\u001a\u00020 J\u0006\u0010%\u001a\u00020 J\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020\u0004J\b\u0010)\u001a\u00020\u0004H\u0016J\u0006\u0010*\u001a\u00020\u0010J\b\u0010+\u001a\u00020 H\u0002J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u000e\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0004J\u000e\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\u001aJ\u0006\u00101\u001a\u00020 R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u00063"}, m104d2 = {"Lcom/seven/movie/comment/view/entity/CommentExtends;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "commentExtendsCount", "", "getCommentExtendsCount", "()I", "setCommentExtendsCount", "(I)V", "currentExpandCount", "getCurrentExpandCount", "setCurrentExpandCount", "extendsStatus", "getExtendsStatus", "setExtendsStatus", "loadFinish", "", "getLoadFinish", "()Z", "setLoadFinish", "(Z)V", "loadingCommentStatus", "getLoadingCommentStatus", "setLoadingCommentStatus", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "Lcom/seven/movie/commonservice/comment/bean/QQueryComment;", "getRequest", "()Lcom/seven/movie/commonservice/api/BasePageReq;", "setRequest", "(Lcom/seven/movie/commonservice/api/BasePageReq;)V", "addAllCount", "", "count", "addExpandCount", "addCount", "addReplyComment", "collapse", "extendsStatusDesc", "", "extendsStatusSign", "getItemType", "hasExpand", "initPage", "nextPage", "setLastVideoId", "lastVideoId", "setRequestData", "param", "showChildLine", "Companion", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class CommentExtends implements MultiItemEntity {
    public static final Companion Companion = new Companion(null);
    public static final int LOADING_STATUS_FINISH = 2;
    public static final int LOADING_STATUS_ING = 1;
    public static final int LOADING_STATUS_NONE = 0;
    public static final int STATUS_EXTENDS_BEFORE = 0;
    public static final int STATUS_EXTENDS_FINISH = 2;
    public static final int STATUS_EXTENDS_ING = 1;
    private int commentExtendsCount;
    private int currentExpandCount;
    private int extendsStatus;
    private boolean loadFinish;
    private int loadingCommentStatus;
    @Nullable
    private BasePageReq<QQueryComment> request;

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 1;
    }

    public CommentExtends() {
        initPage();
    }

    public final int getCommentExtendsCount() {
        return this.commentExtendsCount;
    }

    public final void setCommentExtendsCount(int i) {
        this.commentExtendsCount = i;
    }

    public final int getExtendsStatus() {
        return this.extendsStatus;
    }

    public final void setExtendsStatus(int i) {
        this.extendsStatus = i;
    }

    public final int getCurrentExpandCount() {
        return this.currentExpandCount;
    }

    public final void setCurrentExpandCount(int i) {
        this.currentExpandCount = i;
    }

    public final boolean getLoadFinish() {
        return this.loadFinish;
    }

    public final void setLoadFinish(boolean z) {
        this.loadFinish = z;
    }

    public final int getLoadingCommentStatus() {
        return this.loadingCommentStatus;
    }

    public final void setLoadingCommentStatus(int i) {
        this.loadingCommentStatus = i;
    }

    @Nullable
    public final BasePageReq<QQueryComment> getRequest() {
        return this.request;
    }

    public final void setRequest(@Nullable BasePageReq<QQueryComment> basePageReq) {
        this.request = basePageReq;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/comment/view/entity/CommentExtends$Companion;", "", "()V", "LOADING_STATUS_FINISH", "", "LOADING_STATUS_ING", "LOADING_STATUS_NONE", "STATUS_EXTENDS_BEFORE", "STATUS_EXTENDS_FINISH", "STATUS_EXTENDS_ING", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final String extendsStatusDesc() {
        int i = this.extendsStatus;
        if (i == 0) {
            return "展开" + this.commentExtendsCount + "条回复";
        } else if (i == 1) {
            return "展开更多回复";
        } else {
            if (i == 2) {
                return "收起";
            }
            return "展开" + this.commentExtendsCount + "条回复";
        }
    }

    public final int extendsStatusSign() {
        int i = this.extendsStatus;
        if (i == 0) {
            return C3932R.mipmap.common_triangle_12_99;
        }
        if (i == 1) {
            return C3932R.mipmap.common_triangle_12_99;
        }
        if (i != 2) {
            return C3932R.mipmap.common_triangle_12_99;
        }
        return C3932R.mipmap.common_triangle_12_99_up;
    }

    public final void addExpandCount(int i) {
        this.currentExpandCount += i;
        this.extendsStatus = hasExpand() ? 1 : 2;
    }

    public final void showChildLine() {
        addExpandCount(1);
    }

    public final void addAllCount(int i) {
        this.currentExpandCount = i;
        this.extendsStatus = hasExpand() ? 1 : 2;
    }

    public final void addReplyComment() {
        this.commentExtendsCount++;
    }

    public final boolean hasExpand() {
        if (this.currentExpandCount < this.commentExtendsCount) {
            return true;
        }
        this.loadFinish = true;
        return false;
    }

    public final void collapse() {
        this.extendsStatus = 0;
        this.currentExpandCount = 0;
    }

    private final void initPage() {
        this.request = new BasePageReq<>();
        BasePageReq<QQueryComment> basePageReq = this.request;
        if (basePageReq != null) {
            basePageReq.setPageSize(10);
        }
        BasePageReq<QQueryComment> basePageReq2 = this.request;
        if (basePageReq2 != null) {
            basePageReq2.setCurrentPage(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRequestData(@NotNull QQueryComment param) {
        Intrinsics.checkNotNullParameter(param, "param");
        BasePageReq<QQueryComment> basePageReq = this.request;
        if (basePageReq != null) {
            basePageReq.data = param;
        }
    }

    public final void setLastVideoId(int i) {
        QQueryComment qQueryComment;
        BasePageReq<QQueryComment> basePageReq = this.request;
        if (basePageReq != null && (qQueryComment = basePageReq.data) != null) {
            qQueryComment.setLastId(Integer.valueOf(i));
        }
    }

    @NotNull
    public final BasePageReq<QQueryComment> nextPage() {
        BasePageReq<QQueryComment> basePageReq = this.request;
        if (basePageReq != null) {
            basePageReq.next();
        }
        BasePageReq<QQueryComment> basePageReq2 = this.request;
        Intrinsics.checkNotNull(basePageReq2);
        return basePageReq2;
    }
}
