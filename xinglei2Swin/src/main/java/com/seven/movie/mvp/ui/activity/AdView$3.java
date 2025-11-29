package com.seven.movie.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class AdView$3 extends HOnClickListener {
    final /* synthetic */ AdView this$0;

    AdView$3(AdView adView) {
        this.this$0 = adView;
    }

    public void onMultiClick(View view) {
        AdView.access$200(this.this$0).setVisibility(8);
        AdView.access$302(this.this$0, false);
    }
}
