package com.seven.movie.common.view;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class HEditListView$1 extends HOnClickListener {
    final /* synthetic */ HEditListView this$0;

    HEditListView$1(HEditListView hEditListView) {
        this.this$0 = hEditListView;
    }

    public void onMultiClick(View view) {
        if (HEditListView.access$000(this.this$0).isSelectAll() != null) {
            HEditListView.access$102(this.this$0, false);
            HEditListView.access$200(this.this$0);
            return;
        }
        HEditListView.access$102(this.this$0, true);
        HEditListView.access$300(this.this$0);
    }
}
