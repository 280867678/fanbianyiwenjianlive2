package com.seven.movie.comment.view;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Lcom/seven/movie/comment/view/VideoCommentView$OnCommentViewListener;", "", "addCommentResult", "", "addStatus", "", "showCommentInfo", "replyCount", "showInput", "hintText", "", "addCommentType", "module_comment_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface VideoCommentView$OnCommentViewListener {
    void addCommentResult(int i);

    void showCommentInfo(int i);

    void showInput(@NotNull String str, int i);
}
