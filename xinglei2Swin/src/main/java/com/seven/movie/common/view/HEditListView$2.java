package com.seven.movie.common.view;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class HEditListView$2 extends HOnClickListener {
    final /* synthetic */ HEditListView this$0;

    HEditListView$2(HEditListView hEditListView) {
        this.this$0 = hEditListView;
    }

    public void onMultiClick(View view) {
        if (HEditListView.access$000(this.this$0) != null) {
            HEditListView.access$000(this.this$0).excDelete();
        }
    }
}
