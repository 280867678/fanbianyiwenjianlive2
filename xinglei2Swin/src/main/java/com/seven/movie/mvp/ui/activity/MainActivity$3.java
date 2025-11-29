package com.seven.movie.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class MainActivity$3 extends HOnClickListener {
    final /* synthetic */ MainActivity this$0;

    MainActivity$3(MainActivity mainActivity) {
        this.this$0 = mainActivity;
    }

    public void onMultiClick(View view) {
        this.this$0.showFloatAd(false);
        MainActivity.access$102(this.this$0, false);
    }
}
