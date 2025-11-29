package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.content.bean.CommentQueryPagep;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class CommunityApplyMovieAdapter$convert$2 implements OnClickListener {
    final /* synthetic */ CommentQueryPagep $data;
    final /* synthetic */ CommunityApplyMovieAdapter this$0;

    CommunityApplyMovieAdapter$convert$2(CommunityApplyMovieAdapter communityApplyMovieAdapter, CommentQueryPagep commentQueryPagep) {
        this.this$0 = communityApplyMovieAdapter;
        this.$data = commentQueryPagep;
    }

    public final void onClick(View view) {
        view = this.this$0;
        CommentQueryPagep commentQueryPagep = this.$data;
        CommunityApplyMovieAdapter.access$toUpInfoPage(view, commentQueryPagep != null ? commentQueryPagep.getUserVo() : null);
    }
}
