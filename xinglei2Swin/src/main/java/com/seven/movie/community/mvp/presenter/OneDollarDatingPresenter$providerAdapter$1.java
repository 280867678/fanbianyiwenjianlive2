package com.seven.movie.community.mvp.presenter;

import com.seven.movie.community.mvp.ui.widget.AmountInvestedView.InvestListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/presenter/OneDollarDatingPresenter$providerAdapter$1", "Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "investMoney", "", "money", "", "position", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneDollarDatingPresenter$providerAdapter$1 implements InvestListener {
    final /* synthetic */ OneDollarDatingPresenter this$0;

    OneDollarDatingPresenter$providerAdapter$1(OneDollarDatingPresenter oneDollarDatingPresenter) {
        this.this$0 = oneDollarDatingPresenter;
    }

    public void investMoney(int i, int i2) {
        this.this$0.payActivityMoney(i, i2);
    }
}
