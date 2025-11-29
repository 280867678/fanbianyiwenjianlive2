package com.seven.movie.community.mvp.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HBOnItemClickListener;
import com.seven.movie.commonservice.content.bean.VideoListp;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter$initLongRecyclerView$1", "Lcom/seven/movie/commonres/recyclerview/HBOnItemClickListener;", "onMultiItemClick", "", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieAdapter$initLongRecyclerView$1 extends HBOnItemClickListener {
    final /* synthetic */ ObjectRef $lAdapter;

    CommunityApplyMovieAdapter$initLongRecyclerView$1(ObjectRef objectRef) {
        this.$lAdapter = objectRef;
    }

    public void onMultiItemClick(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter, @Nullable View view, int i) {
        CommunityApplylMovieAdapter communityApplylMovieAdapter = (CommunityApplylMovieAdapter) this.$lAdapter.element;
        if (communityApplylMovieAdapter != null) {
            baseQuickAdapter = communityApplylMovieAdapter.getData();
            if (baseQuickAdapter != null) {
                VideoListp videoListp = (VideoListp) baseQuickAdapter.get(i);
                if (videoListp != null) {
                    baseQuickAdapter = videoListp.getVodId();
                    StartActivityUtils.playerActivity(baseQuickAdapter, false, 0, 0);
                }
            }
        }
        baseQuickAdapter = null;
        StartActivityUtils.playerActivity(baseQuickAdapter, false, 0, 0);
    }
}
