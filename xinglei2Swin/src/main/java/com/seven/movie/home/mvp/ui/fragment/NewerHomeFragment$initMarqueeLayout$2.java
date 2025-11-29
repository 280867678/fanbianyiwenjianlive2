package com.seven.movie.home.mvp.ui.fragment;

import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "kotlin.jvm.PlatformType", "position", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class NewerHomeFragment$initMarqueeLayout$2<T> implements MarqueeItemClick<SessionNotice> {
    final /* synthetic */ NewerHomeFragment this$0;

    NewerHomeFragment$initMarqueeLayout$2(NewerHomeFragment newerHomeFragment) {
        this.this$0 = newerHomeFragment;
    }

    public final void onItemClick(SessionNotice sessionNotice, int i) {
        sessionNotice = ((NewerHomePresenter) this.this$0.mPresenter);
        if (sessionNotice != null) {
            sessionNotice.onMarqueeItemClick(i);
        }
    }
}
