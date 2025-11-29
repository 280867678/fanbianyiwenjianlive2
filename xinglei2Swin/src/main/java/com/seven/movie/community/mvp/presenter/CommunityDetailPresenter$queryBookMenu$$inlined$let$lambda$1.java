package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityDetailPresenter$queryBookMenu$1$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "onSuccessHandler", "", "postsMenuRep", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailPresenter$queryBookMenu$$inlined$let$lambda$1 extends ResultHandleSubscriber<PostsMenuRep> {
    final /* synthetic */ CommunityDetailPresenter this$0;

    CommunityDetailPresenter$queryBookMenu$$inlined$let$lambda$1(CommunityDetailPresenter communityDetailPresenter) {
        this.this$0 = communityDetailPresenter;
    }

    public void onSuccessHandler(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        CommunityDetailContract$View access$getMRootView$p = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.setBookMenu(postsMenuRep);
        }
    }
}
