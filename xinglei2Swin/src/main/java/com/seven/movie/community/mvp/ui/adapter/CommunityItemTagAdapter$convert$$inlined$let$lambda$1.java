package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.TagDto;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityItemTagAdapter$convert$1$2", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemTagAdapter$convert$$inlined$let$lambda$1 extends HOnClickListener {
    final /* synthetic */ TagDto $model$inlined;
    final /* synthetic */ RoundTextView $view;

    CommunityItemTagAdapter$convert$$inlined$let$lambda$1(RoundTextView roundTextView, TagDto tagDto) {
        this.$view = roundTextView;
        this.$model$inlined = tagDto;
    }

    public void onMultiClick(@Nullable View view) {
        if (this.$view.getContext() != null) {
            StartActivityUtils.startBlogTag(this.$model$inlined.getTagId(), this.$model$inlined.getTagName());
        }
    }
}
