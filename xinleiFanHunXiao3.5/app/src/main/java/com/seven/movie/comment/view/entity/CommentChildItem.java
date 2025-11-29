package com.seven.movie.comment.view.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/comment/view/entity/CommentChildItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "comment", "Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "getComment", "()Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "setComment", "(Lcom/seven/movie/commonservice/comment/bean/PQueryComment;)V", "getItemType", "", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class CommentChildItem implements MultiItemEntity {
    @Nullable
    private PQueryComment comment;

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 2;
    }

    @Nullable
    public final PQueryComment getComment() {
        return this.comment;
    }

    public final void setComment(@Nullable PQueryComment pQueryComment) {
        this.comment = pQueryComment;
    }
}
