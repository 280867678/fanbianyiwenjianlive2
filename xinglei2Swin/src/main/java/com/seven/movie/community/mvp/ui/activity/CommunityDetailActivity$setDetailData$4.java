package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityDetailActivity$setDetailData$4", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailActivity$setDetailData$4 extends HOnClickListener {
    final /* synthetic */ CommunityDetailActivity this$0;

    CommunityDetailActivity$setDetailData$4(CommunityDetailActivity communityDetailActivity) {
        this.this$0 = communityDetailActivity;
    }

    public void onMultiClick(@Nullable View view) {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_input");
        this.this$0.clickSendComment(textView.getText().toString());
    }
}
