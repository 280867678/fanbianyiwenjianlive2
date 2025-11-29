package com.seven.movie.community.mvp.ui.adapter;

import com.seven.movie.community.mvp.ui.widget.AmountInvestedView.InvestListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter$convert$2", "Lcom/seven/movie/community/mvp/ui/widget/AmountInvestedView$InvestListener;", "investMoney", "", "money", "", "i", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneDollarDatingAdapter$convert$2 implements InvestListener {
    final /* synthetic */ IntRef $position;
    final /* synthetic */ OneDollarDatingAdapter this$0;

    OneDollarDatingAdapter$convert$2(OneDollarDatingAdapter oneDollarDatingAdapter, IntRef intRef) {
        this.this$0 = oneDollarDatingAdapter;
        this.$position = intRef;
    }

    public void investMoney(int i, int i2) {
        i2 = this.this$0.getInvestListener();
        if (i2 != 0) {
            i2.investMoney(i, this.$position.element);
        }
    }
}
