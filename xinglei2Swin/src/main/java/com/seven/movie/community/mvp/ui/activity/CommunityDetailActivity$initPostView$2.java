package com.seven.movie.community.mvp.ui.activity;

import android.widget.TextView;
import com.seven.movie.comment.view.VideoCommentView$OnCommentViewListener;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityDetailActivity$initPostView$2", "Lcom/seven/movie/comment/view/VideoCommentView$OnCommentViewListener;", "addCommentResult", "", "addStatus", "", "showCommentInfo", "replyCount", "showInput", "hintText", "", "addCommentType", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailActivity$initPostView$2 implements VideoCommentView$OnCommentViewListener {
    final /* synthetic */ CommunityDetailActivity this$0;

    CommunityDetailActivity$initPostView$2(CommunityDetailActivity communityDetailActivity) {
        this.this$0 = communityDetailActivity;
    }

    public void showCommentInfo(int i) {
        this.this$0.totalCommentCount = i;
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_detail_comment);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_detail_comment");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("所有评论（");
        stringBuilder.append(i);
        stringBuilder.append(65289);
        textView.setText(stringBuilder.toString());
    }

    public void showInput(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "hintText");
        CommunityDetailPresenter access$getMPresenter$p = ((CommunityDetailPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_input");
            access$getMPresenter$p.dialogInputView(str, textView.getText().toString());
        }
        this.this$0.addCommentType = i;
    }

    public void addCommentResult(int i) {
        if (i == 1) {
            i = this.this$0;
            i.totalCommentCount = i.totalCommentCount + 1;
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_detail_comment);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_detail_comment");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("所有评论（");
            stringBuilder.append(this.this$0.totalCommentCount);
            stringBuilder.append('）');
            textView.setText(stringBuilder.toString());
            i = this.this$0;
            String string = i.getString(R.string.comment_guide_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.comment_guide_tip)");
            i.setInputHint(string);
        }
    }
}
