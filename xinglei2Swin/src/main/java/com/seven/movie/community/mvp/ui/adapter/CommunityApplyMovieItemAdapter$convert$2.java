package com.seven.movie.community.mvp.ui.adapter;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter$convert$2", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "onAllMovie", "", "onCommentClick", "onDetailClick", "onFellowClick", "onLikeClick", "onMessageClick", "onMoneyClick", "onPlayerDetail", "onShareClick", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieItemAdapter$convert$2 implements CommunityItemClickListener {
    final /* synthetic */ CommunityApplyMovieItemView $communityItemView;
    final /* synthetic */ HLWBaseViewHolder $holder;
    final /* synthetic */ ApplyMoviePage $model;
    final /* synthetic */ CommunityApplyMovieItemAdapter this$0;

    public void onCommentClick() {
    }

    public void onLikeClick() {
    }

    public void onMoneyClick() {
    }

    public void onPlayerDetail() {
    }

    public void onShareClick() {
    }

    CommunityApplyMovieItemAdapter$convert$2(CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter, HLWBaseViewHolder hLWBaseViewHolder, ApplyMoviePage applyMoviePage, CommunityApplyMovieItemView communityApplyMovieItemView) {
        this.this$0 = communityApplyMovieItemAdapter;
        this.$holder = hLWBaseViewHolder;
        this.$model = applyMoviePage;
        this.$communityItemView = communityApplyMovieItemView;
    }

    public void onDetailClick() {
        this.this$0.currentPosition = this.$holder.getLayoutPosition();
        StartActivityUtils.startCommunityApplyMovieDetail(this.$model.getId(), this.$holder.getLayoutPosition());
    }

    public void onFellowClick() {
        CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter = this.this$0;
        UserInfo userVo = this.$model.getUserVo();
        communityApplyMovieItemAdapter.doFellow(userVo != null ? userVo.checkFellow() : false, this.$model.convertPageResponse(), this.$communityItemView);
    }

    public void onMessageClick() {
        UserInfo userVo = this.$model.getUserVo();
        if (userVo != null) {
            Number upUid = userVo.getUpUid();
            if (upUid != null) {
                StartActivityUtils.startChatSession(upUid.intValue());
            }
        }
    }

    public void onAllMovie() {
        this.this$0.currentPosition = this.$holder.getLayoutPosition();
        StartActivityUtils.startCommunityApplyMovieDetail(this.$model.getId(), this.$holder.getLayoutPosition());
    }
}
