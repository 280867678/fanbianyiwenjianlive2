package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter$showRewardView$1", "Lcom/seven/movie/commonservice/community/listener/RewardListener;", "rewardFailed", "", "msg", "", "rewardSuccess", "money", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailPresenter$showRewardView$1 implements RewardListener {
    final /* synthetic */ CommunityApplyMovieDetailPresenter this$0;

    public void rewardFailed(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
    }

    CommunityApplyMovieDetailPresenter$showRewardView$1(CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter) {
        this.this$0 = communityApplyMovieDetailPresenter;
    }

    public void rewardSuccess(int i) {
        ApplyMoviePage mApplyMoviePage = this.this$0.getMApplyMoviePage();
        if (mApplyMoviePage != null) {
            mApplyMoviePage.addMoney(i);
        }
        ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).addMoney(i);
        AskVideoItemp askVideoItemp = new AskVideoItemp();
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        askVideoItemp.setNickName(sessionUser != null ? sessionUser.getNickName() : null);
        askVideoItemp.setBounty(i);
        askVideoItemp.setAskType(1);
        askVideoItemp.setUpId(sessionUser != null ? sessionUser.getUserId() : 0);
        ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).addHeadData(askVideoItemp);
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = this.this$0;
        communityApplyMovieDetailPresenter.refreshPageData(communityApplyMovieDetailPresenter.getMApplyMoviePage());
        mApplyMoviePage = this.this$0.getMApplyMoviePage();
        if (mApplyMoviePage != null) {
            Integer isLike = mApplyMoviePage.isLike();
            if (isLike != null) {
                if (isLike.intValue() == 1) {
                    return;
                }
            }
            this.this$0.doLike();
        }
    }
}
