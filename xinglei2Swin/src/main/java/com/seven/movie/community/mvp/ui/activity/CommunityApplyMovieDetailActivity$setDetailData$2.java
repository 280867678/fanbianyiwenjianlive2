package com.seven.movie.community.mvp.ui.activity;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity$setDetailData$2", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemClickListener;", "onAllMovie", "", "onCommentClick", "onDetailClick", "onFellowClick", "onLikeClick", "onMessageClick", "onMoneyClick", "onPlayerDetail", "onShareClick", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailActivity$setDetailData$2 implements CommunityItemClickListener {
    final /* synthetic */ ApplyMoviePage $data;
    final /* synthetic */ CommunityApplyMovieDetailActivity this$0;

    public void onAllMovie() {
    }

    public void onCommentClick() {
    }

    public void onDetailClick() {
    }

    public void onLikeClick() {
    }

    public void onMoneyClick() {
    }

    public void onPlayerDetail() {
    }

    public void onShareClick() {
    }

    CommunityApplyMovieDetailActivity$setDetailData$2(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity, ApplyMoviePage applyMoviePage) {
        this.this$0 = communityApplyMovieDetailActivity;
        this.$data = applyMoviePage;
    }

    public void onFellowClick() {
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            boolean checkFellow;
            ApplyMoviePage applyMoviePage;
            CommunityApplyMovieItemView communityApplyMovieItemView;
            ApplyMoviePage applyMoviePage2 = this.$data;
            if (applyMoviePage2 != null) {
                UserInfo userVo = applyMoviePage2.getUserVo();
                if (userVo != null) {
                    checkFellow = userVo.checkFellow();
                    applyMoviePage = this.$data;
                    communityApplyMovieItemView = (CommunityApplyMovieItemView) this.this$0._$_findCachedViewById(R.id.civ_community_item);
                    Intrinsics.checkNotNullExpressionValue(communityApplyMovieItemView, "civ_community_item");
                    access$getMPresenter$p.doFellow(checkFellow, applyMoviePage, communityApplyMovieItemView);
                }
            }
            checkFellow = false;
            applyMoviePage = this.$data;
            communityApplyMovieItemView = (CommunityApplyMovieItemView) this.this$0._$_findCachedViewById(R.id.civ_community_item);
            Intrinsics.checkNotNullExpressionValue(communityApplyMovieItemView, "civ_community_item");
            access$getMPresenter$p.doFellow(checkFellow, applyMoviePage, communityApplyMovieItemView);
        }
    }

    public void onMessageClick() {
        ApplyMoviePage applyMoviePage = this.$data;
        if (applyMoviePage != null) {
            UserInfo userVo = applyMoviePage.getUserVo();
            if (userVo != null) {
                Number upUid = userVo.getUpUid();
                if (upUid != null) {
                    StartActivityUtils.startChatSession(upUid.intValue());
                }
            }
        }
    }
}
