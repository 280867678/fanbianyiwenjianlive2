package com.seven.movie.commonres.recyclerview;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class HLWBaseAdapter$1 extends HOnClickListener {
    final /* synthetic */ HLWBaseAdapter this$0;
    final /* synthetic */ HLWBaseViewHolder val$k;
    final /* synthetic */ Object val$t;

    HLWBaseAdapter$1(HLWBaseAdapter hLWBaseAdapter, HLWBaseViewHolder hLWBaseViewHolder, Object obj) {
        this.this$0 = hLWBaseAdapter;
        this.val$k = hLWBaseViewHolder;
        this.val$t = obj;
    }

    public void onMultiClick(View view) {
        this.this$0.hOnItemClickListener.onItemClick(this.val$k.itemView, this.val$t);
    }
}
