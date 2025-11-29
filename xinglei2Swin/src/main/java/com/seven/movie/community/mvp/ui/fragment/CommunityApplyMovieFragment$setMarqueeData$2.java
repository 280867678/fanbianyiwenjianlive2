package com.seven.movie.community.mvp.ui.fragment;

import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "kotlin.jvm.PlatformType", "position", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class CommunityApplyMovieFragment$setMarqueeData$2<T> implements MarqueeItemClick<String> {
    final /* synthetic */ CommunityApplyMovieFragment this$0;

    CommunityApplyMovieFragment$setMarqueeData$2(CommunityApplyMovieFragment communityApplyMovieFragment) {
        this.this$0 = communityApplyMovieFragment;
    }

    public final void onItemClick(String str, int i) {
        str = ((CommunityApplyMoviePresenter) this.this$0.mPresenter);
        if (str != null) {
            str.showNoticePop(i);
        }
    }
}
