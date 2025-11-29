package com.seven.movie.community.mvp.ui.widget;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/ui/widget/CommunityMovieItemView$bindData$1$4", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityMovieItemView$bindData$$inlined$let$lambda$2 extends HOnClickListener {
    final /* synthetic */ PageResponse $model$inlined;
    final /* synthetic */ CommunityMovieItemView this$0;

    CommunityMovieItemView$bindData$$inlined$let$lambda$2(CommunityMovieItemView communityMovieItemView, PageResponse pageResponse) {
        this.this$0 = communityMovieItemView;
        this.$model$inlined = pageResponse;
    }

    public void onMultiClick(@Nullable View view) {
        if (this.this$0.operationListener == null && this.this$0.movieCanClick != null) {
            if (this.this$0.isEdit != null) {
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
}
