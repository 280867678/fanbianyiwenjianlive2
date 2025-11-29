package com.seven.movie.community.mvp.ui.widget;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/seven/movie/community/mvp/ui/widget/CommunityMovieItemView$bindData$1$3"}, k = 3, mv = {1, 4, 0})
final class CommunityMovieItemView$bindData$$inlined$let$lambda$1 implements OnClickListener {
    final /* synthetic */ PageResponse $model$inlined;
    final /* synthetic */ CommunityMovieItemView this$0;

    CommunityMovieItemView$bindData$$inlined$let$lambda$1(CommunityMovieItemView communityMovieItemView, PageResponse pageResponse) {
        this.this$0 = communityMovieItemView;
        this.$model$inlined = pageResponse;
    }

    public final void onClick(View view) {
        if (CommunityMovieItemView.access$getOperationListener$p(this.this$0) != null || CommunityMovieItemView.access$getMovieCanClick$p(this.this$0) == null) {
            view = CommunityMovieItemView.access$getOperationListener$p(this.this$0);
            if (view != null) {
                int postsMsgType = this.$model$inlined.getPostsMsgType();
                if (postsMsgType == 3) {
                    view = this.$model$inlined.getVodId();
                    StartActivityUtils.playerActivity(view != null ? view.intValue() : null, false, 0, 10);
                } else if (postsMsgType != 4) {
                    view.onPlay();
                } else {
                    view = this.$model$inlined.getVodId();
                    StartActivityUtils.openLVideoPlayerActivity(view != null ? view.intValue() : null, 0);
                }
            }
        } else if (CommunityMovieItemView.access$isEdit$p(this.this$0) != null) {
            if (this.$model$inlined.isApplyMovie() != null) {
                StartActivityUtils.startCommunityApplyMovieDetail(this.$model$inlined.getId(), -1);
            } else {
                StartActivityUtils.startCommunityDetail(this.$model$inlined.getId(), null);
            }
        } else if (this.$model$inlined.isApplyMovie() != null) {
            StartActivityUtils.startCommunityApplyMovieDetail(this.$model$inlined.getId(), -1);
        } else {
            StartActivityUtils.startCommunityDetail(this.$model$inlined.getId(), this.$model$inlined);
        }
    }
}
