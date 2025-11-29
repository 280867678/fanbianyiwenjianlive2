package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class CommunityApplyMovieEditItemPresenter$initEditHelper$1$deleteAll$1 implements OnConfirm {
    final /* synthetic */ List $ids;
    final /* synthetic */ CommunityApplyMovieEditItemPresenter$initEditHelper$1 this$0;

    CommunityApplyMovieEditItemPresenter$initEditHelper$1$deleteAll$1(CommunityApplyMovieEditItemPresenter$initEditHelper$1 communityApplyMovieEditItemPresenter$initEditHelper$1, List list) {
        this.this$0 = communityApplyMovieEditItemPresenter$initEditHelper$1;
        this.$ids = list;
    }

    public final void onConfirm() {
        CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter;
        List list;
        if (CommunityApplyMovieEditItemPresenter.access$getType$p(this.this$0.this$0) == 0) {
            communityApplyMovieEditItemPresenter = this.this$0.this$0;
            list = this.$ids;
            if (list != null) {
                CommunityApplyMovieEditItemPresenter.access$deleteVideo(communityApplyMovieEditItemPresenter, (ArrayList) list);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.Int> /* = java.util.ArrayList<kotlin.Int> */");
        }
        communityApplyMovieEditItemPresenter = this.this$0.this$0;
        list = this.$ids;
        if (list != null) {
            CommunityApplyMovieEditItemPresenter.access$deleteMyVideo(communityApplyMovieEditItemPresenter, (ArrayList) list);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commonservice.community.bean.OperationRep> /* = java.util.ArrayList<com.seven.movie.commonservice.community.bean.OperationRep> */");
    }
}
