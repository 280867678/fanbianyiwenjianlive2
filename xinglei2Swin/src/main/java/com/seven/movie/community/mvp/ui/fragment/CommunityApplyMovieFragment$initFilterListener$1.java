package com.seven.movie.community.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class CommunityApplyMovieFragment$initFilterListener$1 implements OnClickListener {
    final /* synthetic */ CommunityApplyMovieFragment this$0;

    CommunityApplyMovieFragment$initFilterListener$1(CommunityApplyMovieFragment communityApplyMovieFragment) {
        this.this$0 = communityApplyMovieFragment;
    }

    public final void onClick(View view) {
        CommunityApplyMoviePresenter access$getMPresenter$p = CommunityApplyMovieFragment.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            Intrinsics.checkNotNull(view);
            access$getMPresenter$p.showFilterView(view);
        }
        ((ImageView) this.this$0._$_findCachedViewById(R.id.iv_filter)).setImageResource(R.mipmap.commu_req_fliter_up);
    }
}
