package com.seven.movie.community.mvp.ui.adapter;

import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter$showRewardView$1", "Lcom/seven/movie/commonservice/community/listener/RewardListener;", "rewardFailed", "", "msg", "", "rewardSuccess", "money", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieItemAdapter$showRewardView$1 implements RewardListener {
    final /* synthetic */ CommunityApplyMovieItemView $communityItemView;
    final /* synthetic */ ApplyMoviePage $model;
    final /* synthetic */ int $position;
    final /* synthetic */ CommunityApplyMovieItemAdapter this$0;

    public void rewardFailed(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
    }

    CommunityApplyMovieItemAdapter$showRewardView$1(CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter, CommunityApplyMovieItemView communityApplyMovieItemView, ApplyMoviePage applyMoviePage, int i) {
        this.this$0 = communityApplyMovieItemAdapter;
        this.$communityItemView = communityApplyMovieItemView;
        this.$model = applyMoviePage;
        this.$position = i;
    }

    public void rewardSuccess(int i) {
        this.$communityItemView.addMoney(i);
        i = this.$model.isLike();
        if (i != 0) {
            if (i.intValue() == 1) {
                return;
            }
        }
        this.this$0.doLike(this.$model.convertPageResponse(), this.$model, this.$communityItemView, this.$position);
    }
}
