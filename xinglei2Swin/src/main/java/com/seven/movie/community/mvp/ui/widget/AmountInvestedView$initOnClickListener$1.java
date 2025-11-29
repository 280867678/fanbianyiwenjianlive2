package com.seven.movie.community.mvp.ui.widget;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/ui/widget/AmountInvestedView$initOnClickListener$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AmountInvestedView$initOnClickListener$1 extends HOnClickListener {
    final /* synthetic */ AmountInvestedView this$0;

    AmountInvestedView$initOnClickListener$1(AmountInvestedView amountInvestedView) {
        this.this$0 = amountInvestedView;
    }

    public void onMultiClick(@Nullable View view) {
        view = AmountInvestedView.access$getValueMoney(this.this$0) - 1;
        if (view >= null) {
            this.this$0.setFocusable();
            this.this$0.setmMoney(view);
        }
    }
}
