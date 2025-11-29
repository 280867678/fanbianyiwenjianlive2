package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.helper.HEditNewHelper$IOnItemClick;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieEditItemPresenter$initEditHelper$2", "Lcom/seven/movie/common/helper/HEditNewHelper$IOnItemClick;", "onItemClick", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditItemPresenter$initEditHelper$2 implements HEditNewHelper$IOnItemClick {
    final /* synthetic */ CommunityApplyMovieEditItemPresenter this$0;

    CommunityApplyMovieEditItemPresenter$initEditHelper$2(CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter) {
        this.this$0 = communityApplyMovieEditItemPresenter;
    }

    public void onItemClick() {
        CommunityApplyMovieEditItemPresenter.access$getMRootView$p(this.this$0).showItemSelectState();
    }
}
