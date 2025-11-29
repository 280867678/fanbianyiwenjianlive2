package com.seven.movie.community.mvp.ui.activity;

import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.ui.adapter.content.MovieAdapterProvider$VideoInitCallBack;
import com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity$setDetailData$1", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "onVideoInitSuccess", "", "movieView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailActivity$setDetailData$1 implements MovieAdapterProvider$VideoInitCallBack {
    final /* synthetic */ CommunityApplyMovieDetailActivity this$0;

    CommunityApplyMovieDetailActivity$setDetailData$1(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        this.this$0 = communityApplyMovieDetailActivity;
    }

    public void onVideoInitSuccess(@NotNull CommunityMovieItemView communityMovieItemView) {
        Intrinsics.checkNotNullParameter(communityMovieItemView, "movieView");
        communityMovieItemView.getVideoView().setNormal(true);
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.initPlayer(communityMovieItemView);
        }
        communityMovieItemView = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (communityMovieItemView != null) {
            communityMovieItemView.setOperaListener(this.this$0);
        }
    }
}
