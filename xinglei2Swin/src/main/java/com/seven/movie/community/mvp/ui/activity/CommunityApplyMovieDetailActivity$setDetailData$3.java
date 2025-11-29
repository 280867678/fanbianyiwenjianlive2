package com.seven.movie.community.mvp.ui.activity;

import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemApplyClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity$setDetailData$3", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemApplyClickListener;", "onAppendMoneyClick", "", "onDetailClick", "onLikeClick", "onShowTotalBounty", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailActivity$setDetailData$3 implements CommunityItemApplyClickListener {
    final /* synthetic */ ApplyMoviePage $data;
    final /* synthetic */ CommunityApplyMovieDetailActivity this$0;

    public void onDetailClick() {
    }

    CommunityApplyMovieDetailActivity$setDetailData$3(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity, ApplyMoviePage applyMoviePage) {
        this.this$0 = communityApplyMovieDetailActivity;
        this.$data = applyMoviePage;
    }

    public void onLikeClick() {
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.doLike();
        }
    }

    public void onShowTotalBounty() {
        this.this$0.onClickTotalBounty();
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null && access$getMPresenter$p.isFirst()) {
            access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p != null) {
                access$getMPresenter$p.setFirst(false);
            }
            access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p != null) {
                access$getMPresenter$p.queryAskVideoItemList();
            }
        }
    }

    public void onAppendMoneyClick() {
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.showRewardView(this.$data.getId());
        }
    }
}
