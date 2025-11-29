package com.seven.movie.home.mvp.presenter;

import com.seven.movie.home.mvp.contract.HomeLiveContract$View;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class HomeLivePresenter$initRankList$1$3 implements Runnable {
    final /* synthetic */ HomeLivePresenter$initRankList$1 this$0;

    HomeLivePresenter$initRankList$1$3(HomeLivePresenter$initRankList$1 homeLivePresenter$initRankList$1) {
        this.this$0 = homeLivePresenter$initRankList$1;
    }

    public final void run() {
        HomeLiveContract$View access$getMRootView$p = HomeLivePresenter.access$getMRootView$p(this.this$0.this$0);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.setLiveList(this.this$0.this$0.getDataHelper().getTypeItemLinkedList());
        }
    }
}
