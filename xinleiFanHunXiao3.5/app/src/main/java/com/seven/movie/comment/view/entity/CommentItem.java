package com.seven.movie.comment.view.entity;

import com.chad.library.adapter.base.entity.AbstractExpandableItem;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/comment/view/entity/CommentItem;", "Lcom/chad/library/adapter/base/entity/AbstractExpandableItem;", "Lcom/seven/movie/comment/view/entity/CommentChildItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "comment", "Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "getComment", "()Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "setComment", "(Lcom/seven/movie/commonservice/comment/bean/PQueryComment;)V", "getItemType", "", "getLevel", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class CommentItem extends AbstractExpandableItem<CommentChildItem> implements MultiItemEntity {
    @Nullable
    private PQueryComment comment;

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 0;
    }

    @Override // com.chad.library.adapter.base.entity.IExpandable
    public int getLevel() {
        return 0;
    }

    public CommentItem() {
        this.mSubItems = new ArrayList();
    }

    @Nullable
    public final PQueryComment getComment() {
        return this.comment;
    }

    public final void setComment(@Nullable PQueryComment pQueryComment) {
        this.comment = pQueryComment;
    }
}
