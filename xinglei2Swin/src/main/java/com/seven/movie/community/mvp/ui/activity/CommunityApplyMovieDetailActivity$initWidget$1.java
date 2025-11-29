package com.seven.movie.community.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity$initWidget$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailActivity$initWidget$1 extends HOnClickListener {
    final /* synthetic */ CommunityApplyMovieDetailActivity this$0;

    CommunityApplyMovieDetailActivity$initWidget$1(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity, int i) {
        this.this$0 = communityApplyMovieDetailActivity;
        super(i);
    }

    public void onMultiClick(@Nullable View view) {
        view = this.this$0;
        CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(view);
        int i = 0;
        int upId = access$getMPresenter$p != null ? access$getMPresenter$p.getUpId() : 0;
        CommunityApplyMovieDetailPresenter access$getMPresenter$p2 = CommunityApplyMovieDetailActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p2 != null) {
            i = access$getMPresenter$p2.getId();
        }
        CommunityApplyMovieDetailActivity.access$onApplyMovieClick(view, upId, i);
    }
}
