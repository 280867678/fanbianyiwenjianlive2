package com.seven.movie.lvideo.mvp.ui.widget;

import android.widget.TextView;
import com.seven.movie.comment.view.VideoCommentView$OnCommentViewListener;
import com.seven.movie.lvideo.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/lvideo/mvp/ui/widget/LVCommentView$initView$4", "Lcom/seven/movie/comment/view/VideoCommentView$OnCommentViewListener;", "addCommentResult", "", "addStatus", "", "showCommentInfo", "replyCount", "showInput", "hintText", "", "addType", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LVCommentView$initView$4 implements VideoCommentView$OnCommentViewListener {
    final /* synthetic */ LVCommentView this$0;

    LVCommentView$initView$4(LVCommentView lVCommentView) {
        this.this$0 = lVCommentView;
    }

    public void showCommentInfo(int i) {
        this.this$0.setCommentReplyCount(i);
        this.this$0.showReplyCommentCount();
    }

    public void showInput(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "hintText");
        this.this$0.dialogInputView(str);
        this.this$0.setAddCommentType(i);
    }

    public void addCommentResult(int i) {
        if (i == 1) {
            i = this.this$0;
            i.setCommentReplyCount(i.getCommentReplyCount() + 1);
            this.this$0.showReplyCommentCount();
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_comment_reply_input);
            String str = "tv_comment_reply_input";
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("");
            textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setHint(this.this$0.getContext().getString(R.string.comment_guide_tip));
        }
    }
}
