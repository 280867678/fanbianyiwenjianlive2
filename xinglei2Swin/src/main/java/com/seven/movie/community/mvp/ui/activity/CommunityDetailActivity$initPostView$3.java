package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityDetailActivity$initPostView$3", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailActivity$initPostView$3 extends HOnClickListener {
    final /* synthetic */ CommunityDetailActivity this$0;

    CommunityDetailActivity$initPostView$3(CommunityDetailActivity communityDetailActivity) {
        this.this$0 = communityDetailActivity;
    }

    public void onMultiClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.this$0.addCommentType = 1;
        view = ((CommunityDetailPresenter) this.this$0.mPresenter);
        if (view != null) {
            String string = this.this$0.getString(R.string.comment_guide_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.comment_guide_tip)");
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_input");
            view.dialogInputView(string, textView.getText().toString());
        }
    }
}
