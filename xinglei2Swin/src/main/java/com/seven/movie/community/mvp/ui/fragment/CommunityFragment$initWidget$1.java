package com.seven.movie.community.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class CommunityFragment$initWidget$1 implements OnClickListener {
    final /* synthetic */ CommunityFragment this$0;

    CommunityFragment$initWidget$1(CommunityFragment communityFragment) {
        this.this$0 = communityFragment;
    }

    public final void onClick(View view) {
        if (CommunityFragment.access$getPosition$p(this.this$0) == 4) {
            StartActivityUtils.communitySendPost(this.this$0.getActivity(), null, "成为【SVIP】即可发布求片帖子", 1);
        } else {
            StartActivityUtils.communitySendPost(this.this$0.getActivity());
        }
    }
}
