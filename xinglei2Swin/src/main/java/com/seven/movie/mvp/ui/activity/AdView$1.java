package com.seven.movie.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class AdView$1 extends HOnClickListener {
    final /* synthetic */ AdView this$0;

    AdView$1(AdView adView) {
        this.this$0 = adView;
    }

    public void onMultiClick(View view) {
        AdView.access$000(this.this$0).setVisibility(8);
        AdView.access$102(this.this$0, false);
    }
}
