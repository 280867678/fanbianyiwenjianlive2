package com.seven.movie.community.mvp.ui.adapter;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemApplyClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter$convert$1", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemApplyClickListener;", "onAppendMoneyClick", "", "onDetailClick", "onLikeClick", "onShowTotalBounty", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieItemAdapter$convert$1 implements CommunityItemApplyClickListener {
    final /* synthetic */ CommunityApplyMovieItemView $communityItemView;
    final /* synthetic */ HLWBaseViewHolder $holder;
    final /* synthetic */ ApplyMoviePage $model;
    final /* synthetic */ CommunityApplyMovieItemAdapter this$0;

    CommunityApplyMovieItemAdapter$convert$1(CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter, ApplyMoviePage applyMoviePage, CommunityApplyMovieItemView communityApplyMovieItemView, HLWBaseViewHolder hLWBaseViewHolder) {
        this.this$0 = communityApplyMovieItemAdapter;
        this.$model = applyMoviePage;
        this.$communityItemView = communityApplyMovieItemView;
        this.$holder = hLWBaseViewHolder;
    }

    public void onLikeClick() {
        this.this$0.doLike(this.$model.convertPageResponse(), this.$model, this.$communityItemView, this.$holder.getLayoutPosition());
    }

    public void onShowTotalBounty() {
        this.this$0.currentPosition = this.$holder.getLayoutPosition();
        StartActivityUtils.startCommunityApplyMovieDetail(this.$model.getId(), this.$holder.getLayoutPosition());
    }

    public void onAppendMoneyClick() {
        CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter = this.this$0;
        ApplyMoviePage applyMoviePage = this.$model;
        communityApplyMovieItemAdapter.showRewardView(applyMoviePage, applyMoviePage.getId(), this.$communityItemView, this.$holder.getLayoutPosition());
    }

    public void onDetailClick() {
        this.this$0.currentPosition = this.$holder.getLayoutPosition();
        StartActivityUtils.startCommunityApplyMovieDetail(this.$model.getId(), this.$holder.getLayoutPosition());
    }
}
