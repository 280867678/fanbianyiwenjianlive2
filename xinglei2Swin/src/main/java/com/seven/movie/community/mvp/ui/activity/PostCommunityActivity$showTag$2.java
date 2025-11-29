package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.widget.flowlayout.FlowLayout;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout.OnTagClickListener;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/ui/activity/PostCommunityActivity$showTag$2", "Lcom/seven/movie/commonres/widget/flowlayout/TagFlowLayout$OnTagClickListener;", "onTagClick", "", "view", "Landroid/view/View;", "position", "", "parent", "Lcom/seven/movie/commonres/widget/flowlayout/FlowLayout;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostCommunityActivity$showTag$2 implements OnTagClickListener {
    final /* synthetic */ PostCommunityActivity this$0;

    PostCommunityActivity$showTag$2(PostCommunityActivity postCommunityActivity) {
        this.this$0 = postCommunityActivity;
    }

    public boolean onTagClick(@Nullable View view, int i, @Nullable FlowLayout flowLayout) {
        TagFlowLayout tagFlowLayout = (TagFlowLayout) this.this$0._$_findCachedViewById(R.id.tfl_post_community_tag);
        Intrinsics.checkNotNullExpressionValue(tagFlowLayout, "tfl_post_community_tag");
        view = tagFlowLayout.getSelectedList().size();
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.et_post_community_tag_total);
        Intrinsics.checkNotNullExpressionValue(textView, "et_post_community_tag_total");
        flowLayout = new StringBuilder();
        flowLayout.append(view);
        flowLayout.append("/3");
        textView.setText(flowLayout.toString());
        return true;
    }
}
