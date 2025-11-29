package com.seven.movie.comment.view.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.comment.view.entity.CommentChildItem;
import com.seven.movie.comment.view.entity.CommentExtends;
import com.seven.movie.comment.view.entity.CommentItem;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0002J\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\nR\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/comment/view/presenter/CommentExtendsCtl;", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "position", "", "clickView", "Landroid/view/View;", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;ILandroid/view/View;)V", "extendsReply", "", "getParentPosition", "loadChildComment", "commentItem", "Lcom/seven/movie/comment/view/entity/CommentItem;", "commentExtends", "Lcom/seven/movie/comment/view/entity/CommentExtends;", "replyChildComment", "replyMainComment", "module_comment_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommentExtendsCtl {
    private BaseQuickAdapter<Object, ?> adapter;
    private View clickView;
    private int position;

    private final void getParentPosition() {
    }

    public final void replyChildComment() {
    }

    public final void replyMainComment() {
    }

    public CommentExtendsCtl(@NotNull BaseQuickAdapter<Object, ?> baseQuickAdapter, int i, @NotNull View view) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "clickView");
        this.adapter = baseQuickAdapter;
        this.position = i;
        this.clickView = view;
    }

    public final void extendsReply() {
        Object obj = this.adapter.getData().get(this.position);
        if (obj != null) {
            CommentExtends commentExtends = (CommentExtends) obj;
            int currentExpandCount = (this.position - commentExtends.getCurrentExpandCount()) - 1;
            Object obj2 = this.adapter.getData().get(currentExpandCount);
            if (obj2 != null) {
                CommentItem commentItem = (CommentItem) obj2;
                if (!commentExtends.hasExpand()) {
                    this.adapter.collapse(currentExpandCount, true);
                    commentExtends.collapse();
                    this.adapter.notifyItemRangeChanged(currentExpandCount + 1, 1);
                    return;
                } else if (commentExtends.getLoadFinish()) {
                    this.adapter.expand(currentExpandCount, true);
                    int size = commentItem.getSubItems().size();
                    commentExtends.addAllCount(size);
                    this.adapter.notifyItemRangeChanged((currentExpandCount + size) + 1, 1);
                    return;
                } else {
                    loadChildComment(commentItem, commentExtends);
                    return;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentExtends");
    }

    public final void loadChildComment(@NotNull CommentItem commentItem, @NotNull CommentExtends commentExtends) {
        Intrinsics.checkNotNullParameter(commentItem, "commentItem");
        Intrinsics.checkNotNullParameter(commentExtends, "commentExtends");
        CommentChildItem commentChildItem = new CommentChildItem();
        commentItem.addSubItem(commentChildItem);
        List subItems = commentItem.getSubItems();
        if (subItems != null) {
            Collection asMutableList = TypeIntrinsics.asMutableList(subItems);
            int size = asMutableList.size();
            if (commentItem.isExpanded()) {
                this.adapter.getData().add(size, commentChildItem);
            } else {
                commentItem.setExpanded(true);
                this.adapter.getData().addAll(this.position, asMutableList);
            }
            commentExtends.addAllCount(size);
            this.adapter.notifyItemRangeChanged(size, 1);
            this.adapter.notifyItemRangeChanged(this.position, 1);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.comment.view.entity.CommentChildItem>");
    }
}
