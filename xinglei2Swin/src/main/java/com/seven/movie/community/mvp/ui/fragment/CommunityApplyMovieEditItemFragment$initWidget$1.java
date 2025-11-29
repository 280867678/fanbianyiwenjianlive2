package com.seven.movie.community.mvp.ui.fragment;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieEditItemFragment$initWidget$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditItemFragment$initWidget$1 extends HOnClickListener {
    final /* synthetic */ CommunityApplyMovieEditItemFragment this$0;

    CommunityApplyMovieEditItemFragment$initWidget$1(CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment, int i) {
        this.this$0 = communityApplyMovieEditItemFragment;
        super(i);
    }

    public void onMultiClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view = ((CommunityApplyMovieEditItemPresenter) this.this$0.mPresenter);
        if (view != null) {
            view.uploadConfig();
        }
    }
}
