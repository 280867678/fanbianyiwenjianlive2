package com.seven.movie.home.mvp.ui.fragment;

import android.view.View;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider.-CC;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "model", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "kotlin.jvm.PlatformType", "itemView", "Landroid/view/View;", "<anonymous parameter 2>", "", "setUpItem"}, k = 3, mv = {1, 4, 0})
final class NewerHomeFragment$initMarqueeLayout$1<T> implements MarqueeProvider<SessionNotice> {
    final /* synthetic */ NewerHomeFragment this$0;

    NewerHomeFragment$initMarqueeLayout$1(NewerHomeFragment newerHomeFragment) {
        this.this$0 = newerHomeFragment;
    }

    public /* synthetic */ View providerItemView() {
        return -CC.$default$providerItemView(this);
    }

    public final void setUpItem(SessionNotice sessionNotice, View view, int i) {
        i = ((NewerHomePresenter) this.this$0.mPresenter);
        if (i != 0) {
            i.setMarqueeText(sessionNotice, view);
        }
    }
}
